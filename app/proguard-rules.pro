# Add project specific ProGuard rules here.

# Keep all data model classes used by Retrofit/Gson
-keep class in.sevanest.sevanestapp.data.remote.model.** { *; }
-keepnames class in.sevanest.sevanestapp.data.remote.model.**

# Default rules
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
