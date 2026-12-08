import org.gradle.api.file.DuplicatesStrategy
import org.gradle.api.tasks.bundling.Jar

plugins {
    id("org.gradle.java-library")
}

dependencies {
    compileOnly(project(":BetterRTP-Core"))
    compileOnly(libs.paper.api)
    compileOnly(libs.protocollib.addons)

    implementation(libs.bettersync)
    implementation(libs.jetbrains.annotations.legacy)
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.named<Jar>("jar") {
    archiveBaseName.set("BetterRTPAddons")
    archiveClassifier.set("")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    val runtimeFiles = configurations.named("runtimeClasspath").get()
    from(runtimeFiles.map { zipTree(it) })
}
