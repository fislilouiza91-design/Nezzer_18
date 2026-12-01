package com.alibaba.global.payment.ui.widgets;

import android.widget.TextView;
import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel$requestCartRecommendData$1$2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class f implements mk.a.InterfaceC0771a, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f14452a;

    public /* synthetic */ f(Object obj) {
        this.f14452a = obj;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        ANCCartMainViewModel.R1((ANCCartMainViewModel$requestCartRecommendData$1$2) this.f14452a, obj);
    }

    @Override // mk.a.InterfaceC0771a
    public void c(TextView textView) {
        AddCardView.a((AddCardView) this.f14452a, textView);
    }
}
