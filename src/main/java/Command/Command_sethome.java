package Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import sommercrafting.Main.Main;

import java.io.File;
import java.io.IOException;

public class Command_sethome implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Sommer.system.home") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else if (args.length == 0) {
                File pd = new File("plugins/ServerSystem/playerdata/" + p.getUniqueId().toString() + ".yml");
                YamlConfiguration ypd = YamlConfiguration.loadConfiguration(pd);
                String world = p.getWorld().getName();
                double x = p.getLocation().getX();
                double y = p.getLocation().getY();
                double z = p.getLocation().getZ();
                double yaw = (double)p.getLocation().getYaw();
                double pitch = (double)p.getLocation().getPitch();
                ypd.set("Home.world", world);
                ypd.set("Home.X", x);
                ypd.set("Home.Y", y);
                ypd.set("Home.Z", z);
                ypd.set("Home.yaw", yaw);
                ypd.set("Home.pitch", pitch);

                try {
                    ypd.save(pd);
                    p.sendMessage(Main.prefix + "§7Erfolgreich §bHome §7gesetzt.");
                } catch (IOException var20) {
                    var20.printStackTrace();
                }
            } else {
                p.sendMessage(Main.prefix + "§7Verwendung: §b/sethome");
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return true;
    }
}
