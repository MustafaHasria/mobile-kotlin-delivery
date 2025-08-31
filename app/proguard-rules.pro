# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile
-keep public class com.ea.eaapp.core.generic.dto.** { *; }

-keep public class com.ea.eaapp.features.address.data.response.** { *; }
-keep public class com.ea.eaapp.features.address.data.request.** { *; }

-keep public class com.ea.eaapp.features.auth.data.response.** { *; }
-keep public class com.ea.eaapp.features.auth.data.request.** { *; }

-keep public class com.ea.eaapp.features.favorite.data.response.** { *; }
-keep public class com.ea.eaapp.features.favorite.data.request.** { *; }

-keep public class com.ea.eaapp.features.home.data.response.** { *; }
-keep public class com.ea.eaapp.features.home.data.request.** { *; }

-keep public class com.ea.eaapp.features.markets.data.response.** { *; }
-keep public class com.ea.eaapp.features.markets.data.request.** { *; }

-keep public class com.ea.eaapp.features.order.data.response.** { *; }
-keep public class com.ea.eaapp.features.order.data.request.** { *; }

-keep public class com.ea.eaapp.features.profile.data.response.** { *; }
-keep public class com.ea.eaapp.features.profile.data.request.** { *; }

-keep public class com.ea.eaapp.features.restaurant.data.response.** { *; }
-keep public class com.ea.eaapp.features.restaurant.data.request.** { *; }

-keep public class com.ea.eaapp.features.search.data.response.** { *; }
-keep public class com.ea.eaapp.features.search.data.request.** { *; }

-keep public class com.ea.eaapp.features.special_order.data.response.** { *; }
-keep public class com.ea.eaapp.features.special_order.data.request.** { *; }

-keep public class com.ea.eaapp.features.meal.data.response.** { *; }
-keep public class com.ea.eaapp.features.meal.data.request.** { *; }

-keep public class com.ea.eaapp.features.combo.data.response.** { *; }
-keep public class com.ea.eaapp.features.combo.data.request.** { *; }