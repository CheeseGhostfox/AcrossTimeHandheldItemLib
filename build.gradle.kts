plugins {
    java
    id("net.neoforged.moddev") version "2.0.144"
}

val modId: String = project.property("mod_id") as String
group = project.property("maven_group") as String
version = project.property("mod_version") as String

base {
    archivesName.set(project.property("archives_base_name") as String)
}

neoForge {
    version = project.property("neoforge_version") as String

    runs {
        create("client") {
            client()
            gameDirectory = file("run/client")
            systemProperty("neoforge.enabledGameTestNamespaces", modId)
        }
        create("server") {
            server()
            gameDirectory = file("run/server")
            programArguments.add("--nogui")
            systemProperty("neoforge.enabledGameTestNamespaces", modId)
        }
    }

    mods {
        create(modId) {
            sourceSet(sourceSets["main"])
        }
    }
}

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://maven.neoforged.net/releases")
}

dependencies {
    // Add third-party library dependencies here if needed
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
    withSourcesJar()
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.processResources {
    val properties = mapOf(
        "id" to modId,
        "version" to project.version,
        "name" to project.property("mod_name") as String,
        "minecraft_version" to project.property("minecraft_version_range") as String,
        "loader_version" to project.property("neoforge_version_range") as String
    )
    filteringCharset = "UTF-8"
    inputs.properties(properties)
    filesMatching("META-INF/neoforge.mods.toml") { expand(properties) }
}

tasks.jar {
    manifest {
        attributes["Implementation-Title"] = "Across Time Handheld Item Lib"
        attributes["Implementation-Version"] = project.version
        attributes["Implementation-Vendor"] = "Across Time Handheld Item Lib Authors"
    }
}
