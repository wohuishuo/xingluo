-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-dontwarn java.lang.invoke.StringConcatFactory

-keep public class app.xingluo.video.MainActivity { *; }
-keep public class app.xingluo.video.BrowserActivity { *; }
-keep public class app.xingluo.video.DownloadService { *; }
-keep public class app.xingluo.video.XingluoFileProvider { *; }
-keep class app.xingluo.video.PeerTube { *; }

-keepattributes Signature,InnerClasses,EnclosingMethod
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
