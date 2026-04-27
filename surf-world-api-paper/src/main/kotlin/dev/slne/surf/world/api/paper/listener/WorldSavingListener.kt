package dev.slne.surf.world.api.paper.listener

import dev.slne.surf.world.api.paper.WorldsInstance
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.world.ChunkUnloadEvent
import org.bukkit.event.world.WorldSaveEvent

class WorldSavingListener(val worldsInstance: WorldsInstance) : Listener {
    @EventHandler
    fun onWorldSave(event: WorldSaveEvent) {
        worldsInstance.launch {
            worldsInstance.worldManager.saveWorld(event.world)
        }
    }

    @EventHandler
    fun onChunkUnload(event: ChunkUnloadEvent) {
        if (event.isSaveChunk) {
            worldsInstance.launch {
                worldsInstance.worldManager.saveChunk(event.chunk)

                event.chunk.entities.forEach {
                    worldsInstance.worldManager.saveEntity(event.chunk, it)
                }
            }
        }
    }
}