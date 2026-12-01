package com.alibaba.aliexpress.android.search.recommend;

import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements ANCContainerView.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RcmdController f7479a;

    public h(RcmdController rcmdController) {
        this.f7479a = rcmdController;
    }

    public final void p(@NotNull ViewGroup viewGroup, int i10, int i11, int i12, int i13, int i14) {
        RcmdController rcmdController;
        lb.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1415497100")) {
            iSurgeon.surgeon$dispatch("1415497100", new Object[]{this, viewGroup, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "view");
        if (!ka.c.f14400a.i("appJustForYouNew") || (aVar = (rcmdController = this.f7479a).f7380d) == null) {
            return;
        }
        aVar.e(rcmdController.y(null).k());
    }
}
