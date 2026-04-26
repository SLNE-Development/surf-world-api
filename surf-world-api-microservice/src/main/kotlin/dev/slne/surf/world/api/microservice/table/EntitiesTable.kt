package dev.slne.surf.world.api.microservice.table

import com.github.retrooper.packetevents.protocol.entity.type.EntityType
import dev.slne.surf.database.libs.org.jetbrains.exposed.v1.core.dao.id.LongIdTable

object EntitiesTable : LongIdTable("world_entities") {
    val chunkId = long("chunk_id").references(ChunksTable.id)
    val x = integer("x")
    val y = integer("y")
    val z = integer("z")
    val type = varchar("type", 255)
    val data = binary("data")
}