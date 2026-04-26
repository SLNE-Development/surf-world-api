package dev.slne.surf.world.api.common.world.chunk

import java.io.ByteArrayOutputStream
import java.util.zip.Deflater
import java.util.zip.Inflater

data class Chunk(
    val x: Int,
    val z: Int,
    val data: ByteArray,
    val entities: List<ChunkEntitiy>
) {
    object ChunkCodec {
        fun encode(input: ByteArray): ByteArray {
            val deflater = Deflater()
            deflater.setInput(input)
            deflater.finish()

            val buffer = ByteArray(8192)
            val baos = ByteArrayOutputStream()

            while (!deflater.finished()) {
                val count = deflater.deflate(buffer)
                baos.write(buffer, 0, count)
            }

            deflater.end()
            return baos.toByteArray()
        }

        fun decode(input: ByteArray): ByteArray {
            val inflater = Inflater()
            inflater.setInput(input)

            val buffer = ByteArray(8192)
            val baos = ByteArrayOutputStream()

            while (!inflater.finished()) {
                val count = inflater.inflate(buffer)
                if (count == 0 && inflater.needsInput()) break
                baos.write(buffer, 0, count)
            }

            inflater.end()
            return baos.toByteArray()
        }
    }
}