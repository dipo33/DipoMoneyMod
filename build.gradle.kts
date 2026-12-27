import com.gtnewhorizons.retrofuturagradle.minecraft.RunMinecraftTask

plugins {
    `java-library`
    id("com.gtnewhorizons.retrofuturagradle") version "2.0.3"
}

group = "com.dipo33.moneymod"
version = System.getenv("VERSION") ?: providers.gradleProperty("modVersion").get()
base.archivesName = "dipomoneymod"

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
    outputClassName = "com.dipo33.moneymod.Tags"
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
    val dir = file(if (name.contains("Server")) "run/1.12.2/server" else "run/1.12.2/client")
    setWorkingDir(dir)
    doFirst { dir.mkdirs() }
}
