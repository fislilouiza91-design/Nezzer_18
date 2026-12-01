package com.alibaba.global.payment.sdk.front;

import com.alibaba.global.payment.ui.widgets.KlarnaView;
import com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.module.global.payment.test.AEFrontPaymentSceneTestFragment;
import uu1.m;
import uu1.n;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements ym.b, SimpleTextInputLayout.c, g, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11107a;

    public /* synthetic */ a(Object obj) {
        this.f11107a = obj;
    }

    public EventStatus U(xm.a aVar) {
        return b.X0((b) this.f11107a, aVar);
    }

    @Override // com.alibaba.global.payment.ui.widgets.SimpleTextInputLayout.c
    public void a(String str) {
        KlarnaView.e((KlarnaView) this.f11107a, str);
    }

    public void accept(Object obj) {
        com.aliexpress.module.global.payment.test.b.K2((AEFrontPaymentSceneTestFragment.initData.3) this.f11107a, obj);
    }

    public void subscribe(m mVar) {
        lq0.a.r1((String) this.f11107a, mVar);
    }
}
