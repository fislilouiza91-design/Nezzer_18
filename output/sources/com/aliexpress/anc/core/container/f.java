package com.aliexpress.anc.core.container;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.component.ahe.view.AHEAEAutoScrollerLayoutWidgetNode;
import com.aliexpress.module.global.wallet.ae.AEWalletBindCardResultFragment2;
import com.aliexpress.module.home.kr.tab.KRTopBarManagerV2;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16184b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f16183a = i12;
        this.f16184b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16183a) {
            case 0:
                ANCContainerView.m((ANCContainerView) this.f16184b);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.n0((AISkuNPANCBottomBarVHV2) this.f16184b);
                break;
            case 2:
                ((AHEAEAutoScrollerLayoutWidgetNode) this.f16184b).lambda$startScroll$0();
                break;
            case 3:
                AEWalletBindCardResultFragment2.p3((AEWalletBindCardResultFragment2) this.f16184b);
                break;
            case 4:
                KRTopBarManagerV2.c((KRTopBarManagerV2) this.f16184b);
                break;
            default:
                RebindVerifyFragment.r3((RebindVerifyFragment) this.f16184b);
                break;
        }
    }
}
