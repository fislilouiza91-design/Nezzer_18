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

    @NotNull
    public final String a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final Map<String, String> d;

    public p() {
        this(15, null);
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-224793147") ? (String) iSurgeon.surgeon$dispatch("-224793147", new Object[]{this}) : this.a;
    }

    @NotNull
    public final Map<String, String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1078489166") ? (Map) iSurgeon.surgeon$dispatch("1078489166", new Object[]{this}) : this.d;
    }

    @NotNull
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1201413581") ? (String) iSurgeon.surgeon$dispatch("1201413581", new Object[]{this}) : this.b;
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
        return kotlin.jvm.internal.i.a(this.a, pVar.a) && kotlin.jvm.internal.i.a(this.b, pVar.b) && kotlin.jvm.internal.i.a(this.c, pVar.c) && kotlin.jvm.internal.i.a(this.d, pVar.d);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "314931469") ? ((Integer) iSurgeon.surgeon$dispatch("314931469", new Object[]{this})).intValue() : this.d.hashCode() + d1.a(d1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1465522537")) {
            return (String) iSurgeon.surgeon$dispatch("-1465522537", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("ShadingRequest(alias=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", appId=");
        sb.append(this.c);
        sb.append(", params=");
        return android.taobao.windvane.extra.uc.m.b(sb, this.d, ')');
    }

    public p(int i, Map map) {
        map = (i & 8) != 0 ? i0.e() : map;
        kotlin.jvm.internal.i.f(map, "params");
        this.a = "mtop.relationrecommend.aliexpressrecommend.recommend";
        this.b = "1.0";
        this.c = "31908";
        this.d = map;
    }
}
