# Open Client

Mod client utility untuk Minecraft Java Edition (Fabric) — hasil fork dari [Meteor Client](https://github.com/MeteorDevelopment/meteor-client) (branch `1.21.11`) dengan branding dan tampilan UI yang berbeda.

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-brightgreen) ![Fabric](https://img.shields.io/badge/Fabric-Loader-orange) ![License](https://img.shields.io/badge/License-GPL--3.0-blue)

## Tentang

Open Client adalah fork open-source dari Meteor Client. Seluruh fitur module dari Meteor (combat, movement, render, player, world, misc, dll.) tetap tersedia lengkap. Yang membedakan:

- **Branding** — nama mod "Open Client" (id: `open-client`)
- **UI** — theme **Open Client** yang ditulis dari nol (bukan theme Meteor): header gelap beraksen teal, tab dengan underline, module aktif bertint teal, slider fader, ikon & splash baru
- **Konfigurasi terpisah** — folder config sendiri (`config/open-client/`), tidak bentrok dengan Meteor Client asli
- **Tanpa layanan Meteor** — tidak ada panggilan API `meteorclient.com` (cape & online players dihapus), link dokumentasi menunjuk ke repo ini

## Build

Prasyarat: JDK 21.

```bash
./gradlew build
```

Hasil build ada di `build/libs/`. Build otomatis juga berjalan via **GitHub Actions** (tab Actions) setiap push — hasilnya bisa diunduh sebagai artifact.

## Instalasi

1. Install [Fabric Loader](https://fabricmc.net/) untuk Minecraft 1.21.11
2. Letakkan jar hasil build (atau rilis) ke folder `mods/`
3. Jalankan Minecraft — tombol `Right Shift` membuka GUI

## Kepatuhan lisensi (GPL-3.0)

Fork ini didistribusikan di bawah [GNU General Public License v3.0](LICENSE), sama seperti Meteor Client asli. Lihat [CHANGES.md](CHANGES.md) untuk daftar perubahan dari upstream. Seluruh hak cipta asli tetap dipertahankan di header file.

## Kredit

- [Meteor Client](https://github.com/MeteorDevelopment/meteor-client) oleh MineGame159, squidoodly, seasnail, dan kontributor Meteor Development — kode dasar seluruh mod ini
- [Open Client](https://github.com/axellpemula/Open-Client) — fork ini
