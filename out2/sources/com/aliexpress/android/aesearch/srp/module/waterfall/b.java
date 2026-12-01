package com.aliexpress.android.aesearch.srp.module.waterfall;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.module.addon.anc.engine.ANCAddOnBaseViewModel;
import com.aliexpress.module.myae.MyProfileViewModel;
import com.aliexpress.w.library.page.bonus.fragment.BaseBonusListFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements ym.b, yu1.g, SwipeRefreshLayout.g {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return ItemListModule.p((ItemListModule) this.b, aVar);
    }

    public void accept(Object obj) {
        switch (this.a) {
            case 1:
                ANCAddOnBaseViewModel.U0((ANCAddOnBaseViewModel.refresh.1) this.b, obj);
                break;
            default:
                com.aliexpress.module.myae.f.q1((MyProfileViewModel.refresh.2) this.b, obj);
                break;
        }
    }

    public void onRefresh() {
        BaseBonusListFragment.L2((BaseBonusListFragment) this.b);
    }
}
