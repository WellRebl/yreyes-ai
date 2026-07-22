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
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "YrEyes AI"

// Точки сборки приложений под конкретные нейросети (Composition Roots)
include(":app-mediapipe")
//include(":app-hrnet")
//include(":app-hrnet-opt")

// Слои интерфейса и бизнес-логики
include(":android-ui")
include(":domain")
include(":application")

// Инфраструктура общего назначения и утилиты
//include(":data")
//include(":core")

// Инфраструктурные модули ML (плагины-адаптеры)
//include(":ml-models:mediapipe-model")
//include(":ml-models:hrnet-model")
//include(":ml-models:hrnet-opt-model")
include(":ml-models:mediapipe")
include(":data-json")
