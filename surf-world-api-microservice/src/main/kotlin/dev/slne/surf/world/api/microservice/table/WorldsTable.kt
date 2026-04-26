package dev.slne.surf.world.api.microservice.table

import dev.slne.surf.database.columns.nativeUuid
import dev.slne.surf.database.libs.org.jetbrains.exposed.v1.core.dao.id.LongIdTable

object WorldsTable : LongIdTable("world_worlds") {
    val name = varchar("name", 255)
    val seed = long("seed")
    val spawnX = integer("spawn_x")
    val spawnY = integer("spawn_y")
    val spawnZ = integer("spawn_z")
    val spawnYaw = float("spawn_yaw")
    val spawnPitch = float("spawn_pitch")
    val ownerUuid = nativeUuid("owner_uuid").nullable()
}