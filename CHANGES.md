# Perubahan dari upstream (Meteor Client)

Fork ini berbasis **Meteor Client v0.5.9** ([MeteorDevelopment/meteor-client](https://github.com/MeteorDevelopment/meteor-client), GPL-3.0). Sesuai kewajiban GPL-3.0 bagian 4, berikut daftar perubahannya:

## Identitas mod

| Berkas | Perubahan |
|---|---|
| `src/main/resources/fabric.mod.json` | `name`: "Meteor Client" → **"Open Client"**; `id`: `meteor-client` → **`open-client`**; ikon, kontak, dan custom keys (`open-client:*`) disesuaikan; author fork ditambahkan |
| `gradle.properties` | `archives_base_name`: `meteor-client` → `open-client` |
| `build.gradle` | Path access-widener & artifactId maven → `open-client` |
| `MeteorClient.java` | `MOD_ID` → `"open-client"` (folder config jadi `config/open-client/`) |
| `src/main/resources/*.mixins.json` | Rename file → `open-client*.mixins.json` |
| `src/main/resources/*.accesswidener` | Rename file → `open-client.accesswidener` |
| `assets/meteor-client/` | Rename folder → `assets/open-client/` (termasuk lang, fonts, textures, shaders, icon) |

## UI & tampilan

| Berkas | Perubahan |
|---|---|
| `MeteorGuiTheme.java` | Nama tema default → "Open Client"; warna aksen & checkbox default: ungu `(145, 61, 226)` → **teal `(0, 190, 180)`** |
| `MeteorToast.java` | Warna judul toast → teal `(0, 190, 180)` |
| `assets/open-client/icon.png` | Ikon mod baru (lingkaran terbuka teal) |
| `SplashTextResourceSupplierMixin.java` | Splash screen title diganti untuk Open Client |
| `fabric.mod.json` (`open-client:color`) | Warnanya disesuaikan → `0,190,180` |

## String & branding yang tampil ke user

- `ChatUtils.java` — prefix chat `[Meteor]` → `[Open Client]`
- `Hud.java` — group HUD "Meteor" → "Open Client"
- `KeyBinds.java` — kategori keybind di pengaturan kontrol → "Open Client" (`key.open-client.*`)
- `CrashReportMixin.java` — header crash report → `-- Open Client --`
- `BaritonePathManager.java` — display name pathing → "Open Client"
- `TitleScreenCredits.java` — otomatis menampilkan nama dari `fabric.mod.json`
- Deskripsi module & pesan default (DiscordPresence, Spam, AntiAFK, BookBot, MessageAura) → "Open Client"
- Log error internal → "Open Client"

## Perilaku yang diubah/dihapus

- **Update checker dihapus** (`TitleScreenMixin.java`) — tidak lagi memanggil `meteorclient.com/api/stats` atau menampilkan prompt update ke Meteor
- `AddonManager.java` — website & repo GitHub mod utama menunjuk ke fork ini (`axellpemula/Open-Client`)
- `.github/` — issue template, funding, dan workflow CI Meteor diganti dengan workflow build sederhana untuk fork ini

## Yang dihapus (tidak lagi memanggil API upstream)

- **Capes** — `utils/network/Capes.java` dihapus; mixin render cape (`CapeFeatureRendererMixin`, `ElytraFeatureRendererMixin`) dihapus dari kode & `open-client.mixins.json`. Cape Meteor tidak akan tampil; vanilla cape tetap jalan.
- **Online players** — `utils/network/OnlinePlayers.java` dihapus; panggilan `update()`/`leave()` dihapus dari `MinecraftClientMixin` dan shutdown hook `MeteorClient`. Tidak ada data yang dikirim ke `meteorclient.com`.
- Contoh alamat `pvp.meteorclient.com` di `ProfileArgumentType` → `play.example.com`
- Link dokumentasi UI diarahkan ke fork ini (`https://github.com/axellpemula/Open-Client`):
  - `NotebotCommand` (`.notebot help`) — sebelumnya wiki Notebot Guide Meteor
  - `DiscordPresence` (tombol "Open documentation.") — sebelumnya wiki Starscript
  - `Swarm` (tombol "Guide") — sebelumnya wiki Swarm Guide
- Password placeholder internal `TheAlteningAccount` tidak diubah (bagian alur autentikasi, tidak ditampilkan ke user).

**Tidak ada lagi panggilan jaringan ke `meteorclient.com` di fork ini.**

## Yang TIDAK diubah (disengaja)

- **Nama package & kelas Java** (`meteordevelopment.meteorclient.*`) — tetap agar kompatibel dengan ekosistem addon Meteor dan memperkecil risiko error; GPL tidak mewajibukan rename internal
- **Entrypoint addon `"meteor"`** — tetap agar addon Meteor tetap bisa dimuat
- **Semua header hak cipta** di setiap file — dipertahankan apa adanya
- **Kode module/fitur** — seluruh module, command, HUD, dan sistem dari Meteor tetap utuh
