package com.aliexpress.anc.core.container;

import androidx.p004lifecycle.f0;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomeCardRepository$removeCard$1$1;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository;
import com.aliexpress.w.library.page.rebind.rep.RebindPhoneRepository$getSMSCode$1$1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16190b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f16189a = i12;
        this.f16190b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f16189a) {
            case 0:
                ANCContainerView.k((ANCContainerView) this.f16190b, (List) obj);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.l0((AISkuNPANCBottomBarVHV2) this.f16190b, (Integer) obj);
                break;
            case 2:
                ANCCartFragment.Q2((ANCCartFragment) this.f16190b, (Map) obj);
                break;
            case 3:
                WalletHomeCardRepository.a((WalletHomeCardRepository$removeCard$1$1) this.f16190b, obj);
                break;
            default:
                RebindPhoneRepository.c((RebindPhoneRepository$getSMSCode$1$1) this.f16190b, obj);
                break;
        }
    }
}
