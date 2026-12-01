/*
 * Copyright 2021 Readium Foundation. All rights reserved.
 * Use of this source code is governed by the BSD-style license
 * available in the top-level LICENSE file of the project.
 */

pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenLocal()
        mavenCentral()
        maven(url = "https://jcenter.bintray.com")
        maven(url = "https://s3.amazonaws.com/repo.commonsware.com")
    }

    // Setting the plugin versions here doesn't work with AGP Upgrade Assistant, but we need
    // it to integrate Readium in submodules.
    // See https://github.com/readium/kotlin-toolkit/pull/97
    plugins {
        id("com.android.application") version ("9.5.3")
        id("com.android.library") version ("9.5.3")
        id("com.google.devtools.ksp") version ("2.3.14")
        id("org.jetbrains.dokka") version ("2.3.0")
        id("org.jetbrains.kotlin.plugin.compose") version ("2.4.21")
        id("org.jetbrains.kotlin.plugin.parcelize") version ("2.4.21")
        id("org.jetbrains.kotlin.plugin.serialization") version ("2.4.21")
        id("org.jlleitschuh.gradle.ktlint") version ("14.2.0")
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenLocal()
        mavenCentral()
        maven(url = "https://jcenter.bintray.com")
        maven(url = "https://s3.amazonaws.com/repo.commonsware.com")
    }
}

rootProject.name = "Readium"

include(":readium:lcp")
project(":readium:lcp")
    .name = "readium-lcp"

include(":readium:navigator")
project(":readium:navigator")
    .name = "readium-navigator"

include(":readium:navigator-media2")
project(":readium:navigator-media2")
    .name = "readium-navigator-media2"

include(":readium:opds")
project(":readium:opds")
    .name = "readium-opds"

include(":readium:shared")
project(":readium:shared")
    .name = "readium-shared"

include(":readium:streamer")
project(":readium:streamer")
    .name = "readium-streamer"

if (System.getenv("JITPACK") == null) {
    include("test-app")
}
