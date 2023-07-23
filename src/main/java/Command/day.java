package Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import sommercrafting.Main.Main;

public class day implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Sommer.system.day") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                p.getWorld().setTime(0L);
                p.sendMessage(Main.prefix + "§7Du hast die Zeit auf §eTag §7gestellt.");
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return false;
    }
}
