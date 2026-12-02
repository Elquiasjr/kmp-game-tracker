import java.util.Properties
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.room)
}

// ---------------------------------------------------------------------------
// Chave da API RAWG: lida de local.properties (ou da variável de ambiente
// RAWG_API_KEY, usada na integração contínua) e gerada como código Kotlin em
// build/generated. Assim a chave nunca é versionada no Git.
// ---------------------------------------------------------------------------
val rawgApiKey: String = run {
    val props = Properties()
    val file = rootProject.file("local.properties")
    if (file.exists()) file.inputStream().use { props.load(it) }
    props.getProperty("RAWG_API_KEY") ?: System.getenv("RAWG_API_KEY") ?: ""
}

val generateSecrets by tasks.registering {
    val outputDir = layout.buildDirectory.dir("generated/secrets/kotlin")
    val key = rawgApiKey
    inputs.property("rawgApiKey", key)
    outputs.dir(outputDir)
    doLast {
        val file = outputDir.get()
            .file("br/edu/utfpr/kmptracker/config/Secrets.kt").asFile
        file.parentFile.mkdirs()
        file.writeText(
            """
            |package br.edu.utfpr.kmptracker.config
            |
            |internal object Secrets {
            |    const val RAWG_API_KEY: String = "$key"
            |}
            |""".trimMargin()
        )
    }
}

kotlin {
    // Plugin de biblioteca Android para KMP (AGP 9): substitui androidTarget + android {}
    androidLibrary {
        namespace = "br.edu.utfpr.kmptracker.shared"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions { jvmTarget.set(JvmTarget.JVM_11) }
        androidResources { enable = true }
    }

    listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    jvm() // Desktop

    sourceSets {
        commonMain {
            kotlin.srcDir(generateSecrets)
            dependencies {
                implementation(libs.compose.runtime)
                implementation(libs.compose.foundation)
                implementation(libs.compose.ui)
                implementation(libs.compose.material3)
                implementation(libs.lifecycle.viewmodel.compose)
                implementation(libs.lifecycle.runtime.compose)
                implementation(libs.navigation.compose)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.kotlinx.serialization.json)
                implementation(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
                implementation(libs.room.runtime)
                implementation(libs.sqlite.bundled)
                implementation(libs.coil.compose)
                implementation(libs.coil.network.ktor3)
                // api: androidApp e desktopApp também usam tipos do Koin ao iniciá-lo
                api(project.dependencies.platform(libs.koin.bom))
                api(libs.koin.core)
                implementation(libs.koin.compose)
                implementation(libs.koin.compose.viewmodel)
            }
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
            implementation(libs.ktor.client.mock)
            implementation(libs.compose.ui.test)
        }
        androidMain.dependencies {
            implementation(libs.ktor.client.okhttp)
            api(libs.koin.android)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
        jvmMain.dependencies {
            implementation(libs.ktor.client.okhttp)
            implementation(libs.kotlinx.coroutines.swing)
        }
        jvmTest.dependencies {
            // janela e renderização do Compose para os testes de interface no desktop
            implementation(compose.desktop.currentOs)
        }
    }
}

// O compilador do Room roda pelo KSP, uma vez para cada alvo
dependencies {
    add("kspAndroid", libs.room.compiler)
    add("kspIosArm64", libs.room.compiler)
    add("kspIosSimulatorArm64", libs.room.compiler)
    add("kspJvm", libs.room.compiler)
}

room3 {
    schemaDirectory("$projectDir/schemas")
}
