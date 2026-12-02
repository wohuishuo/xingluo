<div align="center">

<h1>✨ 星落 Xingluo v2.1.0</h1>

<p>
  <strong>可爱、超轻量、开源的 Android 9+ 原生视频与图文全能下载器</strong><br/>
  <sub>原生纯 Java + OkHttp + R8 瘦身 · 仅 0.80 MB（837 KB）· 全分辨率自选 / 左滑抽屉 · 无广告无追踪</sub>
</p>

<p>
  <b>简体中文</b> ·
  <a href="README.en.md">English</a> ·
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

> **v2.1.0 轻量极速打磨版**：启用 R8 代码与资源瘦身并移除冗余大图，将 **Android 9+（`minSdk 28`, `targetSdk 35`）** 安装包从 4.45 MB 一举压缩到 **0.80 MB（837 KB）**，保留同一把签名密钥可直接覆盖升级。全新加入 **下载前全清晰度/格式自选弹窗**、**抖音 1080p+ 登录态优先与多码率列表解析**、**左侧向右轻滑拉出工具箱抽屉**、**高清矢量自适应图标与 768px 小星表情**，以及 **原生去 Markdown 更新日志排版**。

---

## 📸 界面与交互展示（适配移动端浏览）

<p align="center">
  <img src="docs/images/v2.1-home.png" alt="v2.1 首页与活体小星" width="250"/>&nbsp;
  <img src="docs/images/v2.1-picker.png" alt="全清晰度与格式自选" width="250"/>&nbsp;
  <img src="docs/images/v2.1-drawer.png" alt="左滑拉出工具箱抽屉" width="250"/>&nbsp;
  <img src="docs/images/v2.0-doctor.png" alt="网络与 VPN 诊断" width="250"/>
</p>
<p align="center">
  <img src="docs/images/v2.0-collection.png" alt="收藏袋与 16 周热力图" width="250"/>&nbsp;
  <img src="docs/images/v2.0-taste-card.png" alt="趣味偏好画像" width="250"/>&nbsp;
  <img src="docs/images/v2.0-accounts.png" alt="账号通行证中心" width="250"/>&nbsp;
  <img src="docs/images/v2.0-settings.png" alt="小小偏好与设置" width="250"/>
</p>

- **v2.1 首页 & 全清晰度自选**：768px 高清重绘小星伴侣、粘贴并解析，弹窗列出全部分辨率/编码/FPS/预估大小，拒绝盲下；
- **左滑抽屉 & 工具箱**：从左侧向右轻滑即可平滑拉出抽屉，集成高清矢量图标、账号通行证、国内外网络诊断、并发与纯 Java 磁力下载；
- **收藏袋与 16 周热力图**：展示真实像素分辨率、文件体积、关键词搜索筛选与 24h 活跃偏好画像。

---

## ✨ v2.1.0 核心新特性与优化

### 1. 全清晰度自选 · 抖音 1080p+ 修复 · 告别盲下
- **下载前自选清晰度弹窗 (`QualityPickerSheet`)**：默认先抓取 **全部可用分辨率与格式列表**（4K / 1080p60 / 1080p / 720p / 480p / 纯音频），标明实际像素宽高、编码（HEVC / H.264 / AV1）、帧率与预估文件大小，由你点选后直接起速下载，零二次重复解析；也可随时在「小小偏好」一键切回自动下载。
- **抖音 1080p+ 登录态优先与多码率列表解析**：修复此前即便已登录抖音、仍优先命中仅返回 720p 的移动端分享页的问题；现优先带着本地 `www.douyin.com` Cookie 请求桌面详情接口与桌面页面，完整列出多档 `bit_rate`（含 1080p HEVC / H.264），并在访客仅见 ≤720p 时提供「1080p · 原画尝试」与行内快速登录提示。
- **B站 / 快手 / 小红书 / YouTube / X / TikTok / Vimeo / PeerTube** 全部接入 `MediaVariant` 统一清晰度列表与体积估算。

### 2. 手势体验、高清图标与 0.80 MB 极限瘦身
- **左滑手势呼出工具箱抽屉**：在首页左侧区域向右轻滑即可跟手拉开「星落工具箱」抽屉，自动避让横滑平台标签与输入框选字；向左滑合上抽屉，底部弹窗亦支持向下轻拉关闭。
- **重绘高清自适应图标与 768px 活体小星**：重新设计矢量自适应启动图标（星空渐变底 + 暖金星标 + 纯白下载箭头，支持 Android 13+ 单色主题）；修复 `Ui.Icon` 内边距裁剪问题，统一锐利描边；清理 869 KB 冗余 PNG，重构 `768×768` 高清三态小星 WebP。
- **R8 代码与资源极限压缩**：安装包从 `4.45 MB` 缩小至 **`0.80 MB`（`837,117` 字节）**，同时在 App 内更新弹窗内置 Markdown 净化排版器，再无杂乱原始符号。

