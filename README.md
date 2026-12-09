# TikSave Android

Hybrid Android starter app built with Capacitor. It supports downloading **direct, creator-authorized media URLs** using Android DownloadManager. TikTok share URLs are recognized and routed to the platform's creator-enabled download flow; the app does not scrape private endpoints, bypass download restrictions, or strip watermarks.

## Build an APK

Requirements: Node.js 20+, Java 17, Android SDK (API 35), and Android Studio or command-line Gradle.

```bash
npm install
npx cap add android
mkdir -p android/app/src/main/java/com/tiksave/app
cp native/TikSaveDownloaderPlugin.java android/app/src/main/java/com/tiksave/app/
npx cap sync android
cd android
./gradlew assembleDebug
```

APK output: `android/app/build/outputs/apk/debug/app-debug.apk`

## Native bridge integration

After `npx cap add android`, register the plugin in `MainActivity.java`:

```java
import com.tiksave.app.TikSaveDownloaderPlugin;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override
  public void onCreate(android.os.Bundle savedInstanceState) {
    registerPlugin(TikSaveDownloaderPlugin.class);
    super.onCreate(savedInstanceState);
  }
}
```

The app uses Android DownloadManager. Only enter direct media URLs that you own or have permission to download. Some hosts block direct downloads or require authentication; TikSave does not circumvent those controls.
