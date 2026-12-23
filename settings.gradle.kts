pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.minecraftforge.net/") { name = "Forge" }
        maven("https://repo.spongepowered.org/repository/maven-public/") { name = "Sponge" }
        mavenCentral()
        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "org.spongepowered.mixin") {
                useModule("org.spongepowered:mixingradle:${requested.version}")
            }
        }
    }
}

rootProject.name = "clean-village"

// Backport branch for Minecraft 1.20.1 (Fabric and Forge 47; NeoForge for 1.20.1 is Forge 47 too).
// common/ is not a project: its sources and resources are compiled into each loader's jar.
include("fabric", "forge")
