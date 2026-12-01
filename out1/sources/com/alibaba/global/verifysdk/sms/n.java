package com.alibaba.global.verifysdk.sms;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.component.photopicker.VideoFragment;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderMainViewModel;
import com.facebook.FacebookException;
import com.facebook.internal.WebDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class n implements yu1.g, d61.f.a, hd0.a.b, WebDialog.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12652b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f12651a = i10;
        this.f12652b = obj;
    }

    public void a(Bundle bundle, FacebookException facebookException) {
        com.facebook.internal.j jVar = (com.facebook.internal.j) this.f12652b;
        kotlin.jvm.internal.i.f(jVar, "this$0");
        FragmentActivity fragmentActivityM59getActivity = jVar.getActivity();
        if (fragmentActivityM59getActivity == null) {
            return;
        }
        Intent intent = new Intent();
        if (bundle == null) {
            bundle = new Bundle();
        }
        intent.putExtras(bundle);
        fragmentActivityM59getActivity.setResult(-1, intent);
        fragmentActivityM59getActivity.finish();
    }

    public void accept(Object obj) {
        switch (this.f12651a) {
            case 0:
                SMSVerifyViewModel.N0((SMSVerifyViewModel$submit$3) this.f12652b, obj);
                break;
            default:
                GalaxyPlaceOrderMainViewModel.S0((GalaxyPlaceOrderMainViewModel.handleFillCardPageReturn.2) this.f12652b, obj);
                break;
        }
    }

    public void c(com.aliexpress.component.photopicker.f fVar) {
        ((VideoFragment) this.f12652b).Q2(fVar.a);
    }

    public Object run(d61.f.b bVar) {
        return com.aliexpress.android.order.repo.d.c((com.aliexpress.android.order.repo.d) this.f12652b, (d61.f.e) bVar);
    }
}
