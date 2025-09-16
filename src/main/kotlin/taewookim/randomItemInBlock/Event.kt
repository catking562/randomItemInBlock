package taewookim.randomItemInBlock

import org.bukkit.Material
import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockDropItemEvent
import org.bukkit.inventory.ItemStack
import java.util.Random

class Event : Listener {

    val esize = EntityType.entries.size
    val size = Material.entries.size
    val ran = Random()

    @EventHandler
    fun onBlockDrop(event: BlockDropItemEvent) {
        for(it in event.items) {
            when(ran.nextInt(10)) {
                1->{
                    it.world.spawnEntity(it.location, EntityType.entries[ran.nextInt(esize)])
                    it.remove()
                }
                else->{
                    it.itemStack = ItemStack(Material.entries[ran.nextInt(size)])
                }
            }
        }
    }

}