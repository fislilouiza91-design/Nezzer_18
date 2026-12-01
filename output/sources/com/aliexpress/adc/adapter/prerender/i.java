package com.aliexpress.adc.adapter.prerender;

import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.aliexpress.module.addon.anc.biz.components.recommend.ANCRecommendListPage;
import com.aliexpress.module.home.kr.anc.tab.ANCHomeTabViewPagerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15344b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f15343a = i12;
        this.f15344b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15343a) {
            case 0:
                j.a((bs.c) this.f15344b);
                break;
            case 1:
                ANCRecommendListPage.a((ANCRecommendListPage) this.f15344b);
                break;
            case 2:
                com.aliexpress.module.global.payment.result.e.I1((PaymentPaymentResultActionViewModel) this.f15344b);
                break;
            case 3:
                ANCHomeTabViewPagerFragment.E2((ANCHomeTabViewPagerFragment) this.f15344b);
                break;
            default:
                ((um0.n) this.f15344b).a();
                break;
        }
    }
}
