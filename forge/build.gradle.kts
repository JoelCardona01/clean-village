plugins {
    java
    id("net.minecraftforge.gradle") version "6.0.54"
    id("org.spongepowered.mixin") version "0.7.38"
}

base {
    archivesName.set("cleanvillage-forge")
}

sourceSets.main {
    java.srcDir(rootProject.file("common/src/main/java"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(17))
}

// ./gradlew :forge:runClient  (add -PquickPlay=127.0.0.1:25565 to join a local test server)
minecraft {
    mappings("official", property("minecraft_version") as String)
    copyIdeResources.set(true)
    runs {
        create("client") {
            workingDirectory(rootProject.file("run/forge"))
            property("mixin.env.remapRefMap", "true")
            property("mixin.env.refMapRemappingFile", "${projectDir}/build/createSrgToMcp/output.srg")
            mods {
                create("cleanvillage") {
                    source(sourceSets.main.get())
                }
            }
            (findProperty("quickPlay") as String?)?.let { args("--quickPlayMultiplayer", it, "--username", "Steve") }
        }
    }
}

mixin {
    add(sourceSets.main.get(), "cleanvillage.refmap.json")
    config("cleanvillage.mixins.json")
}

dependencies {
    "minecraft"("net.minecraftforge:forge:${property("minecraft_version")}-${property("forge_version")}")
    annotationProcessor("org.spongepowered:mixin:0.8.5:processor")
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
        attributes["MixinConfigs"] = "cleanvillage.mixins.json"
    }
    from(rootProject.file("LICENSE"))
    finalizedBy("reobfJar")
}
