package com.alibaba.global.payment.paypal;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.global.payment.ui.widgets.KlarnaView;
import com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout;
import com.aliexpress.adc.config.BaseOrangeConfig;
import com.aliexpress.adc.ui.impl.page.PullRefreshDelegate;
import com.braintreepayments.api.v0;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements v0, SimpleTextInputLayout.c, zg0.c, SwipeRefreshLayout.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11026a;

    public /* synthetic */ c(Object obj) {
        this.f11026a = obj;
    }

    @Override // com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout.c
    public void a(String str) {
        KlarnaView.g((KlarnaView) this.f11026a, str);
    }

    public void b(String str, Exception exc) {
        PayPalCompatActivity.p((PayPalCompatActivity) this.f11026a, str, exc);
    }

    public void onConfigUpdate(String str, Map map) {
        BaseOrangeConfig.a((BaseOrangeConfig) this.f11026a, str, map);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.g
    public void onRefresh() {
        com.aliexpress.adc.sdk.pullrefresh.a.e((PullRefreshDelegate.pullRefreshListener.2.a) this.f11026a);
    }
}
