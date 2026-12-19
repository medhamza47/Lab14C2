plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
 namespace="ma.projet.soapclient"
 compileSdk=35
 defaultConfig { applicationId="ma.projet.soapclient"; minSdk=24; targetSdk=32; versionCode=1; versionName="1.0" }
}
dependencies {
 implementation("androidx.appcompat:appcompat:1.7.0")
 implementation("androidx.recyclerview:recyclerview:1.3.2")
 implementation("com.google.code.ksoap2-android:ksoap2-android:3.6.4")
}

