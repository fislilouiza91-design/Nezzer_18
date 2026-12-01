package com.alibaba.global.payment.ui.viewmodel;

import android.app.Application;
import android.widget.TextView;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.module.navigation.ahe.ANCTeslaFragment;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11772b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f11771a = i10;
        this.f11772b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11771a) {
            case 0:
                PaymentAutoSubmitActionViewModel.c1((PaymentAutoSubmitActionViewModel$submitRunnable$1) this.f11772b);
                break;
            case 1:
                com.aliexpress.android.aeflash.utils.b.a((kv1.a) this.f11772b);
                break;
            case 2:
                RcmdTabPageFragment.F2((RcmdTabPageFragment) this.f11772b);
                break;
            case 3:
                ANCTeslaFragment.G2((ANCTeslaFragment) this.f11772b);
                break;
            case 4:
                SkyCreatePasskeyActivity.m((SkyCreatePasskeyActivity) this.f11772b);
                break;
            case 5:
                d8.f.b.a((TextView) this.f11772b);
                break;
            default:
                sf.f.a((Application) this.f11772b);
                break;
        }
    }
}
