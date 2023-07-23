package Command;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public class FlyCommand implements CommandExecutor{

    //Fügt die Spieler in eine Tempro. Liste womit die Spieler in einer liste sind
    public static ArrayList<Player> fly = new ArrayList<>();

    @Override
    public boolean onCommand(CommandSender s, Command cmd, String l, String[] args) {
        Player p = (Player) s;
        if(cmd.getName().equalsIgnoreCase("fly")) {
            if(p.hasPermission("Sommer.system.Fly")) {
                if(args.length == 0){
                    if(fly.contains(p)) {
                        p.sendMessage("§4[§6Sommer§cCrafting§4] §3Du kannst nun nicht mehr Fliegen!");
                        p.setFlying(false);
                        fly.remove(p);
                    }else {
                        p.sendMessage("§4[§6Sommer§cCrafting§4]§3 Du kannst nun Fliegen!");
                        p.setAllowFlight(true);
                        p.setFlying(true);
                        fly.add(p);
                    }
                    if(p.hasPermission("Sommer.system.Fly.oder"));
                }else if(args.length == 1) {
                    Player t = (Player) Bukkit.getOfflinePlayer(args[0]);

                    if(t != null) {
                        if(fly.contains(t)) {
                            p.sendMessage("§4[§6Sommer§cCrafting§4]§c Der Spieler §3"+t.getName()+"§c kann nun nicht mehr Fliegen!");
                            t.sendMessage("§4[§6Sommer§cCrafting§4]§c Du kannst nun nicht mehr Fliegen!");
                            t.setAllowFlight(true);
                            t.setFlying(false);
                            fly.remove(t);
                        }else {
                            p.sendMessage("§4[§6Sommer§cCrafting§4]§c Der Spieler §3"+t.getName()+"§c kann nun Fliegen!");
                            t.sendMessage("§4[§6Sommer§cCrafting§4]§c Du kannst nun Fliegen!");
                            t.setFlying(true);
                            fly.add(t);
                        }
                    }else {
                        p.sendMessage("§4[§6Sommer§cCrafting§4] §cDer Spieler §3"+args[0]+"§c ist leider nicht Online!!");
                    }
                }else {
                    p.sendMessage("§4[§6Sommer§cCrafting§4] Bitte verwende /fly <SpielerName>");
                }
            }else {
                p.sendMessage("§4[§6Sommer§cCrafting§4]§cJa Klar,als  ob du das könntest 0,o");
            }

        }
        return true;
    }
}
