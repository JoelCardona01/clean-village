plugins {
    java
    id("net.minecraftforge.gradle") version "[7.0.29,8.0)"
}

base {
    archivesName.set("cleanvillage-forge")
}

repositories {
    minecraft.mavenizer(this)
    maven(fg.forgeMaven)
    maven(fg.minecraftLibsMaven)
    mavenCentral()
}

sourceSets.main {
    java.srcDir(rootProject.file("common/src/main/java"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

// ./gradlew :forge:runClient  (add -PquickPlay=127.0.0.1:25565 to join a local test server)
minecraft {
    runs {
        register("client") {
            workingDir.set(rootProject.file("run/forge"))
            (findProperty("quickPlay") as String?)?.let { args("--quickPlayMultiplayer", it, "--username", "Steve") }
        }
    }
}

dependencies {
    implementation(minecraft.dependency("net.minecraftforge:forge:${property("minecraft_version")}-${property("forge_version")}"))
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.processResources {
    val props = mapOf(
        "version" to project.version,
        "minecraft_version" to project.property("minecraft_version"),
        "minecraft_next_version" to project.property("minecraft_next_version"),
    )
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("META-INF/mods.toml") {
        expand(props)
    }
}

tasks.jar {
    manifest {
        // On Forge, Mixin finds the mod's mixins through the jar manifest.
        attributes["MixinConfigs"] = "cleanvillage.mixins.json"
    }
    from(rootProject.file("LICENSE"))
}
