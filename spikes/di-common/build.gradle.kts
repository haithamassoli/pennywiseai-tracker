// Spike S3 (DI): a KMP module whose commonMain code is wired by Metro and handed to
// :app's Hilt graph at the boundary. Evidence for docs/spikes/s3-di.md, not for merge.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.multiplatform.library)
    alias(libs.plugins.metro)
}

kotlin {
    android {
        namespace = "com.pennywiseai.spikes.di"
        compileSdk = 37
        minSdk = 26
        withHostTest {}
    }

    if (org.jetbrains.kotlin.konan.target.HostManager.hostIsMac) {
        iosArm64()
        iosSimulatorArm64()
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.metrox.viewmodel)
            api(libs.androidx.lifecycle.viewmodel.savedstate)
            implementation(libs.kotlinx.coroutines.core)
        }
        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}
