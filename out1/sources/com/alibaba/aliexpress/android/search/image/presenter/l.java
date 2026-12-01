package com.alibaba.aliexpress.android.search.image.presenter;

import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements ANCContainerView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageSearchV3Presenter f7266a;

    public l(ImageSearchV3Presenter imageSearchV3Presenter) {
        this.f7266a = imageSearchV3Presenter;
    }

    public final void p(@NotNull ViewGroup viewGroup, int i10, int i11, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "952029497")) {
            iSurgeon.surgeon$dispatch("952029497", new Object[]{this, viewGroup, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "view");
        if (i11 == 0) {
            return;
        }
        this.f7266a.i();
    }
}
