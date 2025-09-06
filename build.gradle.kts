plugins {
    kotlin("jvm") version "2.2.0"
    id("org.jetbrains.intellij.platform")
}

group = "io.github.opletter"
version = "0.1.0-SNAPSHOT"

dependencies {
    intellijPlatform {
        @Suppress("DEPRECATION") // Replacement doesn't work (until 2025.3?)
        intellijIdeaUltimate("2025.1.5")
    }
}

intellijPlatform {
    buildSearchableOptions = false
    instrumentCode = false
    caching.ides.enabled = true

    pluginConfiguration {
        id = "$group.select-file-plus"
        name = "Select File Plus"
        version = project.version.toString()
        description = "Adds the \"Select Opened File\" action to the Commit tool window. See <a href=\"https://youtrack.jetbrains.com/issue/IJPL-73117\">IJPL-73117</a>."
        vendor.name = group.toString()
        ideaVersion {
            sinceBuild = "242"
            untilBuild = provider { null }
        }
    }
}