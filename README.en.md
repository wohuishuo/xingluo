<div align="center">

<h1>✨ Xingluo (星落) v2.1.0</h1>

<p>
  <strong>Cute, ultra-lightweight, open-source Android 9+ native video &amp; gallery downloader</strong><br/>
  <sub>Pure Java + OkHttp + R8 Shrinking · Only 0.80 MB (837 KB) · Interactive Resolution Picker · Swipe Drawer</sub>
</p>

<p>
  <a href="README.md">简体中文</a> ·
  <b>English</b> ·
  <a href="README.ja.md">日本語</a> ·
  <a href="README.zh-TW.md">繁體中文</a> ·
  <a href="README.es.md">Español</a>
</p>

<p>
  <a href="https://github.com/wohuishuo/xingluo/releases/latest"><img src="https://img.shields.io/badge/Release-v2.1.0-745B9C?style=flat-square" alt="Release v2.1.0"></a>
  <img src="https://img.shields.io/badge/Android-9.0%2B%20(API%2028%2B)-5B8C68?style=flat-square" alt="Android 9+">
  <img src="https://img.shields.io/badge/APK-0.80%20MB%20(837%20KB)-8B6FC2?style=flat-square" alt="APK 0.80 MB">
  <img src="https://img.shields.io/badge/Engine-Pure%20Java%20%2B%20OkHttp%204.12-6A5495?style=flat-square" alt="Pure Java + OkHttp">
  <img src="https://img.shields.io/badge/Tests-86%2F86%20Passed-4E8B63?style=flat-square" alt="Unit Tests">
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-MIT-B59CE2?style=flat-square" alt="MIT License"></a>
</p>

</div>

---

> **v2.1.0 Polish & Size Breakthrough**: With R8 code/resource shrinking and removal of unused legacy raster assets, the signed **Android 9+ (`minSdk 28`, `targetSdk 35`)** APK dropped by 81% to just **0.80 MB (837 KB)** while keeping the same signing certificate for seamless upgrades over v1.x/v2.0. Features a brand-new **interactive resolution/format picker** (`QualityPickerSheet`), cookie-aware **Douyin 1080p+ multi-bitrate parsing**, **swipe-right-to-open toolkit drawer**, crisp vector icons, 768px XiaoXing WebP sprites, and clean **Markdown-free in-app release notes**.

---

## 📸 Screenshots (Responsive Desktop & Mobile Layout)

<p align="center">
  <img src="docs/images/v2.1-home.png" alt="v2.1 Home &amp; Living XiaoXing" width="250"/>&nbsp;
  <img src="docs/images/v2.1-picker.png" alt="Resolution Picker Sheet" width="250"/>&nbsp;
  <img src="docs/images/v2.1-drawer.png" alt="Swipe-to-Open Toolkit Drawer" width="250"/>&nbsp;
  <img src="docs/images/v2.0-doctor.png" alt="Network &amp; VPN Doctor" width="250"/>
</p>
<p align="center">
  <img src="docs/images/v2.0-collection.png" alt="Collection &amp; 16-week Heatmap" width="250"/>&nbsp;
  <img src="docs/images/v2.0-taste-card.png" alt="Taste Card Insights" width="250"/>&nbsp;
  <img src="docs/images/v2.0-accounts.png" alt="Account Pass Center" width="250"/>&nbsp;
  <img src="docs/images/v2.0-settings.png" alt="Preferences &amp; Toggle" width="250"/>
</p>

- **v2.1 Home & Interactive Resolution Picker**: Crisp 768px XiaoXing mascot, smart Paste & Resolve, and `QualityPickerSheet` listing every resolution, codec, fps, and estimated size before downloading.
- **Swipe Drawer & Toolkit**: Swipe right from the left half to pull open the drawer cleanly; crisp redrawn vector icons, OAuth/cookie Account Pass Center, parallel CN + Global VPN Doctor, and Pure-Java BitTorrent.
- **Collection Bag & 16-Week Heatmap**: Real resolution & byte-size metadata, keyword search/filters, and 24-hour usage insights.