### 1. 针对 [Issue #1](https://github.com/wohuishuo/xingluo/issues/1) 社区反馈的逐项修复
- **输入框有内容也能顺手粘贴**：新增输入栏右侧一键清空 `✕` 与 **「粘贴新链接」** 覆盖粘贴，并在「小小偏好」支持回到首页自动探测剪贴板新链接。
- **收藏袋支持单条删除与搜索**：每张任务卡片新增独立删除按钮，可选 **「仅移除记录」** 或 **「连同本地文件一起删除」**，并支持关键词搜索与状态筛选（全部 / 下载中 / 已收藏 / 图集 / 失败）。
- **卡片直观显示大小与真实分辨率**：每条收藏展示精准文件体积与 `ffprobe` 级真实像素分辨率（如 `5.7 MB · 实际 852×480`、`3.9 MB · 实际 720×1280`）。
- **抖音图文（Photo Album）正式支持**：完整解析 `aweme_type=68` / `images[]` 图文作品并按原图序集保存。
- **快手 / 小红书 / 常见 AI 视频页**：新增快手无水印解析、小红书无水印视频与无损图集，以及 Civitai / Runway / Luma / 即梦 / 可灵 / 海螺 等公开分享页媒体提取。
- **可调节并发队列与多线程提速**：支持同时运行 **1–5 个下载任务**，单任务支持 **1–8 线程 HTTP Range 分段并发**与 `.part` 断点续传，拒绝大文件/弱网下“龟速”与整包重下。
- **下载失败解释与网络/VPN 诊断**：遇到海外节点或 PeerTube/YouTube/Pixiv 超时或 403，卡片直接提供 **「诊断原因」**，2–4 秒并行测试国内与海外连通性，明确提示是否需要开启 VPN、更新 Cookie 或重试分段。

### 2. 高阶平台、Pixiv 画师批抓与极客工具箱
- **Pixiv 专精模式**：不仅支持单作品多 P 原图（自动带 `Referer: https://www.pixiv.net/`），更支持 **`/users/<uid>` 画师主页批量抓取**，按 `Pixiv/<作者名>_<UID>/` 自动建目录，文件名携带 Tag 标签；内置 `ImageFilter` 自动过滤头像、背景横幅、小图标及可开关的 AI 生成标记作品。
- **HLS / 直播流录制与 MP4 无损封装**：支持 `m3u8` 分片、AES-128 解密、纯 Java `TsToMp4Muxer`（基于 Android 原生 `MediaMuxer` 合成标准 MP4）与 HTTP-FLV 直播录制，随时点 **「停止并保存」** 将已录部分完整导出至相册。
- **纯 Java BitTorrent / `.torrent` / Magnet（含 BEP-0019 WebSeed）**：无需额外 C/C++ SO 库，原生解析 Bencode、Torrent 元数据、Peer wire 协议与 HTTPS WebSeed 混下。
- **网盘加速解析**：支持夸克网盘、百度网盘（含分享页提取码自动识别）、蓝奏云多线程加速与断点续传。
- **手机浏览器插件联动**：仓库随附 [browser-extension](browser-extension/)（Firefox / Kiwi Android MV3 扩展）与通用油猴脚本 `xingluo-bridge.user.js`（适配 Via / X浏览器 / Lemur / Tampermonkey），浏览任意网页点选小星悬浮球或选中文本即可通过 `xingluo://download?url=...` 唤起下载。
- **加速检查 GitHub 更新**：支持 GitHub Official API + Latest 跳转 + 多加速通道竞速检测，不再因为直连超时卡死。

### 3. 细节交互与「活体小星」陪伴系统
- **会眨眼、会看输入框的小星**：桌面端大看板的小星会自然眨眼、浮动呼吸；粘贴或输入链接时会自动偏头看向输入框并给出对应平台气泡提示。
- **摸摸头 & 好感度 & 三连击彩蛋**：长按小星触发摸摸头爱心特效并累积好感度；轻点弹出随机治愈语录；快速三连击弹出 **「小星与星落收藏者档案」**。
- **Anki / GitHub 风格 16 周热力图 & 趣味画像**：每天收藏多少一目了然，展开画像即可查看 **24 小时活跃柱状图、常逛平台分布、最常收藏的 UP 主 / 画师** 以及专属称号（如 `日落补档员`、`深夜猎星师`）。

