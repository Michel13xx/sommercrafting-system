package Command;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HealCommand implements CommandExecutor {
        @Override
        public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
            if(sender instanceof Player) {
                Player player = (Player) sender;
                if(player.hasPermission("Sommer.system.heal")) {
                    if(args.length ==0) {
                        player.setHealth(20);
                        player.setFoodLevel(20);
                        player.sendMessage("§4[§6Sommer§cCrafting§4]§6Du wurdest geheilt!");
                    } else if(args.length == 1) {
                        Player target = Bukkit.getPlayer(args[0]);
                        if(target != null) {
                            target.setHealth(20);
                            target.setFoodLevel(20);
                            target.sendMessage("§4[§6Sommer§cCrafting§4]§6Du wurdest geheilt!");
                            player.sendMessage("§4[§6Sommer§cCrafting§4]§6Du hast denn Spieler§c" + target.getName() + "§6geheilt!");
                        } else
                            player.sendMessage("§4[§6Sommer§cCrafting§4]§6Der Spieler §c" + args[0] + " §6ist nicht auf Server");
                    } else
                        player.sendMessage("§4[§6Sommer§cCrafting§4]§6 Bitte benutze §c/heal <Spieler> ");
                } else
                    player.sendMessage("§4[§6Sommer§cCrafting§4]§cJa Klar,als  ob du das könntest 0,o");
            }else
                sender.sendMessage("Dieses Kommando darfst du nur als Spieler benutzen");


            return true;
        }
    }