---

## ✨ What's New in v2.1.0 & v2.0.0

### Interactive Resolution Picker & Douyin 1080p+ Fix (v2.1.0)
- **Pick Before Downloading (`QualityPickerSheet`)**: Instead of auto-downloading blindly, Xingluo resolves **all available video & audio variants** (4K / 1080p60 / 1080p / 720p / 480p / audio-only) showing actual dimensions, codec (`HEVC` / `H.264` / `AV1`), fps, and estimated size, then starts immediately from the pre-resolved bundle without re-fetching. (Toggleable in Preferences.)
- **Douyin Cookie-Aware 1080p+ Fix**: Desktop web detail API & desktop SSR pages now run **before** mobile `iesdouyin` share fallback so your `www.douyin.com` login cookies unlock full `bit_rate[]` streams (`1080p HEVC/H.264`), alongside a guest `1080p · 原画尝试` fallback option.
- **Swipe-to-Open Drawer & Crisp UI**: Swipe right anywhere on the left half of the screen (avoiding horizontal chip scrollers and text selection) to pull out `StarDrawer`; swipe down to dismiss sheets; re-engineered adaptive vector launcher icons & padding-aware crisp `Ui.Icon` strokes; rebuilt 768px mascot WebPs; clean Markdown-free updater notes; and **R8 shrinking down to `0.80 MB` (`837 KB`)**.

### Speed, Protocols & Multi-Platform Coverage
- **1–5 Concurrent Tasks & 1–8 Thread Range Engine**: `SegmentedDownloader` powered by OkHttp 4.12 supports parallel byte-range chunks with `.part` resume checkpoints and real-time file size / resolution readout.
- **HLS + AES-128 + Live Stream Recording**: Handles `m3u8` master/media playlists, AES-128 decryption, pure-Java MPEG-TS/AAC muxing to standard MP4 via `MediaMuxer` (`TsToMp4Muxer`), and HTTP-FLV live recording with one-tap **"Stop & Save"**.
- **Pure-Java BitTorrent & WebSeed (BEP-0019)**: Parse `.torrent` / `magnet:` links and fetch pieces natively without bundling heavy C/C++ `.so` libraries.
- **CN, ACGN, Global & AI Platforms**:
  - **Bilibili**: WBI signing, `try_look=1`, HEVC/AVC, Live streams, creator & tag capture.
  - **Douyin & Kuaishou & Xiaohongshu**: Watermark-free video plus **Douyin Photo Albums (`图文`, `aweme_type=68`)** and lossless XHS image galleries.
  - **Pixiv**: Single multi-page artworks and **`/users/<uid>` artist batch downloads** organized into `Pixiv/<Artist>_<UID>/` with tag-enriched filenames and smart `ImageFilter` (skips avatars, banners, tiny icons, and optional AI-tagged works).
  - **Global & AI Share Pages**: YouTube, X/Twitter, TikTok, Reddit, Vimeo, Weibo, AcFun, PeerTube (MP4 + HLS), plus public Civitai, Runway, Luma, Jimeng, Kling, and Hailuo share links.
  - **Cloud Drives**: Quark, Baidu Netdisk (with share-code extraction), and Lanzou multi-thread acceleration.

