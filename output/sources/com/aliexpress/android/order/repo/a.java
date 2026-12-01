package com.aliexpress.android.order.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Object f23587b;

    public a(boolean z12, @Nullable Object obj) {
        this.f23586a = z12;
        this.f23587b = obj;
    }

    @Nullable
    public final Object a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1352926774") ? iSurgeon.surgeon$dispatch("-1352926774", new Object[]{this}) : this.f23587b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-380202398") ? ((Boolean) iSurgeon.surgeon$dispatch("-380202398", new Object[]{this})).booleanValue() : this.f23586a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "590631683")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("590631683", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f23586a == aVar.f23586a && kotlin.jvm.internal.i.a(this.f23587b, aVar.f23587b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1940607814")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1940607814", new Object[]{this})).intValue();
        }
        boolean z12 = this.f23586a;
        int i12 = (z12 ? 1 : z12) * 31;
        Object obj = this.f23587b;
        return i12 + (obj != null ? obj.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2053578102")) {
            return (String) iSurgeon.surgeon$dispatch("-2053578102", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("NetworkCallbackResult(isSuccessful=");
        sb2.append(this.f23586a);
        sb2.append(", data=");
        return anet.channel.session.h.c(sb2, this.f23587b, ')');
    }
}
