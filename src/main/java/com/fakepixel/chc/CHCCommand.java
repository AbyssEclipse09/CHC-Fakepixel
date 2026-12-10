
package com.fakepixel.chc;

import java.util.Locale;

import net.minecraft.client.Minecraft;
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

        if (commandName.equals("chc")) {

            if (args.length == 0) {
                Minecraft.getMinecraft().displayGuiScreen(
                    new CHCPanel()
                );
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

            if (args[0].equalsIgnoreCase("help")) {
                message(sender, "/chc - Open utility panel");
                message(sender, "/chc first - Save first position");
                message(sender, "/chc second - Save second position");
                message(sender, "/tb1 <yaw> - First bearing");
                message(sender, "/tb2 <yaw> - Second bearing");
                message(sender, "/tsv - Calculate target");
                message(sender, "/tsh - Show target");
                message(sender, "/tr - Reset");
                return;
            }

            message(sender, "Unknown option. Use /chc help.");
            return;
        }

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

            boolean success = commandName.equals("tb1")
                ? CHCState.setFirstBearing(yaw)
                : CHCState.setSecondBearing(yaw);

            if (success) {
                message(sender, "Bearing saved: " + yaw);
            } else {
                message(sender, "Save that compass position first.");
            }

            return;
        }

        if (commandName.equals("tsv")) {

            if (CHCState.solve()) {
                message(sender, "Target calculated!");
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
                message(sender, "No guess. Use /tsv first.");
            } else {
                message(sender, String.format(Locale.US,
                    "Guess: X %.1f, Z %.1f | Angle: %.1f degrees",
                    CHCState.result.x,
                    CHCState.result.z,
                    CHCState.result.crossingAngle
                ));
            }

            return;
        }

        if (commandName.equals("tr")) {
            CHCState.reset();
            message(sender, "Compass readings and guess cleared.");
        }
    }
}