### UX Fixes, Gestures & Visual Polish (Addressing [Issue #1](https://github.com/wohuishuo/xingluo/issues/1) & Community Feedback)
- **Full-Resolution Picker & Douyin 1080p+ Fix**: Douyin desktop web API + desktop SSR priority sends `www.douyin.com` login cookies first to unlock `1080p` / `2K` streams instead of capping at 720p mobile shares; all resolved qualities (resolution, codec, FPS, estimated size) appear in the interactive picker before downloading (no blind auto-download).
- **Edge Swipe Drawer & Sheet Gestures**: Swipe right from the left side of the screen (while preserving text-selection drags in the input box) to smoothly pull open the side drawer; drag sheets down by their top handle to dismiss.
- **Crisp Vector Icons & 768×768 Mascot**: Fixed `Ui.Icon` padding/stroke clipping, redesigned a crisp layered vector adaptive launcher icon (`ic_launcher_fg/bg/monochrome`), removed the unused legacy `mascot.png`, and upgraded XiaoXing sprites to sharp `768×768` WebPs.
- **Readable Clean Release Notes & R8 Ultra-Compact APK**: Release descriptions are formatted without raw Markdown characters in `UpdateSheet`; R8 shrinking and resource trimming compact the release APK down to **0.80 MB (837 KB)** while keeping launch instant.
- **Fixed WebView Account Pass Center, VPN Doctor & Companion**: Supports third-party cookies and multi-window OAuth popups, parallel CN + Global connectivity diagnostics, the bundled browser extension (`browser-extension/`), 16-week collection heatmap, and Taste Card.

---

## 📊 Honest Verification & Comparison

| Dimension | Xingluo v2.1.0 | Seal / YTDLnis | NewPipe | Cobalt | gallery-dl |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **APK Footprint** | **0.80 MB / 837 KB (Java + R8)** | ~50–90 MB (embedded Python/yt-dlp/FFmpeg) | ~10 MB | Web/API server | CLI via Termux |
| **Min Android** | **Android 9+ (API 28)** | Android 7+ | Android 5+ | Browser | Android Termux |
| **Pixiv Artist Batch & CN Photo Albums** | **Built-in native** | Limited outside yt-dlp video focus | N/A | N/A | Very strong CLI, no mobile UI |
| **VPN / Network Doctor** | **Built-in parallel probe** | Raw CLI logs | Basic error prompt | Server-side | CLI traceback |
| **Heavy DRM / Edge Muxing** | Lightweight native scope | **Strongest** (full `yt-dlp`+`ffmpeg`) | Strong on YouTube | High server availability | N/A |

### What Was Verified for v2.1.0
- **Live Android 16 Emulator (`emulator-5560`)**:
  - Clean upgrade over `v2.0.0` (matching V3 cert SHA-256 `a1c38981a0945d9e0904b37d314797750d6237c450a19087ed4587bdf6c64d67`), `SmokeInstrumentation` (`16/16` checks `OK`).
  - Verified left-to-right swipe-to-open drawer gesture, crisp `768×768` mascot and sharp vector toolbar/drawer icons (`v2.1-home.png`, `v2.1-drawer.png`).
  - Verified `QualityPickerSheet` triggered by `xingluo://download?url=https://b23.tv/y7xiWGg` displaying all 7 selectable variants without blind auto-downloading (`v2.1-picker.png`), and completing a full `5,930,435`-byte MP4 download under R8 release mode with zero runtime exceptions.
- **86 / 86 Unit Tests + Lint**: Zero errors across extractors (including Douyin `www.douyin.com` cookie priority & `bit_rate[]` multi-variant extraction), HLS AES-128, `TsToMp4Muxer`, BitTorrent/magnet, `UpdateChecker.formatNotesForApp(...)`, `ImageFilter`, `NetworkDoctor`, and `ActivityStats`.

---

## 🛠️ Build from Source

Requires **JDK 17+** and **Android SDK (`compileSdk 37`, `buildToolsVersion '37.0.0'`, `minSdk 28`)**:

```bash
./gradlew :app:testDebugUnitTest
./gradlew :app:lintDebug :app:assembleRelease
```

See [docs/release-2.1.0.md](docs/release-2.1.0.md) for full release notes and [docs/OPEN_SOURCE_REFERENCES.md](docs/OPEN_SOURCE_REFERENCES.md) for clean-room credits. MIT Licensed.
