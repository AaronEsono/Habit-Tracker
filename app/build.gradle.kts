import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.jetbrainsKotlinSerialization)
    kotlin("kapt")
    alias(libs.plugins.hilt)
    alias(libs.plugins.ksp)
    alias(libs.plugins.firebase.crashlytics)
    alias(libs.plugins.google.services)
}

val keystorePropertiesFile = rootProject.file("keystore.properties")

val keystoreProperties = Properties().apply {
    require(keystorePropertiesFile.isFile) {
        "No se encuentra keystore.properties en la raíz del proyecto"
    }

    keystorePropertiesFile.inputStream().use { input ->
        load(input)
    }
}

android {
    namespace = "aeb.proyecto.habittracker"
    compileSdk = 36

    defaultConfig {
        applicationId = "aeb.proyecto.habittracker"
    }

    defaultConfig {
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName =  project.properties["versionName"].toString()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    signingConfigs {
        create("release") {
            storeFile = rootProject.file(
                keystoreProperties.getProperty("storeFile")
                    ?: error("Falta storeFile en keystore.properties")
            )

            storePassword = keystoreProperties.getProperty("storePassword")
                ?: error("Falta storePassword en keystore.properties")

            keyAlias = keystoreProperties.getProperty("keyAlias")
                ?: error("Falta keyAlias en keystore.properties")

            keyPassword = keystoreProperties.getProperty("keyPassword")
                ?: error("Falta keyPassword en keystore.properties")
        }
    }

    buildTypes {
        debug {
            isDebuggable = false
        }

        release {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )

            signingConfig = signingConfigs.getByName("release")
        }
    }

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }

    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
        }
    }

    buildFeatures{
        compose = true
        buildConfig = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.3"
    }

    packaging {
        resources {
            excludes += "/META-INF/LICENSE.md"
            excludes += "/META-INF/LICENSE-notice.md"
            // excludes += "/META-INF/LICENSE.txt"
            // excludes += "/META-INF/NOTICE.txt"
        }
    }
}

dependencies {
    implementation(projects.core.datastore)
    implementation(projects.core.room)
    implementation(projects.core.firestore)
    implementation(projects.core.authentication)
    implementation(projects.core.analytics)
    implementation(projects.core.alarmManager)
    implementation(projects.core.ui)
    implementation(projects.core.language)
    implementation(projects.core.domain)
    implementation(projects.core.stopWatch)

    implementation(projects.feature.settings)
    implementation(projects.feature.save)
    implementation(projects.feature.logIn)
    implementation(projects.feature.addHabit)
    implementation(projects.feature.habit)
    implementation(projects.feature.statistics)
    implementation(projects.feature.timer)
    implementation(projects.feature.attributions)

    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.runtime.livedata)
    implementation(libs.play.services.tflite.support)
    implementation(libs.androidx.appcompat)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    //NavController
    implementation(libs.androidx.navigation.compose)

    //Serializable
    implementation (libs.kotlinx.serialization.json)

    //Material 3
    implementation(libs.material3)
    implementation(libs.androidx.material3.adaptive.navigation.suite)

    //Mas iconos
    implementation(libs.material.icons.extended)

    // Integración de Hilt con Compose
    implementation(libs.androidx.hilt.navigation.compose)

    //Room
    implementation(libs.androidx.room.runtime)
    ksp (libs.androidx.room.compiler)
    implementation(libs.androidx.room.ktx)

    //Gson
    implementation(libs.gson)

    //Permissions
    implementation (libs.androidx.activity.compose)

    //Datastore
    implementation(libs.androidx.datastore.preferences)

    //Firebase
    implementation(platform(libs.firebase.bom))

    //Analytics
    implementation(libs.firebase.analytics)

    //Authentication
    implementation(libs.firebase.auth.ktx)

    //Crashlytics
    implementation(libs.firebase.crashlytics)

    //Firestore
    implementation(libs.firebase.firestore.ktx)

    //Android credentials
    implementation(libs.androidx.credentials)
    implementation(libs.androidx.credentials.play.services.auth)

    //Google id
    implementation(libs.googleid)

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    //Datastore
    implementation(libs.androidx.datastore.preferences)

    //Adaptative
    implementation(libs.material3.adaptive.navigation.suite)

    //Android test
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.espresso.intents)
    androidTestImplementation(libs.kotlinx.coroutines.test)
    androidTestImplementation(libs.mockk.mockk)
    androidTestImplementation(libs.turbine)
    androidTestImplementation(libs.mockito.mockito.core)
    androidTestImplementation(libs.mockito.kotlin)

    //Test
    testImplementation(libs.mockk.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.mockito.mockito.core)
    testImplementation(libs.mockito.kotlin)
    testImplementation(libs.turbine)
    testImplementation(libs.roboelectric)

    debugImplementation(libs.androidx.ui.test.manifest)
}
