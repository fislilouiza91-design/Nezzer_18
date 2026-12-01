package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d1 f18563a = new d1();

    public final void a(@NotNull String source, @NotNull Map<String, String> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168613119")) {
            iSurgeon.surgeon$dispatch("-168613119", new Object[]{this, source, params});
        } else {
            kotlin.jvm.internal.i.f(source, "source");
            kotlin.jvm.internal.i.f(params, "params");
        }
    }
}
