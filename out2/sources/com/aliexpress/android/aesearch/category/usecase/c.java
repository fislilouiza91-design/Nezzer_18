package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    @Nullable
    public String b;
    public long c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public long h;

    public c(@NotNull d dVar) {
        kotlin.jvm.internal.i.f(dVar, "seam");
        this.a = dVar;
    }

    public final void a(long j, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1086588299")) {
            iSurgeon.surgeon$dispatch("1086588299", new Object[]{this, str, Long.valueOf(j)});
            return;
        }
        if (this.b == null || this.f) {
            this.b = str;
            this.c = j;
            this.d = 0L;
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = 0L;
        }
    }

    public final void b(@NotNull CategoryActionError categoryActionError, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996127721")) {
            iSurgeon.surgeon$dispatch("996127721", new Object[]{this, categoryActionError, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(categoryActionError, "error");
        kotlin.jvm.internal.i.f(str2, "actionTraceIdV2");
        String str3 = this.b;
        if (str3 == null || this.f) {
            return;
        }
        this.f = true;
        this.a.a(new a(str3, categoryActionError.getCode(), str, str2, kotlin.collections.i0.e()));
    }

    public final void c(long j, @NotNull String str) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "991647682")) {
            iSurgeon.surgeon$dispatch("991647682", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "actionTraceId");
        String str2 = this.b;
        if (str2 == null || this.f || !this.e) {
            return;
        }
        this.f = true;
        long j2 = this.d - this.c;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-550502734")) {
            map = (Map) iSurgeon2.surgeon$dispatch("-550502734", new Object[]{this, str2, Long.valueOf(j)});
        } else {
            LinkedHashMap linkedHashMapH = kotlin.collections.i0.h(new Pair[]{new Pair("renderTime", String.valueOf(j - this.c))});
            if (str2.equals("ChangeFromNextPage")) {
                linkedHashMapH.put("renderType", this.g ? "hasLoading" : "noLoading");
                if (this.g) {
                    linkedHashMapH.put("loadingTime", String.valueOf(j - this.h));
                }
            }
            map = linkedHashMapH;
        }
        this.a.b(new b(str2, j2, str, map));
    }

    public final void d(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312842444")) {
            iSurgeon.surgeon$dispatch("-312842444", new Object[]{this, Long.valueOf(j)});
        } else {
            if (this.b == null || this.f) {
                return;
            }
            this.g = true;
            this.h = j;
        }
    }

    public final void e(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176035340")) {
            iSurgeon.surgeon$dispatch("1176035340", new Object[]{this, Long.valueOf(j)});
        } else {
            if (this.b == null || this.f) {
                return;
            }
            this.d = j;
            this.e = true;
        }
    }
}
