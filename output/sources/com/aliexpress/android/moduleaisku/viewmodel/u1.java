package com.aliexpress.android.moduleaisku.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class u1<T> implements androidx.p004lifecycle.f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u1 f23532a = new u1();

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(@Nullable T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958904154")) {
            iSurgeon.surgeon$dispatch("-958904154", new Object[]{this, t7});
        }
    }
}
