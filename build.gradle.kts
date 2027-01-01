// SPDX-FileCopyrightText: 2026 Saalim Quadri <danascape@gmail.com>
// SPDX-License-Identifier: GPL-3.0-or-later

// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.spotless)
}

val generated = listOf("**/build/**", ".gradle/**", ".kotlin/**", ".idea/**", "**/dependencies/**")

fun sources(vararg patterns: String) =
    fileTree(rootDir) {
        include(*patterns)
        exclude(generated)
    }

spotless {
    kotlin {
        target(sources("**/*.kt"))
        ktfmt().kotlinlangStyle()
    }
    kotlinGradle {
        target(sources("**/*.gradle.kts"))
        ktfmt().kotlinlangStyle()
    }
    format("text") {
        target(
            sources(
                "**/*.md",
                "**/*.xml",
                "**/*.toml",
                "**/*.properties",
                "**/.gitignore",
                "**/*.pro",
            ),
        )
        trimTrailingWhitespace()
        endWithNewline()
    }
}

ext {
    val versionMajor = 1
    val versionMinor = 0
    val versionPatch = 0

    set("versionMajor", versionMajor)
    set("versionMinor", versionMinor)
    set("versionPatch", versionPatch)
    set("computedVersionCode", versionMajor * 10000 + versionMinor * 100 + versionPatch)
    set("computedVersionName", "$versionMajor.$versionMinor.$versionPatch")
}
