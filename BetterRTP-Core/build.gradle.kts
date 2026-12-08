import org.gradle.api.file.DuplicatesStrategy
import org.gradle.api.tasks.bundling.Jar

plugins {
    id("org.gradle.java-library")
}

dependencies {
    compileOnly(libs.paper.api)
    compileOnly(libs.vault)
    compileOnly(libs.worldguard)
    compileOnly(libs.redprotect.core)
    compileOnly(libs.redprotect.spigot) {
        // Transitives not used by BetterRTP and unresolvable (broken POMs upstream)
        exclude(group = "de.keyle", module = "mypet")
    }
    compileOnly(libs.factions.uuid)
    compileOnly(libs.landsapi)
    compileOnly(libs.protocollib)
    compileOnly(libs.towny)
    compileOnly(libs.griefprevention)
    compileOnly(libs.kingdoms)
    compileOnly(libs.griefdefender)
    compileOnly(libs.pueblos)
    compileOnly(libs.essentialsx) {
        exclude(group = "org.bstats")
    }
    compileOnly(libs.saber.factions) {
        exclude(group = "com.sk89q.worldguard", module = "worldguard-bukkit")
        // Transitives not used by BetterRTP and unresolvable (broken POMs upstream)
        exclude(group = "net.dv8tion", module = "JDA")
        exclude(group = "me.rayzr522", module = "jsonmessage")
        exclude(group = "com.jagrosh", module = "jda-utilities-commons")
    }
    compileOnly(libs.placeholderapi)
    compileOnly(libs.huskclaims)
    compileOnly(libs.husktowns)
    compileOnly(libs.plots)
    compileOnly(libs.crashclaim)
    compileOnly(libs.json.simple)
    compileOnly(files("../lib/FactionsBridge-1.3.8.jar"))
    compileOnly(files("../lib/Residence5.1.4.1.jar"))

    implementation(libs.bettersync)
    implementation(libs.particle)

    testImplementation(libs.paper.api)
    testImplementation(libs.json.simple)
    testImplementation(libs.junit)
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

// Single shaded jar: compiler output plus the compile-scope libraries
// (BetterSync, particle and their transitives), as the old Maven shade did.
tasks.named<Jar>("jar") {
    archiveBaseName.set("BetterRTP")
    archiveClassifier.set("")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    val runtimeFiles = configurations.named("runtimeClasspath").get()
    from(runtimeFiles.map { zipTree(it) })
}
