pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/" )
        maven("https://maven.architectury.dev/")
        maven(url = "https://maven.neoforged.net/releases/")
        gradlePluginPortal()
    }
}

rootProject.name = "EvenBetterAdvancements"
include(
		"CommonApi", "Common",
        "FabricApi", "Fabric",
		"NeoForgeApi", "NeoForge",
)