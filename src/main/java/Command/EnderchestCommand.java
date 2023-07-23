package Command;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import sommercrafting.Main.Main;

public class EnderchestCommand implements CommandExecutor {
    public EnderchestCommand() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player player = (Player)sender;
            if (args.length == 1) {
                Player p2 = Bukkit.getPlayer(args[0]);
                if (player.hasPermission("system.enderchest.other")) {
                    if (p2 != null) {
                        player.openInventory(p2.getEnderChest());
                    } else {
                        player.sendMessage(Main.prefix + "§cJa Klar,als  ob du das könntest 0,o");
                    }
                } else {
                    player.sendMessage(Main.prefix + "§cJa Klar,als  ob du das könntest 0,o");
                }
            } else if (player.hasPermission("system.enderchest")) {
                player.openInventory(player.getEnderChest());
            }
        } else {
        }

        return true;
    }
}
