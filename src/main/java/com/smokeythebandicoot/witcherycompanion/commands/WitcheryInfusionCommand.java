package com.smokeythebandicoot.witcherycompanion.commands;

import com.smokeythebandicoot.witcherycompanion.api.CreaturePowerApi;
import com.smokeythebandicoot.witcherycompanion.utils.blood.BloodCommandUtils;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.msrandom.witchery.extensions.PlayerExtendedData;
import net.msrandom.witchery.infusion.InfernalInfusion;
import net.msrandom.witchery.infusion.Infusion;
import net.msrandom.witchery.infusion.creature.CreaturePower;
import net.msrandom.witchery.infusion.creature.CreaturePowerData;
import net.msrandom.witchery.util.WitcheryUtils;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Debug/testing command to read and change the infusion of a player: the energy (any infusion), and for the Infernal infusion
 * the charges and the creature of the creature power. The infusion itself is not given by this command.
 */
public class WitcheryInfusionCommand implements ICommand {

    /** The most charges that a player can hold (Witchery caps the charges when they are added) */
    private static final int MAX_CHARGES = 20;
    private static final List<String> OPERATIONS = Arrays.asList("set", "add");
    private static final String USAGE = "/witcheryinfusion <player> get | /witcheryinfusion <player> energy <set|add> <value> | " +
            "/witcheryinfusion <player> charges <set|add> <value> | /witcheryinfusion <player> creature <entity id> [charges] | " +
            "/witcheryinfusion <player> creature clear  (value for set can also be 'max' or 'empty')";

    @Override
    public String getName() {
        return "witcheryinfusion";
    }

    @Override
    public String getUsage(ICommandSender sender) {
        return USAGE;
    }

    @Override
    public List<String> getAliases() {
        return Collections.singletonList(getName());
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 2) {
            tell(sender, "Wrong command format. Correct format is: " + USAGE);
            return;
        }
        EntityPlayer player = server.getPlayerList().getPlayerByUsername(args[0]);
        if (player == null) {
            tell(sender, "Could not find player " + args[0]);
            return;
        }

