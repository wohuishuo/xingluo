package app.xingluo.video.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import app.xingluo.video.*;
import app.xingluo.video.auth.AccountManager;
import app.xingluo.video.model.MediaBundle;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import static app.xingluo.video.ui.StarTheme.*;

/**
 * Interactive resolution & format picker bottom sheet shown before downloading.
 * Resolves all available streams/variants, displays sizes/codecs/dims, and lets
 * the user pick a resolution before enqueueing DownloadService.
 */
public final class QualityPickerSheet {
    public interface Callbacks {
        void onConfirmDownload(String rawInput, MediaBundle bundle);
        void onOpenAccountLogin();
        void onDismissed();
    }

    private QualityPickerSheet() {}

    public static void show(Context context, String rawInput, Callbacks callbacks) {
        Handler main = new Handler(Looper.getMainLooper());
        AtomicBoolean cancelled = new AtomicBoolean(false);
        Preferences prefs = new Preferences(context);
        String submitInput;
        String cleanUrl;
        try {
            cleanUrl = LinkInput.extract(rawInput);
            submitInput = (rawInput.contains("提取码") || rawInput.contains("pwd")) ? rawInput : cleanUrl;
        } catch (Exception e) {
            Toast.makeText(context, e.getMessage() == null ? "无法识别这个链接" : e.getMessage(), Toast.LENGTH_SHORT).show();
            return;
        }

        StarSheet sheet = StarSheet.show(
                context,
                "解析清晰度与格式",
                LinkInput.platformName(cleanUrl) + " · 选好再下载，拒绝盲下低清",
                true,
                b -> {
                    LinearLayout body = b.body();
                    LinearLayout loading = column(context);
                    loading.setBackground(rounded(LILAC_SOFT, R_CARD, context));
                    pad(loading, 16, 18, 16, 18);
                    loading.setGravity(Gravity.CENTER);
                    StarProgressBar bar = new StarProgressBar(context);
                    bar.setProgressValue(-1);
                    loading.addView(bar, new LinearLayout.LayoutParams(-1, dp(context, 6)));
                    gap(loading, 12);
                    loading.addView(text(context, "小星正在为你抓取所有可选分辨率…", 12, PURPLE_DARK, true));
                    gap(loading, 10);
                    TextView cancelBtn = secondaryButton(context, "取消解析", () -> {
                        cancelled.set(true);
                        b.dismiss();
                    });
                    loading.addView(cancelBtn, new LinearLayout.LayoutParams(-2, -2));
                    body.addView(loading);

                    Executors.newSingleThreadExecutor().execute(() -> {
                        try {
                            MediaBundle resolved = Resolver.resolveBundle(submitInput, prefs, cancelled::get);
                            main.post(() -> {
                                if (cancelled.get()) return;
                                body.removeAllViews();
                                renderResolved(context, body, b, submitInput, cleanUrl, resolved, prefs, callbacks);
                                StarMotion.cascadeEnter(body, 0);
                            });
                        } catch (Exception ex) {
                            main.post(() -> {
                                if (cancelled.get()) return;
                                body.removeAllViews();
                                renderError(context, body, b, cleanUrl, ex);
                            });
                        }
                    });
                }
        );
        sheet.setOnDismissListener(() -> {
            cancelled.set(true);
            if (callbacks != null) callbacks.onDismissed();
        });
    }

