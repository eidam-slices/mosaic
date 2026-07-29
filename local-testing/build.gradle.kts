plugins {
	kotlin("jvm")
	id("org.jetbrains.compose") version "1.11.1"
	id("org.jetbrains.kotlin.plugin.compose")
	application
}

group = "com.jakewharton.mosaic"
version = "0.19.0-SNAPSHOT"

dependencies {
	implementation(project(":mosaic-runtime"))
}

kotlin {
	jvmToolchain(25)
}

application {
	mainClass = "MainKt"
	applicationDefaultJvmArgs = listOf(
		"--enable-native-access=ALL-UNNAMED"
	)
}
