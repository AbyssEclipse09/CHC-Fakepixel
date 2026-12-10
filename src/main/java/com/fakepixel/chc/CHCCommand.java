
package com.fakepixel.chc;

import java.util.Locale;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.ChatComponentText;

public class CHCCommand extends CommandBase {

    private final String commandName;

    public CHCCommand(String name) {
        this.commandName = name;
    }

    @Override
    public String getCommandName() {
        return commandName;
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/" + commandName;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 0;
    }

    private void message(ICommandSender sender, String text) {
        sender.addChatMessage(new ChatComponentText(
            "§b[CHC] §f" + text
        ));
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {

        if (commandName.equals("tb1") || commandName.equals("tb2")) {
            if (args.length != 1) {
                message(sender, "Usage: /" + commandName + " <yaw>");
                return;
            }

            double yaw;

            try {
                yaw = Double.parseDouble(args[0]);
            } catch (NumberFormatException e) {
                message(sender, "Invalid yaw number.");
                return;
            }

            if (Double.isNaN(yaw) || Double.isInfinite(yaw)) {
                message(sender, "Enter a valid yaw number.");
                return;
            }

            boolean success;

            if (commandName.equals("tb1")) {
                success = CHCState.setFirstBearing(yaw);
            } else {
                success = CHCState.setSecondBearing(yaw);
            }

            if (success) {
                message(sender, commandName.equals("tb1")
                    ? "First compass bearing saved: " + yaw
                    : "Second compass bearing saved: " + yaw);
            } else {
                message(sender, "Save that compass position first using /chc "
                    + (commandName.equals("tb1") ? "first" : "second"));
            }

            return;
        }

        if (commandName.equals("tsv")) {
            if (CHCState.solve()) {
                message(sender, "Target calculated successfully!");
                message(sender, String.format(Locale.US,
                    "Guess: X %.1f, Z %.1f",
                    CHCState.result.x,
                    CHCState.result.z
                ));
            } else {
                message(sender, "Cannot calculate. Check both positions and bearings.");
            }
            return;
        }

        if (commandName.equals("tsh")) {
            if (CHCState.result == null) {
                message(sender, "No calculated guess. Use /tsv first.");
            } else {
                message(sender, String.format(Locale.US,
                    "Guess: X %.1f, Z %.1f | Crossing angle: %.1f degrees",
                    CHCState.result.x,
                    CHCState.result.z,
                    CHCState.result.crossingAngle
                ));
            }
            return;
        }

        if (commandName.equals("tr")) {
            CHCState.reset();
            message(sender, "Both compass readings and guess cleared.");
            return;
        }

        if (commandName.equals("chc")) {
            if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
                message(sender, "Commands: /chc first, /chc second");
                message(sender, "/tb1 <yaw> and /tb2 <yaw>");
                message(sender, "/tsv, /tsh, /tr");
                return;
            }

            if (args[0].equalsIgnoreCase("first")) {
                CHCState.saveFirst();
                message(sender, "First compass position saved.");
                return;
            }

            if (args[0].equalsIgnoreCase("second")) {
                CHCState.saveSecond();
                message(sender, "Second compass position saved.");
                return;
            }

            message(sender, "Unknown option. Use /chc help.");
        }
    }
}
