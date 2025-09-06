package me.nuttist.crowdModerate.commands;

import me.nuttist.crowdModerate.core.CrowdModerate;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class report implements CommandExecutor {
    private final CrowdModerate plugin;

    public report(CrowdModerate cm){
        plugin = cm;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args){
        if(command.getName().equalsIgnoreCase("report")){
             if(sender instanceof Player){
                 Player p = (Player)sender;
                 if(args.length == 1){
                     p.sendMessage("please include a reason for the report");
                 }
                 else if(args.length >1){
                     String reportMessage = "";
                     //converting remaining args into message
                     for(int i = 1; i< args.length; i++){
                         reportMessage = reportMessage+args[i];
                         if(i != args.length-1){
                             reportMessage = reportMessage + " ";
                         }
                     }
                     p.sendMessage("reported "+ args[0] +" for "+reportMessage);
                 }
             }
        }
        return false;
    }
}
