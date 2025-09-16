package taewookim.randomItemInBlock

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class RandomItemInBlock : JavaPlugin() {

    override fun onEnable() {
        Bukkit.getPluginManager().registerEvents(Event(), this)
    }

    override fun onDisable() {
        // Plugin shutdown logic
    }
}
