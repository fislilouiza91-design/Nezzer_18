package com.aliexpress.adc.prefetch.html;

import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final h a = new h();

    @NotNull
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @NotNull
    public static final CsrHtmlCache c = new CsrHtmlCache();

    public final void a(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451568984")) {
            iSurgeon.surgeon$dispatch("-451568984", new Object[]{this, uri});
        } else {
            c.i(uri);
        }
    }

    @NotNull
    public final Uri b(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748028999")) {
            return (Uri) iSurgeon.surgeon$dispatch("1748028999", new Object[]{this, uri});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        return w.f(uri, r.i(new String[]{"adc_strategy"}), i0.k(new Pair[]{new Pair("adc_strategy", "csr_snapshot")}));
    }

    public final boolean c(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936066870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-936066870", new Object[]{this, uri})).booleanValue();
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        if (!com.aliexpress.adc.config.e.d.s(uri)) {
            return false;
        }
        e();
        return c.b(uri);
    }

    @Nullable
    public final String d(@NotNull Uri uri) {
        CsrHtmlCache.b bVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367876261")) {
            return (String) iSurgeon.surgeon$dispatch("-367876261", new Object[]{this, uri});
        }
        kotlin.jvm.internal.i.f(uri, "uri");
        if (!er.a.a.v(uri) || !com.aliexpress.adc.config.e.d.s(uri) || (bVarC = c.c(uri)) == null) {
            return null;
        }
        com.aliexpress.adc.utils.d.e("getCsrSnapshotContent, key = " + CsrHtmlCache.e.a(uri));
        return bVarC.a();
    }

    public final synchronized void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387709231")) {
            iSurgeon.surgeon$dispatch("387709231", new Object[]{this});
            return;
        }
        if (b.compareAndSet(false, true)) {
            com.aliexpress.adc.utils.d.e("CsrHtmlSnapshotManager start init");
            c.h();
        }
    }

    public final void f(@NotNull Uri uri, @NotNull String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "100418798")) {
            iSurgeon.surgeon$dispatch("100418798", new Object[]{this, uri, str, Long.valueOf(j)});
        } else {
            e();
            c.l(uri, str, j);
        }
    }
}
