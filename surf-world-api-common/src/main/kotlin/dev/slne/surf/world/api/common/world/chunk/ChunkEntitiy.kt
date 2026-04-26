package dev.slne.surf.world.api.common.world.chunk

import com.github.retrooper.packetevents.protocol.entity.type.EntityType
import dev.slne.surf.world.api.common.world.location.WorldLocation

data class ChunkEntitiy(
    val internalId: Long,
    val type: EntityType,
    val location: WorldLocation,
    val nbt: ByteArray
)