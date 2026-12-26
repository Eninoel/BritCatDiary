# Add project specific ProGuard rules here.

# Keep Room entities
-keep class com.britcat.diary.data.local.entity.** { *; }

# Keep domain models
-keep class com.britcat.diary.domain.model.** { *; }

# Kotlin serialization
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** { *** Companion; }
-keepclasseswithmembers class kotlinx.serialization.json.** { kotlinx.serialization.KSerializer serializer(...); }
-keep,includedescriptorclasses class com.britcat.diary.**$$serializer { *; }
-keepclassmembers class com.britcat.diary.** { *** Companion; }
-keepclasseswithmembers class com.britcat.diary.** { kotlinx.serialization.KSerializer serializer(...); }

# Firebase
-keep class com.google.firebase.** { *; }
