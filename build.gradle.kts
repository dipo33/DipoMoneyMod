import com.gtnewhorizons.retrofuturagradle.minecraft.RunMinecraftTask

plugins {
    `java-library`
    id("com.gtnewhorizons.retrofuturagradle") version "2.0.3"
}

group = "sk.dipo.money"
version = System.getenv("VERSION") ?: providers.gradleProperty("modVersion").get()
base.archivesName = "dipomoneymod"

// Branches share a working tree, so build output is kept per Minecraft version.
layout.buildDirectory = file("build/1.12.2")

java {
    toolchain.languageVersion = JavaLanguageVersion.of(8)
    withSourcesJar()
}

minecraft {
    mcVersion = "1.12.2"
    mcpMappingChannel = "stable"
    mcpMappingVersion = "39"
    username = "Developer"
    injectedTags.put("VERSION", project.version.toString())
}

tasks.injectTags {
    outputClassName = "sk.dipo.money.Tags"
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.processResources {
    val props = mapOf("modVersion" to project.version.toString(), "minecraftVersion" to "1.12.2")
    inputs.properties(props)
    filesMatching("mcmod.info") { expand(props) }
}

// Keep worlds and configs apart from the other Minecraft version branches.
tasks.withType<RunMinecraftTask>().configureEach {
    val dir = file("run/1.12.2")
    setWorkingDir(dir)
    doFirst { dir.mkdirs() }
}