---

## 📊 诚实对比与实测边界（与主流开源下载器对照）

我们坚持**不夸大未实测项**，以下基于真实架构与代码实测整理（竞品定位各自优秀，按需求搭配使用体验最佳）：

| 维度 | 星落 Xingluo v2.0.0 | Seal / YTDLnis | NewPipe | Cobalt | gallery-dl (Termux) | 1DM / ADM |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **APK 体积 / 架构** | **~4.45 MB（纯 Java + OkHttp）** | ~50–90 MB（内嵌 Python/yt-dlp/FFmpeg） | ~10 MB | 服务端 Web/API | CLI 命令行工具 | 闭源多广告（免费版） |
| **最低系统要求** | **Android 9.0+ (API 28)** | Android 7.0+ | Android 5.0+ | 浏览器即可 | Android Termux | Android 5.0+ |
| **国内平台 + Pixiv 批抓 + 图集** | **原生内置**（B站/抖音图文/小红书/快手/Pixiv 画师） | 依赖 yt-dlp 插件（短视频图文弱） | 仅 YouTube/PeerTube 等 | 不含国内与网盘生态 | Pixiv/图片强，无移动 UI | 通用嗅探，无语义去水印 |
| **直播录制 & 断点停止保存** | **支持 HLS/FLV 录播 & MediaMuxer 封包** | 依赖 ffmpeg 子进程 | 不针对通用直播归档 | 无 | 无 | 仅基础 M3U8 |
| **网络/VPN 智能自检** | **内置国内外并发探测医生** | 仅原始 CLI 报错日志 | 简单错误提示 | 服务端网络决定 | CLI 报错 | 无 |
| **高难度加密长视频（DRM / 重混流）** | 轻量原生解析为主 | **最强**（依托桌面级 `yt-dlp`+`ffmpeg`） | 强（YouTube Dash 专精） | 高稳定性（依赖服务端） | N/A | N/A |

### 当前版本真实验证清单（Transparency Report）
- **真机 / Android 16 模拟器 (`emulator-5560`) 实测通过**：
  - `v2.0.0` -> `R8 v2.1.0` 同签名覆盖安装与权限状态升级。
  - `SmokeInstrumentation` 16 项 UI 与服务冒烟测试全部通过 (`OK (16 checks)`)。
  - **R8 正式包交互实测**：左滑打开工具箱抽屉正常；`xingluo://download?url=...` 准确弹出 `QualityPickerSheet` 全清晰度列表（不会未确认就自动下载），点选确认后直接由 `DownloadService` 完整保存 `5,930,435` 字节 MP4。
  - **抖音真机实下**：公开视频下载保存 `4,076,253` 字节，`h264 720×1280` + `aac`（19.74s），`ffmpeg` 全帧解码零错误；v2.1.0 已在解析与单测层修复登录后桌面 1080p+ 多码率流识别。
  - **网络/VPN 诊断实测**：Wi-Fi 环境下国内 3/3 节点连通（`2045–2865 ms`），海外精准识别 GitHub/PeerTube 可达与 YouTube/Pixiv 超时阻断。
- **86 项 JUnit 单元测试 + 本地 `MiniHttpServer` 全通**：
  - 覆盖 `SegmentedDownloader`、`HlsDownloader` (AES-128)、`TsToMp4Muxer`、`LiveRecorder`、`Bencode`/`TorrentMeta`/`TorrentDownloader`（BT + WebSeed），以及 B站/抖音多清晰度/快手/小红书/Pixiv/Global/AI/网盘/诊断/更新 Markdown 净化/统计全解析逻辑。

---

## 🏗 系统架构概览

```mermaid
flowchart LR
    A[分享口令 / 剪贴板 / 浏览器插件 xingluo://] --> B[LinkInput & Resolver]
    B --> C{平台与协议路由}
    C -->|国内视频/图文| D[B站 / 抖音 / 快手 / 小红书]
    C -->|画师与全球站点| E[Pixiv 批抓+滤图 / YouTube / X / PeerTube / AI]
    C -->|网盘与种子| F[夸克 / 百度 / 蓝奏 / BitTorrent + WebSeed]
    D & E & F --> G[AccountManager 本地隔离 Cookie]
    D & E & F --> H[下载引擎: 1-8线程 Range · HLS AES-128 · MediaMuxer · LiveRecorder]
    H --> I[MediaFiles 系统相册 Movies/星落 & Pictures/星落]
    H -.->|失败时| J[NetworkDoctor 2-4秒国内外探测]
    I --> K[ActivityStats 16周热力图 & 趣味画像]
```