    private static void renderResolved(
            Context c, LinearLayout body, StarSheet.Builder b,
            String submitInput, String cleanUrl, MediaBundle bundle,
            Preferences prefs, Callbacks callbacks) {
        // Header Card
        LinearLayout headerCard = column(c);
        headerCard.setBackground(border(SURFACE, LINE, R_CARD, c));
        pad(headerCard, 14, 12, 14, 12);
        LinearLayout topRow = row(c);
        topRow.addView(pillBadge(c, bundle.platform, LILAC_SOFT, PURPLE_DARK));
        if (bundle.watermarkFree) {
            hGap(topRow, 6);
            topRow.addView(pillBadge(c, "无水印", MINT_BG, MINT_INK));
        }
        if (bundle.type == MediaBundle.Type.GALLERY) {
            hGap(topRow, 6);
            topRow.addView(pillBadge(c, "图集 " + bundle.images.size() + "P", SKY_BG, SKY_INK));
        } else if (bundle.type == MediaBundle.Type.LIVE) {
            hGap(topRow, 6);
            topRow.addView(pillBadge(c, "直播流", GOLD_BG, 0xFF8C5D18));
        } else if (bundle.type == MediaBundle.Type.CLOUD_FILE) {
            hGap(topRow, 6);
            topRow.addView(pillBadge(c, "网盘 " + bundle.cloudFiles.size() + " 项", LILAC_SOFT, PURPLE_DARK));
        }
        headerCard.addView(topRow);
        gap(headerCard, 8);
        TextView titleTv = text(c, bundle.title, 14, INK, true);
        titleTv.setMaxLines(2);
        titleTv.setEllipsize(android.text.TextUtils.TruncateAt.END);
        headerCard.addView(titleTv);
        if (!bundle.author.isEmpty()) {
            gap(headerCard, 4);
            headerCard.addView(text(c, "作者 / UP：" + bundle.author, 11, MUTED, false));
        }
        body.addView(headerCard);
        gap(body, 12);

        if (bundle.type == MediaBundle.Type.VIDEO || bundle.type == MediaBundle.Type.AUDIO) {
            List<MediaBundle.MediaVariant> variants = buildDisplayVariants(bundle);
            int maxVerified = 0;
            for (MediaBundle.MediaVariant v : variants) {
                if (!v.audioOnly && !"try_1080".equals(v.id)) maxVerified = Math.max(maxVerified, v.quality);
            }
            if ("抖音".equals(bundle.platform) && maxVerified <= 720
                    && !AccountManager.status(AccountManager.Platform.DOUYIN).loggedIn()) {
                LinearLayout loginTip = row(c);
                loginTip.setBackground(border(GOLD_BG, GOLD, R_CARD, c));
                pad(loginTip, 12, 10, 10, 10);
                loginTip.addView(text(c, "当前仅解析到 ≤720p，登录抖音账号可解锁更多 1080p 原画流", 11, 0xFF8C5D18, false),
                        new LinearLayout.LayoutParams(0, -2, 1));
                hGap(loginTip, 8);
                TextView goLogin = pillBadge(c, "去登录", LILAC, PURPLE_DARK);
                StarMotion.attachSpringPress(goLogin, () -> {
                    b.dismiss();
                    if (callbacks != null) callbacks.onOpenAccountLogin();
                });
                loginTip.addView(goLogin);
                body.addView(loginTip);
                gap(body, 10);
            }

            final int defaultIdx = findRecommendedIndex(variants, prefs);
            final int[] selectedIdx = {defaultIdx};
            final List<LinearLayout> rowViews = new ArrayList<>();
            final List<TextView> checkBadges = new ArrayList<>();
            final TextView[] confirmBtnRef = new TextView[1];

            body.addView(text(c, "选择清晰度或格式（共 " + variants.size() + " 项）", 12, MUTED, true));
            gap(body, 8);

            for (int i = 0; i < variants.size(); i++) {
                final int idx = i;
                MediaBundle.MediaVariant v = variants.get(i);
                boolean isRec = i == defaultIdx;

                LinearLayout item = row(c);
                pad(item, 13, 11, 11, 11);
                item.setBackground(ripple(border(idx == selectedIdx[0] ? LILAC_SOFT : SURFACE,
                        idx == selectedIdx[0] ? PURPLE : LINE, R_CARD, c), c));

                LinearLayout info = column(c);
                LinearLayout head = row(c);
                head.addView(text(c, primaryVariantLabel(v), 14, INK, true));
                if (isRec) {
                    hGap(head, 6);
                    head.addView(pillBadge(c, "推荐", LILAC, PURPLE_DARK));
                }
                if ("try_1080".equals(v.id)) {
                    hGap(head, 6);
                    head.addView(pillBadge(c, "尝试原画", GOLD_BG, 0xFF8C5D18));
                }
                info.addView(head);
                String meta = variantMetaLine(v);
                if (!meta.isEmpty()) {
                    gap(info, 3);
                    info.addView(text(c, meta, 11, MUTED, false));
                }
                item.addView(info, new LinearLayout.LayoutParams(0, -2, 1));

                TextView pickMark = pillBadge(c, idx == selectedIdx[0] ? "已选" : "直接下",
                        idx == selectedIdx[0] ? PURPLE : LILAC_SOFT,
                        idx == selectedIdx[0] ? Color.WHITE : PURPLE_DARK);
                StarMotion.attachSpringPress(pickMark, () -> {
                    b.dismiss();
                    if (callbacks != null) callbacks.onConfirmDownload(submitInput, bundle.withSelectedVariant(v));
                });
                item.addView(pickMark);

                StarMotion.attachSpringPress(item, () -> {
                    selectedIdx[0] = idx;
                    for (int k = 0; k < rowViews.size(); k++) {
                        boolean sel = k == idx;
                        rowViews.get(k).setBackground(ripple(border(sel ? LILAC_SOFT : SURFACE,
                                sel ? PURPLE : LINE, R_CARD, c), c));
                        TextView badge = checkBadges.get(k);
                        badge.setText(sel ? "已选" : "直接下");
                        badge.setTextColor(sel ? Color.WHITE : PURPLE_DARK);
                        badge.setBackground(rounded(sel ? PURPLE : LILAC_SOFT, R_PILL, c));
                    }
                    if (confirmBtnRef[0] != null) {
                        confirmBtnRef[0].setText("下载 · " + primaryVariantLabel(v));
                    }
                });

                rowViews.add(item);
                checkBadges.add(pickMark);
                body.addView(item);
                gap(body, 7);
            }

            gap(body, 6);
            MediaBundle.MediaVariant initial = variants.get(selectedIdx[0]);
            TextView confirmBtn = primaryButton(c, "下载 · " + primaryVariantLabel(initial), () -> {
                MediaBundle.MediaVariant chosen = variants.get(selectedIdx[0]);
                b.dismiss();
                if (callbacks != null) callbacks.onConfirmDownload(submitInput, bundle.withSelectedVariant(chosen));
            });
            confirmBtnRef[0] = confirmBtn;
            body.addView(confirmBtn, new LinearLayout.LayoutParams(-1, -2));
            return;
        }

        if (bundle.type == MediaBundle.Type.GALLERY) {
            LinearLayout card = column(c);
            card.setBackground(rounded(LILAC_SOFT, R_CARD, c));
            pad(card, 14, 12, 14, 12);
            card.addView(text(c, "已提取 " + bundle.images.size() + " 张无水印原图"
                    + (bundle.subfolder.isEmpty() ? "" : " · 自动归档至 Pictures/星落/" + bundle.subfolder), 12, PURPLE_DARK, true));
            body.addView(card);
            gap(body, 12);
            body.addView(primaryButton(c, "保存全部 " + bundle.images.size() + " 张图片", () -> {
                b.dismiss();
                if (callbacks != null) callbacks.onConfirmDownload(submitInput, bundle);
            }), new LinearLayout.LayoutParams(-1, -2));
            return;
        }

        if (bundle.type == MediaBundle.Type.CLOUD_FILE) {
            for (MediaBundle.CloudFileItem cf : bundle.cloudFiles) {
                LinearLayout row = row(c);
                row.setBackground(border(SURFACE, LINE, R_CARD, c));
                pad(row, 13, 10, 13, 10);
                row.addView(text(c, cf.name, 13, INK, true), new LinearLayout.LayoutParams(0, -2, 1));
                if (cf.size > 0) row.addView(text(c, DownloadService.bytes(cf.size), 11, MUTED, false));
                body.addView(row);
                gap(body, 6);
            }
            gap(body, 6);
            body.addView(primaryButton(c, "下载网盘文件（" + bundle.cloudFiles.size() + " 项）", () -> {
                b.dismiss();
                if (callbacks != null) callbacks.onConfirmDownload(submitInput, bundle);
            }), new LinearLayout.LayoutParams(-1, -2));
            return;
        }

        // LIVE or fallback
        String cta = bundle.type == MediaBundle.Type.LIVE ? "开始录制直播流" : "开始下载";
        body.addView(primaryButton(c, cta, () -> {
            b.dismiss();
            if (callbacks != null) callbacks.onConfirmDownload(submitInput, bundle);
        }), new LinearLayout.LayoutParams(-1, -2));
    }

