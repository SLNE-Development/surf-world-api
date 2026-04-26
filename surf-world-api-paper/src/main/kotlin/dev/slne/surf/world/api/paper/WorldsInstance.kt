package dev.slne.surf.world.api.paper

import com.github.shynixn.mccoroutine.folia.SuspendingJavaPlugin
import com.github.shynixn.mccoroutine.folia.mainDispatcher
import com.github.shynixn.mccoroutine.folia.scope
import dev.slne.surf.api.paper.event.register
import dev.slne.surf.world.api.paper.listener.WorldSavingListener
import dev.slne.surf.world.api.paper.manager.WorldManager
import kotlinx.coroutines.*
import java.nio.file.Path
import kotlin.coroutines.CoroutineContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes

class WorldsInstance(
    val dataPath: Path,
    val cacheWorlds: Boolean,
    val useMinecraftSave: Boolean,
    val savingInterval: Duration,
    val pluginInstance: SuspendingJavaPlugin
) {
    val worldManager = WorldManager()

    object Builder {
        private var cacheWorlds: Boolean = false
        private var dataPath: Path? = null
        private var useMinecraftSave: Boolean = false
        private var savingInterval: Duration = 5.minutes
        private var pluginInstance: SuspendingJavaPlugin? = null

        fun dataPath(dataPath: Path) = apply { this.dataPath = dataPath }
        fun cacheWorlds(cacheWorlds: Boolean) = apply { this.cacheWorlds = cacheWorlds }
        fun useMinecraftSaving(useMinecraftSave: Boolean) =
            apply { this.useMinecraftSave = useMinecraftSave }

        fun savingInterval(savingInterval: Duration) =
            apply { this.savingInterval = savingInterval }

        fun pluginInstance(pluginInstance: SuspendingJavaPlugin) =
            apply { this.pluginInstance = pluginInstance }

        fun build() =
            WorldsInstance(
                requireNotNull(dataPath),
                cacheWorlds,
                useMinecraftSave,
                savingInterval,
                requireNotNull(pluginInstance)
            )
    }


    suspend fun load() {
        if (cacheWorlds) {
            worldManager.cacheWorlds()
        }
    }

    suspend fun enable() {
        if (useMinecraftSave) {
            WorldSavingListener(this).register()
        }
    }


    fun launch(
        context: CoroutineContext = pluginInstance.mainDispatcher,
        start: CoroutineStart = CoroutineStart.DEFAULT,
        block: suspend CoroutineScope.() -> Unit
    ): Job {
        if (!pluginInstance.scope.isActive) {
            return Job()
        }

        return pluginInstance.scope.launch(context, start, block)
    }
}