---

## 📱 安装与国产手机（鸿蒙 / 小米 / OPPO / vivo）防拦截指南

1. 前往 [**GitHub Releases**](https://github.com/wohuishuo/xingluo/releases/latest) 下载 `Xingluo-2.1.0.apk`（仅 `0.80 MB / 837 KB`，文件列表同时提供 `Xingluo-2.1.0-SHA256SUMS.txt`）。
2. 如手机上已有旧版星落 v1.x 或 v2.0.0，**直接安装即可无缝保留数据覆盖升级**（v2.1.0 使用同一签名证书，SHA-256 指纹为 `a1c38981a0945d9e0904b37d314797750d6237c450a19087ed4587bdf6c64d67`）。
3. 遇到国产系统“未知来源 / 纯净模式”提示时，可在 App 内 **「小小偏好 → 国产手机安装指南」** 或按以下方式放行：
   - **华为 HarmonyOS**：设置 → 系统和更新 → 纯净模式 → 如仍弹出风险提示，点击「了解风险」后「仍要安装」。
   - **小米 HyperOS / MIUI**：安装弹窗顶部点击「继续安装」或于手机管家中点击「单次授权安装」。
   - **OPPO ColorOS / vivo OriginOS**：通过系统文件管理器打开 APK，验证锁屏密码并「允许本次安装」（星落完全开源且零广告 SDK）。

---

## 🌐 手机浏览器插件联动

不想反复复制粘贴？前往 Releases 下载 `Xingluo-2.1.0-browser-extension.zip` 或查看 [browser-extension/README.md](browser-extension/README.md)：
- **Firefox Android / Kiwi Browser / Yandex**：加载临时/打包 MV3 扩展，网页右上角及弹出面板一键把当前页面或媒体链接送进星落下载。
- **Via / X浏览器 / Lemur + 油猴**：安装 [browser-extension/xingluo-bridge.user.js](browser-extension/xingluo-bridge.user.js)，在任何视频页或画师页点击左下角紫色 **「★ 星落」** 悬浮球，或选中一段包含口令的文字直接发送到 App。

---

## 🛠️ 本地构建与开发

环境要求：**JDK 17+**、**Android SDK (`compileSdk 37`, `targetSdk 35`, `minSdk 28`)**（无需安装 Python/NDK）。

```bash
# 运行全部 86 项单元测试（本地 MiniHttpServer 无外网依赖）
./gradlew :app:testDebugUnitTest

# 执行 Lint 检查与调试构建
./gradlew :app:lintDebug :app:assembleDebug
```

Release 签名请在本地根目录下创建 `release-signing.properties`（已被 `.gitignore` 忽略，请勿提交密钥库）：
```properties
storeFile=../keystore/xingluo-release.jks
storePassword=YOUR_PASSWORD
keyAlias=xingluo
keyPassword=YOUR_PASSWORD
```
更多开放参考与洁净室致谢请见 [docs/OPEN_SOURCE_REFERENCES.md](docs/OPEN_SOURCE_REFERENCES.md)，版本详细变更见 [docs/release-2.1.0.md](docs/release-2.1.0.md)。

---

## ❓ 常见问题 (FAQ)

- **Q1：为什么不登录后 B站有时只能下到 480p？**
  B站对 1080p 及高码率（如 1080p 60帧 / 4K）强制校验账号 Cookie (`SESSDATA`)；未登录时星落会自动开启 `try_look=1` 争取最高公开试看画质（视风控而定为 480p 或 720p）。在抽屉打开 **「账号通行证中心」** 登录一次即可自动持久化本地 Cookie。
- **Q2：账号密码安全吗？会上传到外部服务器吗？**
  **绝对不会。** 星落没有任何自有后端服务器。所有登录都在本地系统 `WebView` 中直接完成并保存在本机沙盒 `CookieManager`，所有请求从你的手机直接发往对应平台。
- **Q3：国外网站一直失败怎么排查？**
  点击首页右上角 **「诊断」** 或失败卡片上的 **「诊断原因」**。星落会并行检测国内 3 个参考节点与海外 4 个参考节点，一眼区分是 **“本机断网”、“需要开启/切换 VPN 节点”**，还是 **“目标站需要登录态/限流”**。

---

<div align="center">
  <sub>如果小星帮到了你，欢迎给仓库点一颗免费的 ⭐ <b>Star</b> 鼓励开源维护！</sub><br/>
  <sub>Licensed under the <a href="LICENSE">MIT License</a> · Made with 💜 for open-source Android</sub>
</div>
