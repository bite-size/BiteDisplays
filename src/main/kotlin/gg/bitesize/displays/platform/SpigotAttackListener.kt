package gg.bitesize.displays.platform

import gg.bitesize.displays.listeners.EntityInteractListener
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityDamageByEntityEvent
import org.bukkit.event.entity.EntityDamageEvent.DamageCause

/** Left-clicks on Spigot, which has no event for the hit itself, only for the damage it would do. */
object SpigotAttackListener : Listener {

    @EventHandler
    fun onDamage(event: EntityDamageByEntityEvent) {
        // ENTITY_ATTACK only: a sweep also hurts entities the player didn't click
        if (event.cause != DamageCause.ENTITY_ATTACK) return
        val player = event.damager as? Player ?: return
        if (EntityInteractListener.onAttack(player, event.entity)) event.isCancelled = true
    }

}
