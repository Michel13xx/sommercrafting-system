package Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SupCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {
        if (commandSender instanceof Player) {
            commandSender.sendMessage("§3§lSupporter");
            commandSender.sendMessage("§2Für die Supporter gilt: gute Rechtschreibung, viel Geduld und natürlich den Respekt in Stresssituationen bewahren können. Es gibt bei allen Bewerbungen ein Mindestalter von 13 jahren! Beim Supporter gibt es eine Test-Phase diese hat keine Bestimmt dauer sondern wird dann Beendet wenn wir der meinung sind das du ein guter Supporter bist. Bei diesem Rang kann man bis zum Moderator aufsteigen.");
        } else {
            commandSender.sendMessage("Hey, maw du Console");
        }

        return true;
    }
}