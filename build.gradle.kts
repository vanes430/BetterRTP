import com.diffplug.gradle.spotless.FormatExtension
import com.diffplug.gradle.spotless.SpotlessExtension
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.jvm.toolchain.JavaLanguageVersion

plugins {
    id("com.diffplug.spotless") version "8.12.0" apply false
}

// Shared conventions for BetterRTP-Core and BetterRTPAddons.
// paper-api is the single Minecraft API (no spigot-api); it resolves
// dynamically to the latest 26.1.2 build.

subprojects {
    version = when (path) {
        ":BetterRTP-Core" -> "3.6.16"
        ":BetterRTPAddons" -> "1.8.12"
        else -> "1.0.0"
    }
    group = "me.SuperRonanCraft"

    plugins.withId("org.gradle.java-library") {
        extensions.configure<JavaPluginExtension> {
            toolchain {
                languageVersion.set(JavaLanguageVersion.of(25))
            }
        }
    }

    apply(plugin = "com.diffplug.spotless")
    extensions.configure<SpotlessExtension> {
        java {
            googleJavaFormat()
            removeUnusedImports()
            trimTrailingWhitespace()
            endWithNewline()
        }
    }

    // Legacy VaultAPI drags in an ancient org.bukkit:bukkit providing the same
    // Gradle capability as paper-api; always select the paper-api.
    configurations.configureEach {
        resolutionStrategy.capabilitiesResolution {
            withCapability("org.bukkit:bukkit") {
                select("io.papermc.paper:paper-api:26.1.2.build.+")
            }
        }
        // Legacy transitive APIs (RedProtect etc.) must not drag in old Spigot/Destroystokyo paper-api.
        exclude(group = "org.spigotmc", module = "spigot-api")
        exclude(group = "com.destroystokyo.paper", module = "paper-api")
    }

    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://jitpack.io")
        maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
        maven("https://nexus.hc.to/content/repositories/pub_releases")
        maven("https://maven.enginehub.org/repo/")
        maven("https://raw.githubusercontent.com/FabioZumbi12/RedProtect/mvn-repo/")
        maven("https://ci.ender.zone/plugin/repository/everything/")
        maven("https://repo.dmulloy2.net/nexus/repository/public/")
        maven("https://repo.essentialsx.net/releases/")
        maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
        maven("https://repository.minecodes.pl/releases")
        maven("https://repo.william278.net/releases")
        maven("https://libraries.minecraft.net/")
    }

    tasks.withType<ProcessResources>().configureEach {
        val pv = version.toString()
        inputs.property("projectVersion", pv)
        filesMatching(listOf("plugin.yml", "paper-plugin.yml")) {
            expand("projectVersion" to pv)
        }
    }
}
