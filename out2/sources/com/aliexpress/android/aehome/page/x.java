package com.aliexpress.android.aehome.page;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.motion.HomeMotionViewModel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947227414")) {
            return (T) iSurgeon.surgeon$dispatch("-947227414", new Object[]{this, cls});
        }
        kotlin.jvm.internal.i.f(cls, "modelClass");
        return new HomeMotionViewModel();
    }
}
