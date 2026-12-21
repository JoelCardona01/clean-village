pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        mavenCentral()
        gradlePluginPortal()
    }
}

rootProject.name = "clean-village"

// Backport branch for Minecraft 1.21.1, built with Gradle (1.21.1 is obfuscated, so the
// offline build.py used on main for 26.x does not apply here).
// common/ is not a project: its sources and resources are compiled into each loader's jar.
include("fabric", "neoforge", "forge")
