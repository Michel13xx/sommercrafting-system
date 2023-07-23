package Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SommerCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            commandSender.sendMessage("§6Sommer §csystem §6 1.0 §cBx Sommertastisch (:");
        } else {
            commandSender.sendMessage("Hey, maw du Console §26Sommer §csystem §6Geht ");
        }

        return true;
    }
}