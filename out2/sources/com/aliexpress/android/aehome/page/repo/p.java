package com.aliexpress.android.aehome.page.repo;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.stream.MtopStreamResponse;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final f a;

    @NotNull
    public final String b;
    public final long c;

    @Nullable
    public volatile Long d;

    @Nullable
    public volatile Long e;

    @Nullable
    public volatile ec.l f;

    @Nullable
    public volatile String g;

    public p(@NotNull f fVar, @NotNull String str) {
        kotlin.jvm.internal.i.f(fVar, "request");
        this.a = fVar;
        this.b = str;
        this.c = System.currentTimeMillis();
    }

    public final void a(@NotNull Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1164073298")) {
            iSurgeon.surgeon$dispatch("1164073298", new Object[]{this, th});
        } else {
            kotlin.jvm.internal.i.f(th, "throwable");
            f(th.getMessage(), th.getClass().getSimpleName(), false);
        }
    }

    public final void b(@NotNull GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse) {
        String message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380589210")) {
            iSurgeon.surgeon$dispatch("-380589210", new Object[]{this, gdmMtopStreamErrorResponse});
            return;
        }
        kotlin.jvm.internal.i.f(gdmMtopStreamErrorResponse, "response");
        this.f = gdmMtopStreamErrorResponse.statisticData;
        Exception exc = gdmMtopStreamErrorResponse.exception;
        if (exc == null || (message = exc.getMessage()) == null) {
            message = "unknown stream error";
        }
        Exception exc2 = gdmMtopStreamErrorResponse.exception;
        f(message, exc2 != null ? exc2.getClass().getSimpleName() : null, false);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707153481")) {
            iSurgeon.surgeon$dispatch("-707153481", new Object[]{this});
        } else {
            f(null, null, true);
        }
    }

    public final void d(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377461413")) {
            iSurgeon.surgeon$dispatch("-1377461413", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        MtopStreamResponse mtopStreamResponse = gdmMtopStreamResponse.response;
        String str = mtopStreamResponse != null ? mtopStreamResponse.currentId : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-825666417")) {
            iSurgeon2.surgeon$dispatch("-825666417", new Object[]{this, str});
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                try {
                    if (kotlin.jvm.internal.i.a(str, "1") || str == null) {
                        if (this.d == null) {
                            this.d = Long.valueOf(jCurrentTimeMillis);
                        }
                    } else if (str.equals("2") && this.e == null) {
                        this.e = Long.valueOf(jCurrentTimeMillis);
                    }
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f = gdmMtopStreamResponse.statisticData;
        e(g.a(gdmMtopStreamResponse.jsonObject));
    }

    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1409421560")) {
            iSurgeon.surgeon$dispatch("1409421560", new Object[]{this, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.g == null) {
                    this.g = str;
                }
                kotlin.l lVar = kotlin.l.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002802035")) {
            iSurgeon.surgeon$dispatch("2002802035", new Object[]{this, Boolean.valueOf(z), str, str2});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        h hVar = h.a;
        Pair<Long, String> pairF = hVar.f(this.f);
        h.i(hVar, this.c, jCurrentTimeMillis, g.b(this.a, this.g), z, this.d, this.e, (Long) pairF.component1(), (String) pairF.component2(), str2, str, this.b);
    }
}
