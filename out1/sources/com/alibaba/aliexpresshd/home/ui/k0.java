package com.alibaba.aliexpresshd.home.ui;

import android.widget.AdapterViewFlipper;
import com.alibaba.aliexpress.android.search.activate.nav.view.search.AESearchView;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.module.myae.anc.ANCMyAEMixFragment;
import com.aliexpress.module.placeorder.biz.ui.PlaceOrderActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8526b;

    public /* synthetic */ k0(Object obj, int i10) {
        this.f8525a = i10;
        this.f8526b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8525a) {
            case 0:
                o0.g((MainActivity) this.f8526b);
                break;
            case 1:
                AEGlobalExperimentSDK.d((Throwable) this.f8526b);
                break;
            case 2:
                com.aliexpress.android.moduleaidetail.ui.bottombar.l.a((com.aliexpress.android.moduleaidetail.ui.bottombar.l) this.f8526b);
                break;
            case 3:
                com.aliexpress.module.myae.anc.m.a((ANCMyAEMixFragment) this.f8526b);
                break;
            case 4:
                PlaceOrderActivity.o((AdapterViewFlipper) this.f8526b);
                break;
            case 5:
                ((com.aliexpress.module.navigation.s) this.f8526b).h();
                break;
            case 6:
                AESearchView.c((AESearchView) this.f8526b);
                break;
            default:
                y90.c.b((String) this.f8526b);
                break;
        }
    }
}
