plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.20" apply false
    // Добавляем KSP с версией, которая подходит под Kotlin 1.9.20
    id("com.google.devtools.ksp") version "1.9.20-1.0.14" apply false
}
