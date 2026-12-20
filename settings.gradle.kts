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
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MAD-CS330-Projects"
include(":assignment_q1")
include(":assignment_q2")
include(":assignment_q3")
include(":assignment_q4")
include(":assignment_q5")
include(":lab01")
include(":lab02")
include(":lab03")
include(":lab04")
include(":lab05")
include(":lab06")
include(":lab07")
include(":lab08")
