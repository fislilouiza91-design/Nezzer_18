package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;
    public final long b;

    @NotNull
    public final String c;

    @NotNull
    public final Map<String, String> d;

    public b(@NotNull String str, long j, @NotNull String str2, @NotNull Map map) {
        kotlin.jvm.internal.i.f(str, "actionName");
        kotlin.jvm.internal.i.f(str2, "actionTraceId");
        kotlin.jvm.internal.i.f(map, "extraInfo");
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = map;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311220125")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-311220125", new Object[]{this, obj})).booleanValue();
        }
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                bVar.getClass();
                if (kotlin.jvm.internal.i.a(this.a, bVar.a) && this.b == bVar.b && kotlin.jvm.internal.i.a(this.c, bVar.c) && kotlin.jvm.internal.i.a(this.d, bVar.d)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102771174")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2102771174", new Object[]{this})).intValue();
        }
        int iA = androidx.credentials.d1.a(-725155166, 31, this.a);
        long j = this.b;
        return this.d.hashCode() + androidx.credentials.d1.a((iA + ((int) (j ^ (j >>> 32)))) * 31, 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53786922")) {
            return (String) iSurgeon.surgeon$dispatch("53786922", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("CategoryActionSuccessParams(pageName=Category, actionName=");
        sb.append(this.a);
        sb.append(", requestTime=");
        sb.append(this.b);
        sb.append(", actionTraceId=");
        sb.append(this.c);
        sb.append(", extraInfo=");
        return android.taobao.windvane.extra.uc.m.b(sb, this.d, ')');
    }
}
