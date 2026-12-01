package com.aliexpress.android.aesearch.srp.share;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    @NotNull
    public final j a(@NotNull Context context, @NotNull k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-389505301")) {
            return (j) iSurgeon.surgeon$dispatch("-389505301", new Object[]{this, context, kVar});
        }
        kotlin.jvm.internal.i.f(kVar, "spec");
        return new SearchListView(context, kVar.c(), kVar.b(), kVar.a(), kVar.d(), kVar.e());
    }

    @NotNull
    public final View b(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "109762269") ? (View) iSurgeon.surgeon$dispatch("109762269", new Object[]{this, context}) : new FrameLayout(context);
    }
}
