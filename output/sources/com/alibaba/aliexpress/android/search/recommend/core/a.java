package com.alibaba.aliexpress.android.search.recommend.core;

import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingButtonView;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.placeorder.biz.ui.AHEPageDialogFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9542b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f9541a = i12;
        this.f9542b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9541a) {
            case 0:
                b.q0((b) this.f9542b);
                break;
            case 1:
                com.aliexpress.adc.monitor.i.a((String) this.f9542b);
                break;
            case 2:
                ShoppingCartFloatingButtonView.a((ShoppingCartFloatingButtonView) this.f9542b);
                break;
            case 3:
                KRHomeFragmentV5.H2((KRHomeFragmentV5) this.f9542b);
                break;
            default:
                AHEPageDialogFragment.F2((AHEPageDialogFragment) this.f9542b);
                break;
        }
    }
}
