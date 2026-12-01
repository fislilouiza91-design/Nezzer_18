package com.aliexpress.anc.core.container;

import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.component.ahe.view.AHEAEAutoScrollerLayoutWidgetNode;
import com.aliexpress.module.global.wallet.ae.AEWalletBindCardResultFragment2;
import com.aliexpress.module.home.kr.tab.KRTopBarManagerV2;
import com.aliexpress.w.library.page.rebind.fragment.RebindVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ANCContainerView.m((ANCContainerView) this.b);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.n0((AISkuNPANCBottomBarVHV2) this.b);
                break;
            case 2:
                ((AHEAEAutoScrollerLayoutWidgetNode) this.b).lambda$startScroll$0();
                break;
            case 3:
                AEWalletBindCardResultFragment2.p3((AEWalletBindCardResultFragment2) this.b);
                break;
            case 4:
                KRTopBarManagerV2.c((KRTopBarManagerV2) this.b);
                break;
            default:
                RebindVerifyFragment.r3((RebindVerifyFragment) this.b);
                break;
        }
    }
}
