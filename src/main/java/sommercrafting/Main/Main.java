package sommercrafting.Main;

import Command.*;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import sun.awt.Win32GraphicsConfig;

public class Main<verwendung> extends JavaPlugin {
    private static Plugin getPlugin;
    public static Plugin pl = getPlugin;
    public static String prefix = "§4[§6Sommer§cCrafting§4]§7";
    public static String noperm = "§cJa Klar,als  ob du das könntest 0,o";
    public static String noPlayer = "§7 Der Spieler ist leider nicht Online!";



    @Override
    public void onEnable() {
        System.out.println("Sommer §2Dieses tolle Plugin wurde jetzt gestartet! ");
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "§aDas Plugin wurde erfolgreich gestartet!");
        Bukkit.getConsoleSender().sendMessage(Main.prefix + "§1Build by Michel");


        getCommand("floex").setExecutor(new FloexCommand());
        getCommand("Sommer").setExecutor(new SommerCommand());
        getCommand("bewerbung").setExecutor(new BewerbungCommand());
        getCommand("Sup").setExecutor(new SupCommand());
        getCommand("YT").setExecutor(new YtCommand());
        getCommand("heal").setExecutor(new HealCommand());
        getCommand("fly").setExecutor(new FlyCommand());
        getCommand("tp").setExecutor(new tp());
        getCommand("tphere").setExecutor(new tp());
        getCommand("tp").setExecutor(new tp());
        getCommand("tp").setExecutor(new tp());
        this.getCommand("invsee").setExecutor(new InvseeCommand());
        this.getCommand("enderchest").setExecutor(new EnderchestCommand());
        this.getCommand("gm").setExecutor(new GamemodeCommand());
        this.getCommand("gamemode").setExecutor(new GamemodeCommand());
        this.getCommand("home").setExecutor(new Command_home());
        this.getCommand("sethome").setExecutor(new Command_sethome());
        getCommand("night").setExecutor(new night());
        getCommand("day").setExecutor(new day());

    }

    public void loadConfig() {
    }

    @Override
    public void onDisable() {
        System.out.println("Sommer Dieses tolle Plugin wurde jetzt gestop ");
    }

}