package com.alibaba.global.payment.sdk.viewmodel;

import androidx.p004lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class j implements f0, kotlin.jvm.internal.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lambda f13325a;

    /* JADX WARN: Multi-variable type inference failed */
    public j(kv1.l lVar) {
        this.f13325a = (Lambda) lVar;
    }

    @Override // kotlin.jvm.internal.f
    @NotNull
    public final kotlin.c<?> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1074431832") ? (kotlin.c) iSurgeon.surgeon$dispatch("1074431832", new Object[]{this}) : this.f13325a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798634635")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1798634635", new Object[]{this, obj})).booleanValue();
        }
        if ((obj instanceof f0) && (obj instanceof kotlin.jvm.internal.f)) {
            return kotlin.jvm.internal.i.a(b(), ((kotlin.jvm.internal.f) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1621714498") ? ((Integer) iSurgeon.surgeon$dispatch("1621714498", new Object[]{this})).intValue() : b().hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // androidx.p004lifecycle.f0
    public final /* synthetic */ void onChanged(Object obj) {
        this.f13325a.invoke(obj);
    }
}
