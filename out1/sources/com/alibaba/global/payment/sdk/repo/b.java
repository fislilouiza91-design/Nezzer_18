package com.alibaba.global.payment.sdk.repo;

import android.taobao.windvane.extra.uc.m;
import com.alibaba.global.payment.sdk.model.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final e f11135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f11136b;

    public b(@Nullable e eVar, @NotNull Map<String, ? extends Object> map) {
        this.f11135a = eVar;
        this.f11136b = map;
    }

    @Nullable
    public final e a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "774238107") ? (e) iSurgeon.surgeon$dispatch("774238107", new Object[]{this}) : this.f11135a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1804545124")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1804545124", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return i.a(this.f11135a, bVar.f11135a) && i.a(this.f11136b, bVar.f11136b);
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470843565")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-470843565", new Object[]{this})).intValue();
        }
        e eVar = this.f11135a;
        return this.f11136b.hashCode() + ((eVar != null ? eVar.hashCode() : 0) * 31);
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1005352209")) {
            return (String) iSurgeon.surgeon$dispatch("1005352209", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("SubmitResult(ultronData=");
        sb2.append(this.f11135a);
        sb2.append(", collectData=");
        return m.b(sb2, this.f11136b, ')');
    }
}
