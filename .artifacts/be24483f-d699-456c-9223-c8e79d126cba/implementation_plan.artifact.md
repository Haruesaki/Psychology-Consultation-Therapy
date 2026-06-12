# Desain UI Profil Psikolog (Dark Mode)

Implementasi desain UI profil berdasarkan gambar yang diberikan dengan penyesuaian tema global dan tab bar (3 menu).

## User Review Required
> [!IMPORTANT]
> Font "Poppins" akan diimplementasikan menggunakan Google Fonts API. Jika perangkat tidak memiliki Google Play Services, font default akan digunakan sebagai cadangan.
> [!NOTE]
> Tab bar akan dibatasi menjadi 3 item: Home, Chat, dan Profil sesuai permintaan.

## Proposed Changes

### [UI Components & Screens]

#### [NEW] [ProfileScreen.kt](file:///C:/Kuliah/coding/kotlin/app/src/main/java/com/example/psikolog/ui/screens/ProfileScreen.kt)
Layar utama profil yang berisi foto profil, nama, handle, tombol edit, dan menu pengaturan.

#### [NEW] [MainScreen.kt](file:///C:/Kuliah/coding/kotlin/app/src/main/java/com/example/psikolog/ui/screens/MainScreen.kt)
Kontainer utama yang mengelola Bottom Navigation (3 tab) dan navigasi antar layar.

#### [NEW] [PlaceholderScreens.kt](file:///C:/Kuliah/coding/kotlin/app/src/main/java/com/example/psikolog/ui/screens/PlaceholderScreens.kt)
Layar sementara untuk Home dan Chat.

### [Theme & Styles]

#### [MODIFY] [Color.kt](file:///C:/Kuliah/coding/kotlin/app/src/main/java/com/example/psikolog/ui/theme/Color.kt)
Menambahkan warna Deep Black, Dark Gray, Cyan, dan Blue Accent sesuai desain sistem.

#### [MODIFY] [Type.kt](file:///C:/Kuliah/coding/kotlin/app/src/main/java/com/example/psikolog/ui/theme/Type.kt)
Mengonfigurasi Poppins sebagai font utama menggunakan Google Fonts.

#### [MODIFY] [Theme.kt](file:///C:/Kuliah/coding/kotlin/app/src/main/java/com/example/psikolog/ui/theme/Theme.kt)
Menyesuaikan `MaterialTheme` agar menggunakan skema warna Dark Mode secara default.

### [Resources]

#### [NEW] [font_certs.xml](file:///C:/Kuliah/coding/kotlin/app/src/main/res/values/font_certs.xml)
Menambahkan sertifikat yang diperlukan untuk Google Fonts.

## Verification Plan

### Automated Tests
- Menjalankan `gradle assembleDebug` untuk memastikan tidak ada kesalahan kompilasi pada UI baru.

### Manual Verification
- Render preview untuk `ProfileScreen` di Android Studio.
- Memastikan gradien dan rounded corners sesuai dengan ketentuan.
