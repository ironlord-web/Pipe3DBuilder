pluginManagement {
    repositories {
        google()
        maven { url = uri("https://googleapis.com") }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        maven { url = uri("https://googleapis.com") }
    }
}
rootProject.name = "Pipe3DBuilder"
include(":app")