    private static List<MediaBundle.MediaVariant> buildDisplayVariants(MediaBundle bundle) {
        if (!bundle.variants.isEmpty()) return bundle.variants;
        List<MediaBundle.MediaVariant> list = new ArrayList<>();
        if (bundle.type == MediaBundle.Type.AUDIO) {
            list.add(new MediaBundle.MediaVariant(
                    "default_audio", "纯音频 · AAC/M4A", 0, 0, 0, "AAC", 0, 0L, bundle.estimatedBytes,
                    true, bundle.watermarkFree, List.of(), bundle.audioUrls, ""
            ));
        } else {
            int maxQ = bundle.qualityOptions.isEmpty() ? 0 : Collections.max(bundle.qualityOptions);
            String label = maxQ > 0 ? MediaBundle.formatQualityLabel(maxQ, 0) : "默认最佳画质";
            list.add(new MediaBundle.MediaVariant(
                    "default_video", label, 0, maxQ, maxQ, "", 0, 0L, bundle.estimatedBytes,
                    false, bundle.watermarkFree, bundle.videoUrls, bundle.audioUrls, bundle.hlsUrl
            ));
            if (!bundle.audioUrls.isEmpty()) {
                list.add(new MediaBundle.MediaVariant(
                        "default_audio", "纯音频", 0, 0, 0, "AAC", 0, 0L, -1L,
                        true, bundle.watermarkFree, List.of(), bundle.audioUrls, ""
                ));
            }
        }
        return list;
    }

