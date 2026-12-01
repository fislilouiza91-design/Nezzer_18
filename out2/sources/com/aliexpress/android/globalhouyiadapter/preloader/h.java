package com.aliexpress.android.globalhouyiadapter.preloader;

import aj1.j;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.k;
import c40.l;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.windvane.plugin.WVUserTrack;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final HashMap<String, HouyiPopFileInfo> b = new HashMap<>();
    public static boolean c = true;
    public static long d = 5000;

    @NotNull
    public static final String e = "[{\"url\":\"https://assets.aliexpress-media.com/g/ae-dida/poplayer-app-upr/0.0.19/index.css\",\"fileName\":\"poplayer-app-upr0019.css\",\"expectedMd5\":\"7af198db5fbbfcd6db2ec44b19fdb2ad\"},{\"url\":\"https://assets.aliexpress-media.com/g/ae-fe/ug-global/1.0.0/index.js\",\"fileName\":\"ug-global100.js\",\"expectedMd5\":\"4319a51e9a903fa58d2662bec30990c6\"},{\"url\":\"https://assets.aliexpress-media.com/g/code/npm/@alife/zoro-gep-sdk/2.3.1/gep-sdk.js\",\"fileName\":\"zoro-gep-sdk231.js\",\"expectedMd5\":\"0a6a45a18d242ca57a91d0760f61d38a\"},{\"url\":\"https://assets.aliexpress-media.com/g/ae-dida/poplayer-app-upr/0.0.19/index.js\",\"fileName\":\"poplayer-app-upr0019.js\",\"expectedMd5\":\"00c24455dded40ccdafc546a0fdc84b7\"},{\"url\":\"https://assets.aliexpress-media.com/g/alilog/mlog/aplus_int.js\",\"fileName\":\"aplus_int.js\",\"expectedMd5\":\"52f694bc0c708091328bd1aea36737ba\"},{\"url\":\"https://assets.aliexpress-media.com/g/alilog/??aplus_plugin_aefront/index.js\",\"fileName\":\"aplus_plugin_aefront.js\",\"expectedMd5\":\"83280144dd8ce0c955441afbac5ffebc\"},{\"url\":\"https://assets.aliexpress-media.com/g/code/npm/@ali/gmod-poplayer-app-nn-dynamic/0.19.0/index-app.umd.css\",\"fileName\":\"gmod-poplayer-app-nn-dynamic0190index-app-umd.css\",\"expectedMd5\":\"105b9e78158b2432cc1a0e0565a4ad9d\"},{\"url\":\"https://assets.aliexpress-media.com/g/code/npm/@ali/gmod-poplayer-app-nn-dynamic/0.19.0/index-app.umd.js\",\"fileName\":\"mod-poplayer-app-nn-dynamic0190index-app-umd.js\",\"expectedMd5\":\"084f7dd6dec9614557fd733316fcdd91\"},{\"url\":\"https://assets.aliexpress-media.com/g/code/npm/@ali/gmod-poplayer-app-wg-pop/0.8.0/index-app.umd.css\",\"fileName\":\"gmod-poplayer-app-wg-pop080index-app-umd.css\",\"expectedMd5\":\"96a1a129fcee0c248734ef36576f9d8b\"},{\"url\":\"https://assets.aliexpress-media.com/g/code/npm/@ali/gmod-poplayer-app-wg-pop/0.8.0/index-app.umd.js\",\"fileName\":\"gmod-poplayer-app-wg-pop080index-app-umd.js\",\"expectedMd5\":\"a00b569fdec4c615bc2a3c343a139e47\"},{\"url\":\"https://assets.aliexpress-media.com/g/sd/baxia-entry/index.js\",\"fileName\":\"baxia-entry.js\",\"expectedMd5\":\"fab2136c68f3131b3f478a8614ae84d5\"},{\"url\":\"https://assets.aliexpress-media.com/g/secdev/sufei_data/3.9.14/index.js\",\"fileName\":\"sufei-data-3914.js\",\"expectedMd5\":\"b9a5a9592db7e29feb4cc5e8814dea21\"},{\"url\":\"https://assets.aliexpress-media.com/g/AWSC/AWSC/awsc.js\",\"fileName\":\"awsc.js\",\"expectedMd5\":\"1b36eab8875396c5fcd07c42a93ce870\"},{\"url\":\"https://assets.aliexpress-media.com/g/sd/baxia/2.5.28/baxiaCommon.js\",\"fileName\":\"baxia-common-2528.js\",\"expectedMd5\":\"4940fc2b7b1c643972034ad434248033\"},{\"url\":\"https://aeis.alicdn.com/AWSC/et/1.82.2/et_f.js\",\"fileName\":\"awsc-et-f-1822.js\",\"expectedMd5\":\"e95fe60319173d75781fd6e5b98ff978\"}]";

    /* JADX WARN: Type inference failed for: r7v4, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static void a(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "876047039")) {
            iSurgeon.surgeon$dispatch("876047039", new Object[]{str, map});
            return;
        }
        if ("ae_android_pop_orange_config".equals(str)) {
            String config = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "popxDownloadFileInfo", e);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "605947539")) {
                iSurgeon2.surgeon$dispatch("605947539", new Object[]{a, config});
            } else {
                if (x.c(config)) {
                    return;
                }
                ?? r7 = com.aidc.immortal.a.a;
                r7.getSharedPreferences(r7.getPackageName(), 0).edit().putString("popxDownloadFileInfo", config).apply();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static void b(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216515517")) {
            iSurgeon.surgeon$dispatch("216515517", new Object[]{str, map});
            return;
        }
        if ("ae_android_pop_orange_config".equals(str)) {
            String strA = androidx.recyclerview.widget.b.a("ae_android_pop_orange_config", "isPreloadTriggerOpened", "true", "getInstance()\n                                .getConfig(\"ae_android_pop_orange_config\", \"isPreloadTriggerOpened\", \"true\")");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2113516005")) {
                iSurgeon2.surgeon$dispatch("-2113516005", new Object[]{a, strA});
            } else {
                ?? r7 = com.aidc.immortal.a.a;
                r7.getSharedPreferences(r7.getPackageName(), 0).edit().putString("isPreloadTriggerOpened", strA).apply();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static void c() {
        String str;
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610755028")) {
            iSurgeon.surgeon$dispatch("610755028", new Object[0]);
            return;
        }
        if (c) {
            h hVar = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1859804080")) {
                iSurgeon2.surgeon$dispatch("-1859804080", new Object[]{hVar});
            } else {
                synchronized (hVar) {
                    ?? r2 = com.aidc.immortal.a.a;
                    try {
                        List<HouyiPopFileInfo> array = JSON.parseArray(r2.getSharedPreferences(r2.getPackageName(), 0).getString("popxDownloadFileInfo", e), HouyiPopFileInfo.class);
                        if (array != null) {
                            b.clear();
                            for (HouyiPopFileInfo houyiPopFileInfo : array) {
                                if (houyiPopFileInfo != null && (str = houyiPopFileInfo.url) != null && !w.E(str) && (str2 = houyiPopFileInfo.fileName) != null && !w.E(str2) && (str3 = houyiPopFileInfo.expectedMd5) != null && !w.E(str3)) {
                                    HashMap<String, HouyiPopFileInfo> map = b;
                                    String str4 = houyiPopFileInfo.url;
                                    i.e(str4, "preloadFileInfo.url");
                                    map.put(str4, houyiPopFileInfo);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        b.clear();
                        l.a("getResourceMap", e2);
                    }
                    kotlin.l lVar = kotlin.l.a;
                }
            }
            HashMap<String, HouyiPopFileInfo> map2 = b;
            if (map2.isEmpty()) {
                return;
            }
            Iterator<String> it = map2.keySet().iterator();
            while (it.hasNext()) {
                HouyiPopFileInfo houyiPopFileInfo2 = b.get(it.next());
                if (!x.c(houyiPopFileInfo2 == null ? null : houyiPopFileInfo2.url)) {
                    if (!x.c(houyiPopFileInfo2 == null ? null : houyiPopFileInfo2.fileName)) {
                        if (!x.c(houyiPopFileInfo2 == null ? null : houyiPopFileInfo2.expectedMd5)) {
                            b.e(com.aidc.immortal.a.a).c(houyiPopFileInfo2 == null ? null : houyiPopFileInfo2.url, houyiPopFileInfo2 == null ? null : houyiPopFileInfo2.fileName, houyiPopFileInfo2 != null ? houyiPopFileInfo2.expectedMd5 : null, new g());
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static void d(String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "546281278")) {
            iSurgeon.surgeon$dispatch("546281278", new Object[]{str, map});
            return;
        }
        if ("ae_android_pop_orange_config".equals(str)) {
            String strA = androidx.recyclerview.widget.b.a("ae_android_pop_orange_config", "isPreloadPageOpened", "true", "getInstance()\n                                .getConfig(\"ae_android_pop_orange_config\", \"isPreloadPageOpened\", \"true\")");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1637170356")) {
                iSurgeon2.surgeon$dispatch("-1637170356", new Object[]{a, strA});
            } else {
                ?? r7 = com.aidc.immortal.a.a;
                r7.getSharedPreferences(r7.getPackageName(), 0).edit().putString("isPreloadPageOpened", strA).apply();
            }
        }
    }

    @Nullable
    public final File e(@NotNull String str) {
        HouyiPopFileInfo houyiPopFileInfo;
        String str2;
        String str3;
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-545891711")) {
            return (File) iSurgeon.surgeon$dispatch("-545891711", new Object[]{this, str});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        HashMap<String, HouyiPopFileInfo> map = b;
        if (map.isEmpty() || (houyiPopFileInfo = map.get(str)) == null || (str2 = houyiPopFileInfo.url) == null || w.E(str2) || (str3 = houyiPopFileInfo.fileName) == null || w.E(str3) || (str4 = houyiPopFileInfo.expectedMd5) == null || w.E(str4)) {
            return null;
        }
        return b.e(com.aidc.immortal.a.a).d(houyiPopFileInfo.fileName, houyiPopFileInfo.expectedMd5);
    }

    @NotNull
    public final String f(@NotNull String str) {
        String str2;
        HouyiPopFileInfo houyiPopFileInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167492930")) {
            return (String) iSurgeon.surgeon$dispatch("167492930", new Object[]{this, str});
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-672580751")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-672580751", new Object[]{this, str});
        } else {
            HashMap<String, HouyiPopFileInfo> map = b;
            if (!map.containsKey(str) || (houyiPopFileInfo = map.get(str)) == null || (str2 = houyiPopFileInfo.fileName) == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
        }
        if (t.l(str2, ".js", false)) {
            return "application/javascript";
        }
        if (t.l(str2, ".css", false)) {
            return "text/css";
        }
        if (t.l(str2, ".html", false) || t.l(str2, ".htm", false)) {
            return "text/html";
        }
        if (t.l(str2, ".json", false)) {
            return "application/json";
        }
        if (t.l(str2, ".xml", false)) {
            return "application/xml";
        }
        if (t.l(str2, ".png", false)) {
            return "image/png";
        }
        if (t.l(str2, ".jpg", false) || t.l(str2, ".jpeg", false)) {
            return "image/jpeg";
        }
        if (t.l(str2, ".gif", false)) {
            return "image/gif";
        }
        if (t.l(str2, ".svg", false)) {
            return "image/svg+xml";
        }
        if (t.l(str2, ".pdf", false)) {
            return "application/pdf";
        }
        if (t.l(str2, ".txt", false)) {
            return "text/plain";
        }
        if (t.l(str2, ".mp4", false)) {
            return "video/mp4";
        }
        if (t.l(str2, ".webm", false)) {
            return "video/webm";
        }
        if (t.l(str2, ".ogg", false)) {
            return "video/ogg";
        }
        if (t.l(str2, ".wav", false)) {
            return "audio/wav";
        }
        return t.l(str2, ".mp3", false) ? "audio/mpeg" : "text/plain";
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2088359878")) {
            iSurgeon.surgeon$dispatch("-2088359878", new Object[]{this});
            return;
        }
        ?? r1 = com.aidc.immortal.a.a;
        SharedPreferences sharedPreferences = r1.getSharedPreferences(r1.getPackageName(), 0);
        c = "true".equals(sharedPreferences.getString("isPreloadTriggerOpened", "true"));
        "true".equals(sharedPreferences.getString("isPreloadPageOpened", "true"));
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-320369807") ? ((Boolean) iSurgeon.surgeon$dispatch("-320369807", new Object[]{this})).booleanValue() : c;
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478570587")) {
            iSurgeon.surgeon$dispatch("-1478570587", new Object[]{this});
            return;
        }
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new f(), d);
        } catch (Exception e2) {
            l.a("preloadResource", e2);
        }
    }

    public final void j() {
        long j;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715159554")) {
            iSurgeon.surgeon$dispatch("-1715159554", new Object[]{this});
            return;
        }
        try {
            g();
            OrangeConfig.getInstance().registerListener(new String[]{"ae_android_pop_orange_config", "isPreloadTriggerOpened"}, new OConfigListener() { // from class: com.aliexpress.android.globalhouyiadapter.preloader.c
                public final void onConfigUpdate(String str, Map map) {
                    switch (i) {
                        case 0:
                            h.b(str, map);
                            break;
                        default:
                            WVUserTrack.a(str, map);
                            break;
                    }
                }
            }, true);
            OrangeConfig.getInstance().registerListener(new String[]{"ae_android_pop_orange_config", "isPreloadPageOpened"}, new d(), true);
            OrangeConfig.getInstance().registerListener(new String[]{"ae_android_pop_orange_config", "popxDownloadFileInfo"}, new e(), true);
            int iA = c40.f.a.a();
            if (iA < 1) {
                String config = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "highLevelDeviceDelayPreloadTime", "200");
                i.e(config, "getInstance().getConfig(\"ae_android_pop_orange_config\",\n                    \"highLevelDeviceDelayPreloadTime\", HIGH_LEVEL_DEVICE_DELAY_TIME.toString())");
                j = Long.parseLong(config);
            } else if (iA < 2) {
                String config2 = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "middleLevelDeviceDelayPreloadTime", "700");
                i.e(config2, "getInstance().getConfig(\"ae_android_pop_orange_config\",\n                    \"middleLevelDeviceDelayPreloadTime\", MIDDLE_LEVEL_DEVICE_DELAY_TIME.toString())");
                j = Long.parseLong(config2);
            } else {
                String config3 = OrangeConfig.getInstance().getConfig("ae_android_pop_orange_config", "lowLevelDeviceDelayPreloadTime", "1400");
                i.e(config3, "getInstance().getConfig(\"ae_android_pop_orange_config\",\n                    \"lowLevelDeviceDelayPreloadTime\", LOW_LEVEL_DEVICE_DELAY_TIME.toString())");
                j = Long.parseLong(config3);
            }
            d = j;
            i.l(Long.valueOf(j), "preloadPopResources delayTime: ");
        } catch (Exception e2) {
            HashMap mapB = k.b("popTrackTag", "true");
            mapB.put("reason", e2.getMessage());
            j.e("setIsPreloadTriggerOpenedFailed", mapB);
            l.a("setIsPreloadTriggerOpenedFailed", e2);
        }
    }
}
