package com.aliexpress.android.moduleaidetail.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;

    public d1(AIProductDetailFragment aIProductDetailFragment) {
        this.a = aIProductDetailFragment;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111390567")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1111390567", new Object[]{this})).intValue();
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            return aIProductDetailViewModel.J1();
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484802586")) {
            iSurgeon.surgeon$dispatch("-484802586", new Object[]{this, str});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.P3(str);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1561737568")) {
            iSurgeon.surgeon$dispatch("-1561737568", new Object[]{this});
            return;
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.R();
        }
    }
}
