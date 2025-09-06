package me.nuttist.crowdModerate.core;

import me.nuttist.crowdModerate.commands.report;
import me.nuttist.crowdModerate.commands.reportTabCompleter;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.LoggerFactory;

import java.util.logging.Logger;

public final class CrowdModerate extends JavaPlugin implements Listener {
    private static final org.slf4j.Logger log = LoggerFactory.getLogger(CrowdModerate.class);
    private Logger logger = getLogger();

    @Override
    public void onEnable() {
        // Plugin startup logic
        loadCommands();
        getServer().getPluginManager().registerEvents(this,this);
    }

    private void loadCommands(){
        getCommand("report").setExecutor(new report(this));
        getCommand("report").setTabCompleter(new reportTabCompleter());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
