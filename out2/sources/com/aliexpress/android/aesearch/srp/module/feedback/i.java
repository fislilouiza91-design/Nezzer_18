package com.aliexpress.android.aesearch.srp.module.feedback;

import android.view.View;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements AEPopLayerPureViewCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ FeedbackModule b;

    public i(FrameLayout frameLayout, FeedbackModule feedbackModule) {
        this.a = frameLayout;
        this.b = feedbackModule;
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback
    public final void onPopLayerPureViewCreateFailed(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595010022")) {
            iSurgeon.surgeon$dispatch("1595010022", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "errorMsg");
        }
    }

    @Override // com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback
    public final void onPopLayerPureViewCreated(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891991237")) {
            iSurgeon.surgeon$dispatch("891991237", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        FrameLayout frameLayout = this.a;
        frameLayout.removeAllViews();
        frameLayout.addView(view, -1, -1);
        frameLayout.setVisibility(0);
        FeedbackModule feedbackModule = this.b;
        FeedbackButtonView feedbackButtonView = feedbackModule.e;
        if (feedbackButtonView != null) {
            feedbackButtonView.hideButton();
        }
        j jVar = feedbackModule.d;
        if (jVar == null) {
            return;
        }
        jVar.a1(true);
    }
}
