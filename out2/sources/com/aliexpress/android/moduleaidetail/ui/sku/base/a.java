package com.aliexpress.android.moduleaidetail.ui.sku.base;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements View.OnAttachStateChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ BaseSkuProvider.BaseSkuHolder a;

    public a(BaseSkuProvider.BaseSkuHolder baseSkuHolder) {
        this.a = baseSkuHolder;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047133842")) {
            iSurgeon.surgeon$dispatch("2047133842", new Object[]{this, view});
        } else {
            i.f(view, "v");
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324104335")) {
            iSurgeon.surgeon$dispatch("324104335", new Object[]{this, view});
            return;
        }
        i.f(view, "v");
        int i = BaseSkuProvider.BaseSkuHolder.j;
        this.a.b0();
    }
}