    private static int findRecommendedIndex(List<MediaBundle.MediaVariant> variants, Preferences prefs) {
        boolean audioOnly = prefs.audioOnly();
        int preferred = prefs.quality();
        boolean preferHevc = prefs.preferHevc();
        int bestIdx = 0;
        int bestScore = Integer.MIN_VALUE;
        for (int i = 0; i < variants.size(); i++) {
            MediaBundle.MediaVariant v = variants.get(i);
            if ("try_1080".equals(v.id)) continue;
            if (audioOnly) {
                if (v.audioOnly) return i;
                continue;
            }
            if (v.audioOnly) continue;
            int score;
            if (v.quality <= 0) {
                score = 100;
            } else if (v.quality <= preferred) {
                score = 10000 + v.quality * 4;
            } else {
                score = 5000 - (v.quality - preferred);
            }
            if (preferHevc && "HEVC".equals(v.codec)) score += 3;
            else if (!preferHevc && "H.264".equals(v.codec)) score += 3;
            if (v.fps >= 50) score += 2;
            if (score > bestScore) {
                bestScore = score;
                bestIdx = i;
            }
        }
        return bestIdx;
    }

    private static String primaryVariantLabel(MediaBundle.MediaVariant v) {
        if (v.label != null && !v.label.isEmpty()) return v.label;
        if (v.audioOnly) return "纯音频";
        return MediaBundle.formatQualityLabel(v.quality, v.fps);
    }

    private static String variantMetaLine(MediaBundle.MediaVariant v) {
        List<String> parts = new ArrayList<>();
        if (v.width > 0 && v.height > 0) parts.add(v.width + "×" + v.height);
        if (!v.codec.isEmpty() && !v.label.contains(v.codec)) parts.add(v.codec);
        if (v.fps >= 50 && !v.label.contains(String.valueOf(v.fps))) parts.add(v.fps + "fps");
        if (v.sizeBytes > 0) parts.add("约 " + DownloadService.bytes(v.sizeBytes));
        else if (v.bitrate > 0) parts.add((v.bitrate / 1000) + " kbps");
        return String.join(" · ", parts);
    }

    private static void renderError(Context c, LinearLayout body, StarSheet.Builder b, String url, Exception ex) {
        LinearLayout err = column(c);
        err.setBackground(rounded(ROSE_BG, R_CARD, c));
        pad(err, 15, 14, 15, 14);
        String msg = ex.getMessage() != null && !ex.getMessage().isBlank() ? ex.getMessage() : "暂时没解析出媒体地址";
        err.addView(text(c, "解析未成功", 14, ROSE_INK, true));
        gap(err, 6);
        err.addView(text(c, msg, 12, INK, false));
        body.addView(err);
        gap(body, 12);
        LinearLayout row = row(c);
        row.addView(secondaryButton(c, "网络/VPN 诊断", () -> {
            b.dismiss();
            NetworkDoctorSheet.show(c, msg, "", url);
        }), new LinearLayout.LayoutParams(0, -2, 1));
        hGap(row, 8);
        row.addView(primaryButton(c, "内置网页识别", () -> {
            b.dismiss();
            c.startActivity(new Intent(c, BrowserActivity.class).putExtra("url", url));
        }), new LinearLayout.LayoutParams(0, -2, 1));
        body.addView(row);
    }
}
