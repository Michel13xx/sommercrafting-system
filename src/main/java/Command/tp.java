package Command;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import sommercrafting.Main.Main;

public class tp implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
            if (label.equalsIgnoreCase("test")) {
                sender.sendMessage("test");
            }

            if (sender instanceof Player) {
                Player player = (Player) sender;
                String Name;
                Player target;
                if (label.equalsIgnoreCase("teleport")) {
                    if (args.length != 1) {
                        player.sendMessage("");
                        player.sendMessage(Main.prefix + "§7Zu viele oder zu wenige Angaben!");
                        player.sendMessage(Main.prefix + "§7Der Befehl geht so: §b/teleport [Spieler]");
                        player.sendMessage("");
                        return true;
                    }

                    Name = args[0];
                    if (Bukkit.getPlayer(Name) == null) {
                        player.sendMessage(Main.prefix + "§7Der Spieler ist nicht online!");
                        return true;
                    }

                    target = Bukkit.getPlayer(Name);
                    if (player.hasPermission("TP.teleport")) {
                        player.teleport(target);
                        target.sendMessage(Main.prefix + "§7 §c" + player.getDisplayName() + " §ahat sich zu dir Teleportiert!");
                        player.sendMessage(Main.prefix + "§7Du wurdest zu §c" + target.getDisplayName() + " §bteleportiert!");
                        return true;
                    }
                }

                if (label.equalsIgnoreCase("tp")) {
                    if (args.length != 1) {
                        player.sendMessage("");
                        player.sendMessage(Main.prefix + "§7Zu viele oder zu wenige Angaben!");
                        player.sendMessage(Main.prefix + "§7Der Befehl geht so: §b/teleport [Spieler]");
                        player.sendMessage("");
                        return true;
                    }

                    Name = args[0];
                    if (Bukkit.getPlayer(Name) == null) {
                        player.sendMessage(Main.prefix + "§7Der Spieler ist nicht online!");
                        return true;
                    }

                    target = Bukkit.getPlayer(Name);
                    if (player.hasPermission("TP.teleport")) {
                        player.teleport(target);
                        target.sendMessage(Main.prefix + "§7" + player.getDisplayName() + " §ahat sich zu dir Teleportiert!");
                        player.sendMessage(Main.prefix + "§7Du wurdest zu §c" + target.getDisplayName() + " §ateleportiert!");
                        return true;
                    }
                }

                if (label.equalsIgnoreCase("teleporthere")) {
                    if (args.length != 1) {
                        player.sendMessage("");
                        player.sendMessage(Main.prefix + "§7Zu viele oder zu wenige Angaben!");
                        player.sendMessage(Main.prefix + "§7Der Befehl geht so: §b/teleporthere [Spieler]");
                        player.sendMessage("");
                        return true;
                    }

                    Name = args[0];
                    if (Bukkit.getPlayer(Name) == null) {
                        player.sendMessage(Main.prefix + "§7Der Spieler ist nicht online!");
                        return true;
                    }

                    target = Bukkit.getPlayer(Name);
                    if (player.hasPermission("TP.teleporthere")) {
                        target.teleport(player);
                        target.sendMessage(Main.prefix + "§7" + player.getDisplayName() + " §bwurde zu dir teleportiert!");
                        player.sendMessage(Main.prefix + "§7Du wurdest zu §b" + target.getDisplayName() + " §ateleportiert!");
                        return true;
                    }
                }

                if (label.equalsIgnoreCase("tphere")) {
                    if (args.length != 1) {
                        player.sendMessage("");
                        player.sendMessage(Main.prefix + " §7Zu viele oder zu wenige Angaben!");
                        player.sendMessage(Main.prefix + "§7Der Befehl geht so: §b/tphere [Spieler]");
                        player.sendMessage("");
                        return true;
                    }

                    Name = args[0];
                    if (Bukkit.getPlayer(Name) == null) {
                        player.sendMessage(Main.prefix + "§7[§aTeleport§7] §bDer Spieler ist nicht online!");
                        return true;
                    }

                    target = Bukkit.getPlayer(Name);
                    if (player.hasPermission("TP.teleporthere")) {
                        target.teleport(player);
                        target.sendMessage(Main.prefix + "§7" + player.getDisplayName() + " §awurde zu dir teleportiert!");
                        player.sendMessage(Main.prefix + "§7Du wurdest zu §b" + target.getDisplayName() + " §ateleportiert!");
                        return true;
                    }
                }
            }

            return false;
        }
    }



