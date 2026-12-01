package com.aliexpress.android.aesearch.common.searchbar.repo;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f18827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f18828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f18829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f18830d;

    public p() {
        this(15, null);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224793147") ? (String) iSurgeon.surgeon$dispatch("-224793147", new Object[]{this}) : this.f18827a;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1078489166") ? (Map) iSurgeon.surgeon$dispatch("1078489166", new Object[]{this}) : this.f18830d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1201413581") ? (String) iSurgeon.surgeon$dispatch("1201413581", new Object[]{this}) : this.f18828b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1302337878")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1302337878", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.i.a(this.f18827a, pVar.f18827a) && kotlin.jvm.internal.i.a(this.f18828b, pVar.f18828b) && kotlin.jvm.internal.i.a(this.f18829c, pVar.f18829c) && kotlin.jvm.internal.i.a(this.f18830d, pVar.f18830d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "314931469") ? ((Integer) iSurgeon.surgeon$dispatch("314931469", new Object[]{this})).intValue() : this.f18830d.hashCode() + d1.a(d1.a(this.f18827a.hashCode() * 31, 31, this.f18828b), 31, this.f18829c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465522537")) {
            return (String) iSurgeon.surgeon$dispatch("-1465522537", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("ShadingRequest(alias=");
        sb2.append(this.f18827a);
        sb2.append(", version=");
        sb2.append(this.f18828b);
        sb2.append(", appId=");
        sb2.append(this.f18829c);
        sb2.append(", params=");
        return android.taobao.windvane.extra.uc.m.b(sb2, this.f18830d, ')');
    }

    public p(int i12, Map params) {
        params = (i12 & 8) != 0 ? i0.e() : params;
        kotlin.jvm.internal.i.f(params, "params");
        this.f18827a = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.f18828b = "1.0";
        this.f18829c = "31908";
        this.f18830d = params;
    }
}
