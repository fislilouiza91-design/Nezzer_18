package com.aliexpress.adc.ssr.chunk;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final wr.a b = new wr.a("ssrFirstChunk");

    public static void a(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199133365")) {
            iSurgeon.surgeon$dispatch("-1199133365", new Object[]{str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "$key");
        kotlin.jvm.internal.i.f(str2, "$cacheValue");
        b.b(str, str2);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047577652")) {
            iSurgeon.surgeon$dispatch("2047577652", new Object[]{this});
        }
    }

    @NotNull
    public final String c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1498608602")) {
            return (String) iSurgeon.surgeon$dispatch("-1498608602", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "cacheKey");
        String strA = b.a(str);
        return (strA == null || TextUtils.isEmpty(strA)) ? InitSecurityBridge.BLANK_STRING : strA;
    }

    public final void d(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549556208")) {
            iSurgeon.surgeon$dispatch("-549556208", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "key");
        kotlin.jvm.internal.i.f(str2, "cacheValue");
        TaskUtil.a.g(new c(0, str, str2), "save to cache");
    }
}
