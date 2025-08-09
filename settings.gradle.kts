pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }


        mavenCentral()
        gradlePluginPortal()
    }
    repositories {
        google()
        mavenCentral()
    }
}



rootProject.name = "FlightInfoApp"
include(":app")
