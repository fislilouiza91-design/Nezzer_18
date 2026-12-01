package com.aliexpress.adc.utils;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nCdnUrlUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CdnUrlUtil.kt\ncom/aliexpress/adc/utils/CdnUrlUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1855#2,2:112\n1855#2,2:114\n*S KotlinDebug\n*F\n+ 1 CdnUrlUtil.kt\ncom/aliexpress/adc/utils/CdnUrlUtil\n*L\n28#1:112,2\n74#1:114,2\n*E\n"})
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    static {
        kotlin.collections.r.i(new String[]{"g.alicdn.com/", "assets.alicdn.com/g/"});
    }

    @JvmStatic
    @Nullable
    public static final String b(@Nullable String str) {
        int iC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1858227951")) {
            return (String) iSurgeon.surgeon$dispatch("-1858227951", new Object[]{str});
        }
        if (str == null || str.length() == 0 || (iC = kotlin.text.w.C(str, "??", 0, false, 6)) < 0) {
            return null;
        }
        if (kotlin.text.w.u(str, "g.alicdn.com/", false)) {
            String strSubstring = str.substring(0, kotlin.text.w.C(str, "g.alicdn.com/", 0, false, 6) + 13);
            kotlin.jvm.internal.i.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        if (kotlin.text.w.u(str, "assets.alicdn.com/g/", false)) {
            String strSubstring2 = str.substring(0, kotlin.text.w.C(str, "assets.alicdn.com/g/", 0, false, 6) + 20);
            kotlin.jvm.internal.i.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring2;
        }
        String strA = a.a();
        if (strA.length() <= 0 || !kotlin.text.w.u(str, strA, false)) {
            String strSubstring3 = str.substring(0, iC);
            kotlin.jvm.internal.i.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring3;
        }
        String strSubstring4 = str.substring(0, strA.length() + kotlin.text.w.C(str, strA, 0, false, 6));
        kotlin.jvm.internal.i.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring4;
    }

    @JvmStatic
    @NotNull
    public static final String c(@NotNull String str) {
        String strP = InitSecurityBridge.BLANK_STRING;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568839481")) {
            return (String) iSurgeon.surgeon$dispatch("1568839481", new Object[]{str});
        }
        kotlin.jvm.internal.i.f(str, "cdnUrl");
        try {
            for (String str2 : kotlin.collections.r.g(new String[]{"g.alicdn.com/", "assets.alicdn.com/g/", a.a()})) {
                if (kotlin.text.w.u(str, str2, false)) {
                    strP = kotlin.text.t.p((String) kotlin.text.w.M(str, new String[]{str2}, 0, 6).get(1), "??", InitSecurityBridge.BLANK_STRING);
                    break;
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        d.y("cannot remove domain url: ".concat(str));
        return str;
    }

    @JvmStatic
    public static final boolean d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1122372664")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1122372664", new Object[]{str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
        return kotlin.text.w.u(str, "g.alicdn.com/", false) || kotlin.text.w.u(str, "assets.alicdn.com/g/", false) || kotlin.text.w.u(str, a.a(), false);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1692915815") ? (String) iSurgeon.surgeon$dispatch("-1692915815", new Object[]{this}) : AdcConfigManager.a.h("combo_cdn_host", "assets.aliexpress-media.com/g/");
    }

    public final boolean e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1308557609")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1308557609", new Object[]{this, str})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "domain");
        return kotlin.text.t.l(str, "g.alicdn.com/", false) || kotlin.text.t.l(str, "assets.alicdn.com/g/", false) || kotlin.text.t.l(str, a(), false);
    }
}
