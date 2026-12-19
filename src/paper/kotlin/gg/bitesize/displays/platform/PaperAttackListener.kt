package gg.bitesize.displays.platform

import gg.bitesize.displays.listeners.EntityInteractListener
import io.papermc.paper.event.player.PrePlayerAttackEntityEvent
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener

/**
 * Left-clicks on Paper and Purpur. This event fires once per hit on any entity, invulnerable or not. A hit on an
 * Interaction hitbox fires a damage event as well, so listening to both would run those clicks twice.
 */
object PaperAttackListener : Listener {

    @EventHandler
    fun onAttack(event: PrePlayerAttackEntityEvent) {
        if (EntityInteractListener.onAttack(event.player, event.attacked)) event.isCancelled = true
    }

}
