plugins {
    `java-library`
    id("net.neoforged.moddev") version "2.0.148"
}

base {
    archivesName.set("cleanvillage-neoforge")
}

sourceSets.main {
    java.srcDir(rootProject.file("common/src/main/java"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

neoForge {
    version = property("neo_version") as String
    mods {
        create("cleanvillage") {
            sourceSet(sourceSets.main.get())
        }
    }
    // ./gradlew :neoforge:runClient  (add -PquickPlay=127.0.0.1:25565 to join a local test server)
    runs {
        register("client") {
            client()
            gameDirectory.set(rootProject.file("run/neoforge"))
            (findProperty("quickPlay") as String?)?.let { programArguments.addAll("--quickPlayMultiplayer", it, "--username", "Steve") }
        }
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.processResources {
    val props = mapOf(
        "version" to project.version,
        "minecraft_version" to project.property("minecraft_version"),
        "neo_min_version" to project.property("neo_min_version"),
    )
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("META-INF/neoforge.mods.toml") {
        expand(props)
    }
}

tasks.jar {
    from(rootProject.file("LICENSE"))
}
