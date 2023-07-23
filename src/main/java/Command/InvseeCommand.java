package Command;

import net.minecraft.server.v1_12_R1.CommandBlockListenerAbstract;
import net.minecraft.server.v1_12_R1.CommandListenerWrapper;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import sommercrafting.Main.Main;

public class InvseeCommand implements CommandExecutor {
    public InvseeCommand() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Sommer.system.invsee") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + "§cJa Klar,als  ob du das könntest 0,o");
            } else if (args.length == 1) {
                Player t = Bukkit.getPlayer(args[0]);
                if (t != null) {
                    p.openInventory(t.getInventory());
                    p.sendMessage(Main.prefix + ("Das Imventar von &e*NAME* &7wurde &ageöffnet&7!").replace("&", "§").replace("*NAME*", t.getName()));
                } else {
                    p.sendMessage(Main.prefix + ("§7 Der Spieler ist leider nicht Online!"));
                }
            } else {
                p.sendMessage(Main.prefix + "§b/invsee <Player>");
            }
        } else {
        }

        return true;
    }
}
