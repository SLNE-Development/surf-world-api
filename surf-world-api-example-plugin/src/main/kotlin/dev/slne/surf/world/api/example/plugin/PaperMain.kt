package dev.slne.surf.world.api.example.plugin

import com.github.shynixn.mccoroutine.folia.SuspendingJavaPlugin
import dev.slne.surf.world.api.paper.WorldsInstance
import org.bukkit.plugin.java.JavaPlugin
import kotlin.time.Duration.Companion.minutes

val plugin get() = JavaPlugin.getPlugin(PaperMain::class.java)

class PaperMain : SuspendingJavaPlugin() {
    val worldsInstance = WorldsInstance.Builder
        .cacheWorlds(true)
        .dataPath(plugin.dataPath)
        .useMinecraftSaving(false)
        .savingInterval(3.minutes)
        .pluginInstance(this)
        .build()

    override suspend fun onLoadAsync() {
        worldsInstance.load()
    }

    override suspend fun onEnableAsync() {
        worldsInstance.enable()
    }

    override suspend fun onDisableAsync() {
        
    }
}