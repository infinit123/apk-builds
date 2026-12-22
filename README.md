# iOS 27 Shell (Samsung Galaxy A17 — Kotlin + Jetpack Compose)

Proiect Android gata de compilat în APK prin **GitHub Actions** (fără PC) sau în **Android Studio**.

## Ce conține arhiva
- `settings.gradle.kts` & `build.gradle.kts`
- `app/build.gradle.kts`
- `gradle/wrapper/gradle-wrapper.properties`
- `gradlew` (script de build pentru Linux/GitHub Actions)
- `.github/workflows/build-apk.yml` (generează automat `app-debug.apk` în Artifacts)
- `app/src/main/AndroidManifest.xml` (declarat ca `HOME` launcher)
- `app/src/main/java/com/ios27/shell/...` (MainActivity, ShellState, AppInfo, LiquidGlass, ControlCenter, HomeScreen)

## Pași rapizi pe GitHub (fără PC)
1. Creează un repository nou pe GitHub.
2. Încarcă fișierele din această arhivă (sau dezarhivează și urcă în repo).
3. Mergi la **Actions → Build APK → Run workflow**.
4. Descarcă artifact-ul `ios27-shell-apk` și instalează `app-debug.apk` pe Samsung Galaxy A17.

> Notă: `gradle-wrapper.jar` nu este inclus binar în această arhivă; workflow-ul GitHub Actions folosește `gradle/gradle-build-action` sau poți rula `gradle wrapper` dacă ai Gradle instalat.
