# Perubahan dari upstream (Meteor Client)

Fork ini berbasis **branch `1.21.11`** dari [MeteorDevelopment/meteor-client](https://github.com/MeteorDevelopment/meteor-client) (GPL-3.0), target Minecraft 1.21.11. Sesuai kewajiban GPL-3.0 bagian 4, berikut daftar perubahannya:

## Identitas mod

| Berkas | Perubahan |
|---|---|
| `src/main/resources/fabric.mod.json` | `name`: "Meteor Client" → **"Open Client"**; `id`: `meteor-client` → **`open-client`**; ikon, kontak, dan custom keys (`open-client:*`) disesuaikan; author fork ditambahkan; link Discord Meteor dihapus |
| `gradle.properties` | `archives_base_name`: `meteor-client` → `open-client` |
| `settings.gradle.kts` | `rootProject.name` → `open-client` |
| `build.gradle.kts` | Path access-widener & artifactId maven → `open-client` |
| `MeteorClient.java` | `MOD_ID` → `"open-client"` (folder config jadi `config/open-client/`) |
| `src/main/resources/*.mixins.json` | Rename file → `open-client*.mixins.json` |
| `src/main/resources/*.accesswidener` | Rename file → `open-client.accesswidener` |
| `assets/meteor-client/` | Rename folder → `assets/open-client/` (termasuk lang, fonts, textures, shaders, icon) |

## UI & tampilan

### Theme baru dari nol (`gui/themes/openclient/`)

Menu dirender oleh theme baru **`OpenClientTheme`** yang ditulis dari scratch (±24 kelas widget sendiri, package `meteordevelopment.meteorclient.gui.themes.openclient.*`) — bukan modifikasi visual theme Meteor:

| Elemen | Meteor | Open Client |
|---|---|---|
| Header window | Bar penuh warna aksen (ungu) | Strip gelap `#0B0D13` + **garis aksen teal 2px** di bawahnya |
| Tab top bar | Tombol polos abu | Tab aktif **berwarna teal + underline teal**, tab non-aktif teks sekunder |
| Module aktif | Latar abu-abu + bar aksen ungu | **Tint teal** + bar aksen teal + **judul module berubah teal** |
| Border umum | Hitam pekat | Slate `#2E3542` (hover/pressed lebih terang) |
| Slider | Handle lingkaran | **Handle tegak ala fader** + track teal |
| Checkbox | Kotak kecil di tengah | **Fill teal penuh** |
| Separator | Gradasi putih | **Gradasi teal yang memudar ke tepi** |
| Tombol konfirmasi | Balik warna hitam-putih | Balik warna **teal** |
| Alignment module (default) | Center | **Left** (selaras dengan bar aksen) |

- Kelas: `OpenClientTheme`, `OCWidget`, dan widget `OC*` (window, top bar, module, section, slider, textbox, dropdown, button, checkbox, dll.)
- `GuiThemes`: registrasi `OpenClientTheme` (default, `select("Open Client")`) + `MeteorGuiTheme` tetap tersedia sebagai theme legacy **"Meteor"**
- `DefaultSettingsWidgetFactory.WSelectedCountLabel` tidak lagi mewarisi `WMeteorLabel` (kini theme-agnostic via `WLabel`) — menghilangkan ketergantungan factory ke theme Meteor
- `MeteorGuiTheme` (legacy): nama display dikembalikan ke "Meteor"; warna aksen default tetap teal `0,190,180` bila dipilih manual

### Aset & branding

| Berkas | Perubahan |
|---|---|
| `MeteorToast.java` | Warna judul toast → teal `(0, 190, 180)` |
| `assets/open-client/icon.png` | Ikon mod baru (lingkaran terbuka teal, 128×128) |
| `SplashTextResourceSupplierMixin.java` | Splash screen title diganti untuk Open Client |
| `fabric.mod.json` (`open-client:color`) | Warnanya disesuaikan → `0,190,180` |

## String & branding yang tampil ke user

- `ChatUtils.java` — prefix chat `[Meteor]` → `[Open Client]`
- `Hud.java` — group HUD "Meteor" → "Open Client"
- `KeyBinds.java` — kategori keybind (identifier + lang key `key.category.open-client.open-client`) → "Open Client"; key `key.open-client.*`
- `CrashReportMixin.java` — header crash report → `-- Open Client --`
- `BaritonePathManager.java` — display name pathing → "Open Client"
- Deskripsi module & pesan default (DiscordPresence, Spam, AntiAFK, BookBot, MessageAura) → "Open Client"
- Log error internal → "Open Client"

## Yang dihapus (tidak lagi memanggil API/layanan upstream)

- **Capes** — `utils/network/Capes.java` dihapus; mixin render cape (`CapeFeatureRendererMixin`, `ElytraFeatureRendererMixin`) dihapus dari kode & `open-client.mixins.json`; `Capes.init()` dihapus dari perintah `.reload`. Cape Meteor tidak akan tampil; vanilla cape tetap jalan.
- **Online players** — `utils/network/OnlinePlayers.java` dihapus; panggilan `update()`/`leave()` dihapus dari `MinecraftClientMixin` dan shutdown hook `MeteorClient`. Tidak ada data yang dikirim ke `meteorclient.com`.
- **Link dokumentasi UI** diarahkan ke fork ini (`https://github.com/axellpemula/Open-Client`):
  - `NotebotCommand` (`.notebot help`) — sebelumnya wiki Notebot Guide Meteor
  - `DiscordPresence` (tombol "Open documentation.") — sebelumnya wiki Starscript
  - `Swarm` (tombol "Guide") — sebelumnya wiki Swarm Guide
- Contoh alamat `pvp.meteorclient.com` di `ProfileArgumentType` → `play.example.com`
- **Launcher** (`src/launcher/.../Main.java`) — dialog "jalankan jar langsung" di-rebrand: judul & pesan → Open Client (Minecraft 1.21.11), tombol "Open Wiki" → "Open GitHub", URL FAQ Meteor → repo ini
- Password placeholder internal `TheAlteningAccount` tidak diubah (bagian alur autentikasi, tidak ditampilkan ke user).

**Tidak ada lagi panggilan jaringan ke `meteorclient.com` di fork ini.**

## Lainnya

- `.github/` — issue template, funding, dan workflow CI Meteor diganti dengan workflow build sederhana (GitHub Actions, JDK 21) untuk fork ini
- Update checker versi sudah tidak ada di upstream branch ini (dihapus oleh Meteor sendiri) — tidak perlu diubah

## Yang TIDAK diubah (disengaja)

- **Nama package & kelas Java** (`meteordevelopment.meteorclient.*`) — tetap agar kompatibel dengan ekosistem addon Meteor dan memperkecil risiko error; GPL tidak mewajibukan rename internal
- **Entrypoint addon `"meteor"`** — tetap agar addon Meteor tetap bisa dimuat
- **Entrypoint ModMenu & hook BadOptimizations** — fitur integrasi tetap dipertahankan
- **Semua header hak cipta** di setiap file — dipertahankan apa adanya
- **Kode module/fitur** — seluruh module, command, HUD, dan sistem dari Meteor tetap utuh
