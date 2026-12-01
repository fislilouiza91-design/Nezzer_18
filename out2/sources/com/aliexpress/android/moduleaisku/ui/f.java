package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final f a = new f();

    @Nullable
    public static WeakReference<com.aliexpress.android.moduleaisku.util.w> b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737609367")) {
            iSurgeon.surgeon$dispatch("-737609367", new Object[]{this});
        } else {
            b = null;
        }
    }

    @Nullable
    public final com.aliexpress.android.moduleaisku.util.w b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662896490")) {
            return (com.aliexpress.android.moduleaisku.util.w) iSurgeon.surgeon$dispatch("662896490", new Object[]{this});
        }
        WeakReference<com.aliexpress.android.moduleaisku.util.w> weakReference = b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void c(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012350968")) {
            iSurgeon.surgeon$dispatch("-1012350968", new Object[]{this, wVar});
        } else {
            kotlin.jvm.internal.i.f(wVar, "tracker");
            b = new WeakReference<>(wVar);
        }
    }
}
