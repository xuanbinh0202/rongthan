# Giữ Android launcher vì Manifest gọi trực tiếp class này.
-keep class com.Scripts.AndroidLauncher { *; }

# Giữ enum methods để tránh lỗi valueOf/values khi release.
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# LibGDX/backend/native.
# Không obfuscate LibGDX để tránh lỗi backend, audio, graphics, freetype, native JNI.
-keep class com.badlogic.gdx.** { *; }
-dontwarn com.badlogic.gdx.**
-dontwarn org.lwjgl.**
-dontwarn com.apple.**

# Giữ annotation/signature cơ bản.
-keepattributes Signature,InnerClasses,EnclosingMethod,*Annotation*

# Cho R8 đổi quyền truy cập để tối ưu tốt hơn.
-allowaccessmodification

# Nếu code có string chứa tên class, R8 sẽ cố update theo tên mới.
-adaptclassstrings

# Làm stacktrace release khó đọc hơn.
-renamesourcefileattribute SourceFile