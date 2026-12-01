package com.aliexpress.anc.core.container;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                ANCContainerView.k((ANCContainerView) this.b, (List) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.l0((AISkuNPANCBottomBarVHV2) this.b, (Integer) obj);
                break;
            case 2:
                ANCCartFragment.Q2((ANCCartFragment) this.b, (Map) obj);
                break;
            case 3:
                WalletHomeCardRepository.a((WalletHomeCardRepository.removeCard.1.1) this.b, obj);
                break;
            default:
                RebindPhoneRepository.c((RebindPhoneRepository.getSMSCode.1.1) this.b, obj);
                break;
        }
    }
}
