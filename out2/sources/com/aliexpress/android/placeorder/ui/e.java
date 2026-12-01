package com.aliexpress.android.placeorder.ui;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback;
import com.aliexpress.service.app.BaseActivity;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements IFetchResourceCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PlaceOrderActivity a;
    public final /* synthetic */ String b;

    public e(PlaceOrderActivity placeOrderActivity, String str) {
        this.a = placeOrderActivity;
        this.b = str;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback
    public final void fetchFail() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "270840306")) {
            iSurgeon.surgeon$dispatch("270840306", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback
    public final void fetchSuccess(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250275611")) {
            iSurgeon.surgeon$dispatch("250275611", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        BaseActivity baseActivity = this.a;
        if (baseActivity.isDestroyed() || baseActivity.isFinishing()) {
            return;
        }
        baseActivity.H("GetViewSuccess_HouyiPop");
        baseActivity.j = new Pair(this.b, view);
    }
}
