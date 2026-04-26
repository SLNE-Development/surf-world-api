package dev.slne.surf.world.api.microservice.table

import dev.slne.surf.database.libs.org.jetbrains.exposed.v1.core.dao.id.LongIdTable

object ChunksTable : LongIdTable("world_chunks") {
    val worldId = long("world_id").references(WorldsTable.id)
    val x = integer("x")
    val y = integer("y")
    val z = integer("z")
    val data = binary("data")
}