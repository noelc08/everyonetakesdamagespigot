package me.noel.everyonetakesdamage;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.entity.Player;

public class Everyonetakesdamage extends JavaPlugin implements Listener {
	
	@Override
	public void onEnable() {
		Bukkit.getLogger().info("Everyonetakesdamage has successfully been enabled");
		Bukkit.getServer().getPluginManager().registerEvents(this,  this);
		Bukkit.getLogger().info("Listener has been set");
	}
	
	@Override
	public void onDisable() {
		Bukkit.getLogger().info("Everyontakesdamage is now disabled");
	}
	
	
	private final Set<Player> processingDamage = new HashSet<>();

	@EventHandler
	public void onDamage(EntityDamageEvent event) {
	    if (!(event.getEntity() instanceof Player damagedPlayer)) return;
	    if(event.isCancelled()) return;
	    if (processingDamage.contains(damagedPlayer)) return;

	    processingDamage.add(damagedPlayer);
	    double damage = event.getFinalDamage();
	    if(damage <= 0) return;

	    for (Player p : Bukkit.getOnlinePlayers()) {
	        if (p.equals(damagedPlayer)) continue;
	        processingDamage.add(p); // mark them too
	        p.damage(damage);       // triggers event, but now ignored
	        processingDamage.remove(p);
	    }

	    processingDamage.remove(damagedPlayer);
	}

}
