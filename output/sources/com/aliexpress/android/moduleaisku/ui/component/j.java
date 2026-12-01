package com.aliexpress.android.moduleaisku.ui.component;

import androidx.p004lifecycle.f0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j<T> implements f0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f22617a = new j();

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(@Nullable T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1956675942")) {
            iSurgeon.surgeon$dispatch("1956675942", new Object[]{this, t7});
        }
    }
}
