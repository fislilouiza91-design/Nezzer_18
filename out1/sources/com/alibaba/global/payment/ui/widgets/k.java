package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailActivity;
import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.widget.widget.AEFarm2x2NormalWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements CardNumberLayout.i, androidx.core.view.g0, yu1.g, d61.f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12366a;

    public /* synthetic */ k(Object obj) {
        this.f12366a = obj;
    }

    public void accept(Object obj) {
        ANCCartMainViewModel.W1((ANCCartMainViewModel.doAsyncRequest.1) this.f12366a, obj);
    }

    @Override // androidx.core.view.g0
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        return AIProductDetailActivity.n((View) this.f12366a, view, windowInsetsCompat);
    }

    public Object run(d61.f.b bVar) {
        return AEFarm2x2NormalWidget.a((AEFarm2x2NormalWidget) this.f12366a, (d61.f.e) bVar);
    }
}
