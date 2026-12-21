enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
  repositories {
    gradlePluginPortal()
    mavenCentral()
    maven("https://maven.fabricmc.net/")
    maven("https://maven.neoforged.net/releases/")
    maven("https://maven.architectury.dev/")
    maven("https://repo.jpenilla.xyz/snapshots/")
  }
  includeBuild("build-logic")
}

plugins {
  id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "squaremap"

setupSubproject("api")
setupSubproject("common")
setupSubproject("paper")
// setupSubproject("fabric") // not ported to 26.4.1: this branch builds Paper/Folia only
// setupSubproject("neoforge") // not ported to 26.4.1: this branch builds Paper/Folia only
// setupSubproject("sponge") // not ported to 26.4.1: this branch builds Paper/Folia only
// setupSubproject("demo") // not ported to 26.4.1: this branch builds Paper/Folia only

fun setupSubproject(moduleName: String) {
  val name = "squaremap-$moduleName"
  include(name)
  val proj = project(":$name")
  proj.projectDir = file(moduleName)
}
