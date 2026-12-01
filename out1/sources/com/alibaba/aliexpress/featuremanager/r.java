package com.alibaba.aliexpress.featuremanager;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r {
    public static void a(@NotNull y yVar, int i10, @Nullable Integer num) {
        String str;
        String str2;
        int i11;
        kotlin.jvm.internal.i.f(yVar, "trackInfo");
        if (yVar.f7717j > 0) {
            return;
        }
        yVar.f7710c = i10;
        yVar.f7717j = System.currentTimeMillis();
        if (num != null && ((i11 = yVar.f7712e) == 0 || i11 == -9999)) {
            yVar.f7712e = num.intValue();
        }
        Pair pair = new Pair("splits", yVar.f7708a);
        Pair pair2 = new Pair(AHEScrollableLayout.MSG_PROPERTY_status, z.a(yVar.f7710c));
        int i12 = yVar.f7711d;
        if (i12 == 0) {
            str = "NOT_NEEDED";
        } else if (i12 == 1) {
            str = "NOT_HANDLED";
        } else if (i12 == 2) {
            str = "ACCEPTED";
        } else if (i12 != 3) {
            str = "UNKNOWN(" + i12 + ')';
        } else {
            str = "REJECTED";
        }
        Pair pair3 = new Pair("confirmation", str);
        Pair pair4 = new Pair("errorCode", a0.a(yVar.f7712e));
        int i13 = yVar.f7713f;
        switch (i13) {
            case -1:
                str2 = "UNKNOWN(" + i13 + ')';
                break;
            case 0:
                str2 = "0_to_200K";
                break;
            case 1:
                str2 = "200K_to_500K";
                break;
            case 2:
                str2 = "500K_to_1M";
                break;
            case 3:
                str2 = "1M_to_3M";
                break;
            case 4:
                str2 = "3M_to_5M";
                break;
            case 5:
                str2 = "5M_to_7M";
                break;
            case 6:
                str2 = "7M_to_10M";
                break;
            case 7:
                str2 = "10M_to_50M";
                break;
            case 8:
                str2 = "50M_to_MAX";
                break;
            default:
                str2 = "UNKNOWN(" + i13 + ')';
                break;
        }
        Pair pair5 = new Pair("size", str2);
        Pair pair6 = new Pair("deferred", String.valueOf(false));
        String str3 = yVar.f7709b;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        Pair pair7 = new Pair("scene", str3);
        AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
        com.aliexpress.module.launcher.monitor.d.a.a.getClass();
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("isFirstInstall", android.taobao.windvane.connect.b.f250b ? "1" : SplashScreen.track.spmD), new Pair("installType", android.taobao.windvane.connect.b.f254f), new Pair("source", yVar.f7720m), new Pair("downloadType", yVar.f7721n)});
        LinkedHashMap linkedHashMapK2 = i0.k(new Pair[]{new Pair("bytesDownloaded", String.valueOf(yVar.f7714g)), new Pair("totalBytesToDownload", String.valueOf(yVar.f7715h)), new Pair(Log.FIELD_NAME_TIME, String.valueOf(Math.max(yVar.f7717j - yVar.f7716i, -1L))), new Pair("startTime", String.valueOf(yVar.f7716i)), new Pair("endTime", String.valueOf(yVar.f7717j)), new Pair("beginDownloadingTime", String.valueOf(yVar.f7718k)), new Pair("beginInstallingTime", String.valueOf(yVar.f7719l)), new Pair("downloadedTime", String.valueOf(Math.max(yVar.f7719l - yVar.f7718k, -1L)))});
        z.a(yVar.f7710c);
        a0.a(yVar.f7712e);
        hb0.b.a("FeatureManager", "featureInstall", linkedHashMapK, linkedHashMapK2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(linkedHashMapK);
        linkedHashMap.putAll(linkedHashMapK2);
        kotlin.l lVar = kotlin.l.a;
        ke.i.u("featureInstall", linkedHashMap);
    }
}
