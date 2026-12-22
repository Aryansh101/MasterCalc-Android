# -------------------------------------------------------
# Calculator App — R8 / ProGuard Rules
# Compatible with R8 Full Mode
# -------------------------------------------------------

# Keep annotations — required by Compose and Kotlin reflection
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes EnclosingMethod
-keepattributes InnerClasses

# Kotlin metadata — essential for Kotlin to function correctly after obfuscation
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**
-dontwarn kotlinx.**

# Jetpack Compose runtime — keep what R8 full mode might be too aggressive about
-keep class androidx.compose.runtime.** { *; }
-dontwarn androidx.compose.**

# Kotlin Coroutines — used internally by lifecycle-runtime-ktx
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-dontwarn kotlinx.coroutines.**

# Remove ALL log calls in release — reduces size and hides internals from attackers
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
    public static int e(...);
    public static int wtf(...);
}

# Keep our app's own classes intact
# If you see crashes in release that don't happen in debug,
# it means R8 removed something it shouldn't — add that class here
-keep class com.example.calculatorapp.** { *; }