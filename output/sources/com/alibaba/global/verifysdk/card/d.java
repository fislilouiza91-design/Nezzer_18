package com.alibaba.global.verifysdk.card;

import androidx.p004lifecycle.f0;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.module.cart.anc.biz.ANCCartFragment;
import com.aliexpress.module.cart.engine.data.RenderData;
import com.aliexpress.w.library.page.home.rep.WalletHomePADRepository;
import com.aliexpress.w.library.page.home.rep.WalletHomePADRepository$renderPAD$1$1;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14671b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f14670a = i12;
        this.f14671b = obj;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Object obj) {
        switch (this.f14670a) {
            case 0:
                i.R2((i) this.f14671b, (Integer) obj);
                break;
            case 1:
                ANCContainerView.p((ANCContainerView) this.f14671b, (List) obj);
                break;
            case 2:
                ANCCartFragment.H2((ANCCartFragment) this.f14671b, (RenderData) obj);
                break;
            default:
                WalletHomePADRepository.a((WalletHomePADRepository$renderPAD$1$1) this.f14671b, obj);
                break;
        }
    }
}
