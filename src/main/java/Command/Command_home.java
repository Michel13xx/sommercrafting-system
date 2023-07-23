package Command;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import sommercrafting.Main.Main;

import java.io.File;

public class Command_home implements CommandExecutor {
    public Command_home() {
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Sommer.system.home") && !p.hasPermission("Sommer.system.*")) {
                p.sendMessage(Main.prefix + Main.noperm);
            } else {
                File pd = new File("plugins/ServerSystem/playerdata/" + p.getUniqueId().toString() + ".yml");
                YamlConfiguration ypd = YamlConfiguration.loadConfiguration(pd);
                if (ypd.getString("Home") != null) {
                    p.sendMessage(Main.prefix + "§7Du wurdest zu deinem Home teleportiert.");
                    p.teleport(getHome(p));
                } else {
                    p.sendMessage(Main.prefix + "§7Du hast kein Home gesetzt.");
                }
            }
        } else {
            sender.sendMessage(Main.noPlayer);
        }

        return true;
    }

    public static Location getHome(Player p) {
        File file = new File("plugins/Server-System/playerdata/" + p.getUniqueId().toString() + ".yml");
        YamlConfiguration cfg = YamlConfiguration.loadConfiguration(file);
        String world = cfg.getString("Home.world");
        double x = cfg.getDouble("Home.X");
        double y = cfg.getDouble("Home.Y");
        double z = cfg.getDouble("Home.Z");
        double yaw = cfg.getDouble("Home.yaw");
        double pitch = cfg.getDouble("Home.pitch");
        Location loc = new Location(Bukkit.getWorld(world), x, y, z);
        loc.setYaw((float)yaw);
        loc.setPitch((float)pitch);
        return loc;
    }
}
