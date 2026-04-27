package dev.slne.surf.world.api.paper.manager

import dev.slne.surf.world.api.common.world.ChunkedWorld
import dev.slne.surf.world.api.paper.util.toByteArray
import org.bukkit.Chunk
import org.bukkit.World
import org.bukkit.entity.Entity
import java.util.concurrent.ConcurrentHashMap

class WorldManager {
    private val _cachedWorlds = ConcurrentHashMap.newKeySet<ChunkedWorld>()
    suspend fun cacheWorlds() {

    }

    suspend fun saveWorld(bukkitWorld: World) {
        bukkitWorld.loadedChunks.forEach { saveChunk(it) }
    }

    suspend fun saveChunk(bukkitChunk: Chunk) {
        val x = bukkitChunk.x
        val z = bukkitChunk.z
        val data = bukkitChunk.toByteArray()

    }

    suspend fun saveEntity(chunk: Chunk, bukkitEntity: Entity) {

    }
}