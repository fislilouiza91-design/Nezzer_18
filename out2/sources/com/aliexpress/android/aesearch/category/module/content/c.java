package com.aliexpress.android.aesearch.category.module.content;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.module.myae.anc.ANCMyAEMainViewModel;
import com.aliexpress.w.counter.signup.WSignUpCounterFragment2;
import com.aliexpress.w.library.page.bonus.fragment.BonusHistoryFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class c implements yu1.g, ym.b, SwipeRefreshLayout.g {
    public final /* synthetic */ Object a;

    @Override // ym.b
    public EventStatus U(xm.a aVar) {
        return WSignUpCounterFragment2.S2((WSignUpCounterFragment2) this.a, aVar);
    }

    public void accept(Object obj) {
        ANCMyAEMainViewModel.r1((ANCMyAEMainViewModel.loadData.2) this.a, obj);
    }

    public void onRefresh() {
        BonusHistoryFragment.J2((BonusHistoryFragment) this.a);
    }
}
