package com.alibaba.aliexpresshd.home.splash;

import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import com.aliexpress.framework.base.BaseTrafficActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10508b;

    public /* synthetic */ k(Object obj, int i12) {
        this.f10507a = i12;
        this.f10508b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10507a) {
            case 0:
                a0.k((a0) this.f10508b);
                break;
            case 1:
                UseCouponDialogFragment.L2((UseCouponDialogFragment) this.f10508b);
                break;
            case 2:
                ((BaseTrafficActivity) this.f10508b).lambda$trackAsync$0();
                break;
            case 3:
                o61.g0.B((z61.a.C1119a.C1120a) this.f10508b);
                break;
            default:
                AHEUniAPIUtil.m70getSystemPushStatus$lambda3((AHECallBackContext) this.f10508b);
                break;
        }
    }
}
