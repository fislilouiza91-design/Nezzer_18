package com.alibaba.global.payment.paypal;

import android.app.Application;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import com.aliexpress.module.launcher.biz.task.SecurityCoreComponent;
import com.braintreepayments.api.u1;
import dh0.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements u1, d61.f.a, h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13137b;

    public /* synthetic */ d(Object obj, Object obj2) {
        this.f13136a = obj;
        this.f13137b = obj2;
    }

    @Override // com.braintreepayments.api.u1
    public void a(Exception exc) {
        PayPalCompatActivity.o((PayPalCompatActivity) this.f13136a, (String) this.f13137b, exc);
    }

    @Override // dh0.h.a
    public void c() {
        AISkuNewPicViewFragment.F2((AISkuNewPicViewFragment) this.f13136a, (JSONObject) this.f13137b);
    }

    @Override // d61.f.a
    public Object run(d61.f.b bVar) {
        return SecurityCoreComponent.m117onExcute$lambda0((SecurityCoreComponent) this.f13136a, (Application) this.f13137b, (d61.f.e) bVar);
    }
}
