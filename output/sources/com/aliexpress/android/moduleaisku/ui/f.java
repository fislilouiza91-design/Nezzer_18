package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f22784a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static WeakReference<com.aliexpress.android.moduleaisku.util.w> f22785b;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737609367")) {
            iSurgeon.surgeon$dispatch("-737609367", new Object[]{this});
        } else {
            f22785b = null;
        }
    }

    @Nullable
    public final com.aliexpress.android.moduleaisku.util.w b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662896490")) {
            return (com.aliexpress.android.moduleaisku.util.w) iSurgeon.surgeon$dispatch("662896490", new Object[]{this});
        }
        WeakReference<com.aliexpress.android.moduleaisku.util.w> weakReference = f22785b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void c(@NotNull com.aliexpress.android.moduleaisku.util.w tracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1012350968")) {
            iSurgeon.surgeon$dispatch("-1012350968", new Object[]{this, tracker});
        } else {
            kotlin.jvm.internal.i.f(tracker, "tracker");
            f22785b = new WeakReference<>(tracker);
        }
    }
}
