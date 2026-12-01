package com.aliexpress.component.ahe.view.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shopcart.service.IShopCartService;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements IShopCartService.IAddonViewListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ProgressContainer a;

    public g(ProgressContainer progressContainer) {
        this.a = progressContainer;
    }

    public final void onAddView(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287314337")) {
            iSurgeon.surgeon$dispatch("1287314337", new Object[]{this, view});
        } else if (view != null) {
            ProgressContainer progressContainer = this.a;
            progressContainer.removeAllViews();
            progressContainer.addView(view);
        }
    }

    public final void onRemoveView(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "477348104")) {
            iSurgeon.surgeon$dispatch("477348104", new Object[]{this, view});
        } else if (view != null) {
            this.a.removeView(view);
        }
    }
}