        PlayerExtendedData extension = WitcheryUtils.getExtension(player);
        switch (args[1]) {
            case "get":
                if (args.length == 2) status(sender, player, extension);
                else tell(sender, "Wrong command format. Correct format is: " + USAGE);
                return;
            case "energy":
                energy(sender, player, extension, args);
                return;
            case "charges":
                charges(sender, player, extension, args);
                return;
            case "creature":
                creature(sender, player, extension, args);
                return;
            default:
                tell(sender, "Wrong command format. Correct format is: " + USAGE);
        }
    }

    private static void energy(ICommandSender sender, EntityPlayer player, PlayerExtendedData extension, String[] args) {
        if (args.length != 4 || !OPERATIONS.contains(args[2])) {
            tell(sender, "Wrong command format. Correct format is: /witcheryinfusion <player> energy <set|add> <value>");
            return;
        }
        int max = Infusion.getMaxEnergy(player);
        if (extension.infusionPower == null || max <= 0) {
            tell(sender, player.getName() + " has no infusion (the command does not give one)");
            return;
        }
        int value;
        try {
            value = BloodCommandUtils.resolve(args[3], Infusion.getCurrentEnergy(player), max, args[2].equals("add"));
        } catch (NumberFormatException e) {
            tell(sender, "Value not understood: " + args[3] + " (expected a number, 'max' or 'empty')");
            return;
        }
        Infusion.setCurrentEnergy(player, value);
        status(sender, player, extension);
    }

    private static void charges(ICommandSender sender, EntityPlayer player, PlayerExtendedData extension, String[] args) {
        if (args.length != 4 || !OPERATIONS.contains(args[2])) {
            tell(sender, "Wrong command format. Correct format is: /witcheryinfusion <player> charges <set|add> <value>");
            return;
        }
        CreaturePowerData data = extension.creaturePower;
        if (data == null) {
            tell(sender, player.getName() + " has no creature power (see /witcheryinfusion <player> creature)");
            return;
        }
        int value;
        try {
            value = BloodCommandUtils.resolve(args[3], data.getCharges(), MAX_CHARGES, args[2].equals("add"));
        } catch (NumberFormatException e) {
            tell(sender, "Value not understood: " + args[3] + " (expected a number, 'max' or 'empty')");
            return;
        }
        extension.creaturePower = new CreaturePowerData(data.getEntityType(), value);
        Infusion.syncPlayer(player.world, player);
        status(sender, player, extension);
    }

    private static void creature(ICommandSender sender, EntityPlayer player, PlayerExtendedData extension, String[] args) {
        if (args.length < 3 || args.length > 4) {
            tell(sender, "Wrong command format. Correct format is: /witcheryinfusion <player> creature <entity id> [charges] | clear");
            return;
        }
        if (args[2].equals("clear")) {
            extension.creaturePower = null;
            Infusion.syncPlayer(player.world, player);
            status(sender, player, extension);
            return;
        }
        if (!(Infusion.getInfusion(player) instanceof InfernalInfusion) || Infusion.getMaxEnergy(player) <= 0) {
            tell(sender, player.getName() + " does not have the Infernal infusion (the command does not give one)");
            return;
        }

        EntityEntry entry = ForgeRegistries.ENTITIES.getValue(new ResourceLocation(args[2]));
        if (entry == null) {
            tell(sender, "Unknown creature: " + args[2]);
            return;
        }
        Class<? extends Entity> entityClass = entry.getEntityClass();
        CreaturePower power = CreaturePowerApi.getPower(new ResourceLocation(args[2]));
        if (power == null) {
            tell(sender, args[2] + " has no creature power");
            return;
        }
        int charges = power.getSacrificeCharges();
        if (args.length == 4) {
            try {
                charges = BloodCommandUtils.resolve(args[3], 0, MAX_CHARGES, false);
            } catch (NumberFormatException e) {
                tell(sender, "Value not understood: " + args[3] + " (expected a number, 'max' or 'empty')");
                return;
            }
        }
        extension.creaturePower = new CreaturePowerData(entityClass, charges);
        Infusion.syncPlayer(player.world, player);
        status(sender, player, extension);
    }

    private static void status(ICommandSender sender, EntityPlayer player, PlayerExtendedData extension) {
        int max = Infusion.getMaxEnergy(player);
        StringBuilder text = new StringBuilder(player.getName());
        if (extension.infusionPower == null || max <= 0) {
            text.append(": no infusion");
        } else {
            text.append(": infusion ").append(Infusion.REGISTRY.getKey(extension.infusionPower.getInfusionType()))
                    .append(", energy ").append(Infusion.getCurrentEnergy(player)).append("/").append(max);
        }
        CreaturePowerData data = extension.creaturePower;
        if (data != null) {
            ResourceLocation creature = EntityList.getKey(data.getEntityType());
            text.append(", creature power of ").append(creature).append(", charges ").append(data.getCharges()).append("/").append(MAX_CHARGES);
            if (data.getPower() == null) text.append(" (that creature gives no power now)");
        }
        tell(sender, text.toString());
    }

    private static void tell(ICommandSender sender, String message) {
        sender.sendMessage(new TextComponentString(message));
    }

    @Override
    public boolean checkPermission(MinecraftServer server, ICommandSender sender) {
        return sender.canUseCommand(2, getName());
    }

    @Override
    public @Nonnull List<String> getTabCompletions(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        int curIndex = args.length;
        List<String> possibleArgs;

        switch (curIndex) {
            case 1:
                possibleArgs = Arrays.asList(server.getPlayerList().getOnlinePlayerNames());
                break;
            case 2:
                possibleArgs = Arrays.asList("get", "energy", "charges", "creature");
                break;
            case 3:
                if (args[1].equals("creature")) {
                    possibleArgs = new ArrayList<>();
                    possibleArgs.add("clear");
                    for (ResourceLocation id : CreaturePowerApi.getAssociations().keySet()) possibleArgs.add(id.toString());
                } else if (args[1].equals("energy") || args[1].equals("charges")) {
                    possibleArgs = OPERATIONS;
                } else {
                    possibleArgs = Collections.emptyList();
                }
                break;
            case 4:
                possibleArgs = (args[1].equals("energy") || args[1].equals("charges")) && args[2].equals("set")
                        ? Arrays.asList("max", "empty") : Collections.<String>emptyList();
                break;
            default:
                possibleArgs = Collections.emptyList();
        }

        String typed = curIndex > 0 ? args[curIndex - 1] : "";
        return possibleArgs.stream().filter(arg -> arg.startsWith(typed)).collect(Collectors.toList());
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return index == 0;
    }

    @Override
    public int compareTo(ICommand o) {
        return this.getName().compareTo(o.getName());
    }

}
