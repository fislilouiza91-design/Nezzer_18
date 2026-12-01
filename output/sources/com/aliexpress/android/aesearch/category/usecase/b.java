package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f18536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f18538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f18539d;

    public b(@NotNull String actionName, long j12, @NotNull String actionTraceId, @NotNull Map extraInfo) {
        kotlin.jvm.internal.i.f(actionName, "actionName");
        kotlin.jvm.internal.i.f(actionTraceId, "actionTraceId");
        kotlin.jvm.internal.i.f(extraInfo, "extraInfo");
        this.f18536a = actionName;
        this.f18537b = j12;
        this.f18538c = actionTraceId;
        this.f18539d = extraInfo;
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
                if (kotlin.jvm.internal.i.a(this.f18536a, bVar.f18536a) && this.f18537b == bVar.f18537b && kotlin.jvm.internal.i.a(this.f18538c, bVar.f18538c) && kotlin.jvm.internal.i.a(this.f18539d, bVar.f18539d)) {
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
        int iA = androidx.credentials.d1.a(-725155166, 31, this.f18536a);
        long j12 = this.f18537b;
        return this.f18539d.hashCode() + androidx.credentials.d1.a((iA + ((int) (j12 ^ (j12 >>> 32)))) * 31, 31, this.f18538c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53786922")) {
            return (String) iSurgeon.surgeon$dispatch("53786922", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("CategoryActionSuccessParams(pageName=Category, actionName=");
        sb2.append(this.f18536a);
        sb2.append(", requestTime=");
        sb2.append(this.f18537b);
        sb2.append(", actionTraceId=");
        sb2.append(this.f18538c);
        sb2.append(", extraInfo=");
        return android.taobao.windvane.extra.uc.m.b(sb2, this.f18539d, ')');
    }
}
