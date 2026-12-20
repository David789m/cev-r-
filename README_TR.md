# GameLingo — Android başlangıç projesi

Bu paket GameLingo'nun ilk Android proje iskeletidir. Gaming temalı ana ekranı, temel ayar kontrollerini ve Android üstte gösterim izni ekranına geçişi içerir.

## Şu an çalışanlar
- Kotlin + Jetpack Compose ana ekranı
- Gaming/neon arayüz
- Otomatik çeviri ve çevrimdışı tercih anahtarları (şimdilik arayüz ayarı)
- Android overlay izni ayarına yönlendirme

## Henüz eklenmeyenler
Bu ilk sürüm henüz oyun ekranını yakalamaz, OCR yapmaz, çeviri servisine bağlanmaz ve oyun üstüne metin yerleştirmez. Bunlar sonraki geliştirme adımlarıdır. Arka planı doğal biçimde temizleme özelliği de ayrıca görüntü işleme/inpainting gerektirir; her oyunda kusursuz sonuç garanti edilemez.

## APK oluşturma
Bu projede Android SDK kurulu bir bilgisayarda Android Studio ile `app` modülünü açıp `assembleDebug` çalıştırabilirsiniz.

Bilgisayar olmadan derleme için:
1. GitHub'da yeni ve boş bir repository oluşturun.
2. ZIP içeriğini repository'ye yükleyip `main` dalına gönderin.
3. Repository içindeki **Actions** sekmesine girin.
4. **Build GameLingo APK** iş akışını çalıştırın veya dosyaları `main` dalına gönderin.
5. Tamamlanan iş akışında **Artifacts** bölümünden `GameLingo-debug-apk` dosyasını indirin.
6. ZIP içindeki APK'yı Android telefona indirip kurun. Android, bilinmeyen uygulama yükleme izni isteyebilir.

## Teknik
- Package: `com.gamelingo.app`
- Minimum Android: 10 (API 29)
- Compile/Target SDK: 35
- Java: 17
- Gradle: 8.9
