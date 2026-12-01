package com.aliexpress.anc.core.container;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aliexpress.android.home.base.lawfulpermission.BaseLawfulPermChecker;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements SwipeRefreshLayout.g, yu1.g, d61.f.a {
    public final /* synthetic */ Object a;

    public /* synthetic */ a(Object obj) {
        this.a = obj;
    }

    public void accept(Object obj) {
        SimpleViewModel.O0((SimpleViewModel.submit.2) this.a, obj);
    }

    public void onRefresh() {
        ANCContainerView.m69setupView$lambda3((ANCContainerView) this.a);
    }

    public Object run(d61.f.b bVar) {
        return BaseLawfulPermChecker.a((BaseLawfulPermChecker) this.a, (d61.f.e) bVar);
    }
}
