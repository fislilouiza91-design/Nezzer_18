package com.aliexpress.anc.core.container;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository$renderMyCard$1$1;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16188b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f16187a = i12;
        this.f16188b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f16187a) {
            case 0:
                ANCContainerView.g((ANCContainerView) this.f16188b, (List) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.o0((AISkuNPANCBottomBarVHV2) this.f16188b, (Boolean) obj);
                break;
            case 2:
                ANCCartFragment.O2((ANCCartFragment) this.f16188b, (String) obj);
                break;
            default:
                WalletHomeCardRepository.b((WalletHomeCardRepository$renderMyCard$1$1) this.f16188b, obj);
                break;
        }
    }
}
