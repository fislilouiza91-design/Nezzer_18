package com.aliexpress.anc.core.container;

import androidx.lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements f0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onChanged(Object obj) {
        switch (this.a) {
            case 0:
                ANCContainerView.g((ANCContainerView) this.b, (List) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.o0((AISkuNPANCBottomBarVHV2) this.b, (Boolean) obj);
                break;
            case 2:
                ANCCartFragment.O2((ANCCartFragment) this.b, (String) obj);
                break;
            default:
                WalletHomeCardRepository.b((WalletHomeCardRepository.renderMyCard.1.1) this.b, obj);
                break;
        }
    }
}
