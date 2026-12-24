# BSMILO

Bağımsız Android launcher. LAUNCH butonu yalnızca telefonda yüklü resmî Brawl Stars uygulamasını Android'in normal uygulama açma mekanizmasıyla başlatır. Oyun dosyalarını değiştirmez ve üçüncü taraf kütüphanesi içermez. Android 6.0+ hedeflenmiştir; target SDK 36 (Android 16).

## Derleme
- JDK 17 veya 21, Gradle 8.11.1 ve Android SDK Platform 36 gereklidir.
- Projeyi Android Studio'da açıp Gradle senkronizasyonunu tamamlayın.
- terminalde: `gradle :app:assembleRelease`
- Çıktı: `app/build/outputs/apk/release/app-release.apk`

## İmza
Release derlemesi için imzalama isteğe bağlıdır. Kendi imzalı APK'nızı üretmek istiyorsanız kök dizinde `signing.properties` oluşturup özel imza anahtarınızın ayarlarını ekleyin. `signing.properties` ve `.jks` dosyaları Git'e eklenmez; anahtarınızı depoya yüklemeyin. Mevcut uygulama güncellemelerini aynı anahtarla imzalayın.

## Doğrulama
Anahtar oluşturulmuş ve okunabilirliği kontrol edilmiştir. Android SDK ve Gradle mevcut olmadığından APK derlemesi ve Android cihaz testi yapılmamıştır.
"# Milo-Client" 
"# Milo-Client" 
