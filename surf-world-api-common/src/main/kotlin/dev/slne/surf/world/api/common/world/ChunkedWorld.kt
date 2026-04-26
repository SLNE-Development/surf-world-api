package dev.slne.surf.world.api.common.world

import dev.slne.surf.world.api.common.world.chunk.Chunk
import dev.slne.surf.world.api.common.world.location.WorldLocation
import java.util.*

data class ChunkedWorld(
    val name: String,
    val internalId: Long,
    val spawnLocation: WorldLocation,
    val ownerUuid: UUID?,
    val seed: Long,
    val chunks: List<Chunk>
)