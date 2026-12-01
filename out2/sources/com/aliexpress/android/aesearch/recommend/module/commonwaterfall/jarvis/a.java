package com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.floor.product.d;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final d a;

    @NotNull
    public final c b;

    public a(@NotNull d dVar, @NotNull c cVar) {
        i.f(dVar, "item");
        this.a = dVar;
        this.b = cVar;
    }

    @NotNull
    public final c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "884476166") ? (c) iSurgeon.surgeon$dispatch("884476166", new Object[]{this}) : this.b;
    }

    @NotNull
    public final d b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1187027191") ? (d) iSurgeon.surgeon$dispatch("-1187027191", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1898991038")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1898991038", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1243906699") ? ((Integer) iSurgeon.surgeon$dispatch("-1243906699", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149143761")) {
            return (String) iSurgeon.surgeon$dispatch("-149143761", new Object[]{this});
        }
        return "CommonRecommendJarvisPending(item=" + this.a + ", data=" + this.b + ')';
    }
}
