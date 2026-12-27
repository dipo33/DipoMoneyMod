pluginManagement {
    repositories {
        maven {
            name = "GTNH Maven"
            url = uri("https://nexus.gtnewhorizons.com/repository/public/")
            mavenContent {
                includeGroup("com.gtnewhorizons")
                includeGroup("com.gtnewhorizons.retrofuturagradle")
            }
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "DipoMoneyMod"

// Branches share a working tree, so build output is kept per Minecraft version.
// Set here because some plugin tasks read the build directory as soon as they are applied.
gradle.beforeProject { layout.buildDirectory = file("build/1.12.2") }
