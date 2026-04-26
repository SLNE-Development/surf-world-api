package dev.slne.surf.world.api.paper.util

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.bukkit.Material
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.util.zip.GZIPOutputStream
import kotlin.coroutines.CoroutineContext
import dev.slne.surf.world.api.common.world.chunk.Chunk as CommonChunk
import org.bukkit.Chunk as BukkitChunk

data class ChunkSnapshot(
    val minY: Int,
    val maxY: Int,
    val blocks: List<String>,
    val biomes: List<String>
)

private suspend fun createSnapshot(chunk: BukkitChunk): ChunkSnapshot =
    withContext(Dispatchers.Main) {

        val minY = chunk.world.minHeight
        val maxY = chunk.world.maxHeight

        val blocks = ArrayList<String>((maxY - minY) * 256)
        val biomes = ArrayList<String>()

        for (y in minY until maxY) {
            for (z in 0 until 16) {
                for (x in 0 until 16) {
                    blocks.add(chunk.getBlock(x, y, z).blockData.asString)
                }
            }
        }

        val biomeSizeY = (maxY - minY) / 4

        for (by in 0 until biomeSizeY) {
            for (bz in 0 until 4) {
                for (bx in 0 until 4) {

                    val biome = chunk.world.getBiome(
                        chunk.x * 16 + bx * 4,
                        minY + by * 4,
                        chunk.z * 16 + bz * 4
                    )

                    biomes.add(biome.key.toString())
                }
            }
        }

        ChunkSnapshot(minY, maxY, blocks, biomes)
    }

private suspend fun serializeSnapshot(snapshot: ChunkSnapshot): ByteArray =
    withContext(Dispatchers.IO) {

        val palette = HashMap<String, Int>()
        val blockIds = IntArray(snapshot.blocks.size)

        var nextId = 0

        snapshot.blocks.forEachIndexed { i, state ->
            val id = palette.getOrPut(state) { nextId++ }
            blockIds[i] = id
        }

        ByteArrayOutputStream().use { baos ->
            GZIPOutputStream(baos).use { gzip ->
                DataOutputStream(gzip).use { out ->

                    out.writeInt(snapshot.maxY - snapshot.minY)

                    out.writeInt(palette.size)
                    palette.entries.sortedBy { it.value }.forEach {
                        out.writeUTF(it.key)
                    }

                    blockIds.forEach { out.writeInt(it) }

                    out.writeInt(snapshot.biomes.size)
                    snapshot.biomes.forEach { out.writeUTF(it) }
                }
            }

            baos.toByteArray()
        }
    }

suspend fun decodeChunkAsync(
    x: Int,
    z: Int,
    compressed: ByteArray
): CommonChunk = withContext(Dispatchers.IO) {
    val raw = CommonChunk.ChunkCodec.decode(compressed)

    CommonChunk(
        x = x,
        z = z,
        data = raw,
        entities = emptyList()
    )
}

suspend fun applyToBukkitChunk(
    bukkitChunk: BukkitChunk,
    chunk: CommonChunk,
    context: CoroutineContext
) = withContext(context) {
    val world = bukkitChunk.world
    val minY = world.minHeight
    val maxY = world.maxHeight

    var index = 0

    for (y in minY until maxY) {
        for (z in 0 until 16) {
            for (x in 0 until 16) {

                val id = chunk.data[index++].toInt() and 0xFF

                val material = Material.entries[id]
                bukkitChunk.getBlock(x, y, z).type = material
            }
        }
    }
}

suspend fun BukkitChunk.toByteArray(): ByteArray =
    serializeSnapshot(createSnapshot(this))