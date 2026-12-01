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
    public final /* synthetic */ Object f11027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11028b;

    public /* synthetic */ d(Object obj, Object obj2) {
        this.f11027a = obj;
        this.f11028b = obj2;
    }

    public void a(Exception exc) {
        PayPalCompatActivity.o((PayPalCompatActivity) this.f11027a, (String) this.f11028b, exc);
    }

    public void c() {
        AISkuNewPicViewFragment.F2((AISkuNewPicViewFragment) this.f11027a, (JSONObject) this.f11028b);
    }

    public Object run(d61.f.b bVar) {
        return SecurityCoreComponent.a((SecurityCoreComponent) this.f11027a, (Application) this.f11028b, (d61.f.e) bVar);
    }
}
