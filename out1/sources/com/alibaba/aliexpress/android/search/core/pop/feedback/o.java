package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.view.View;
import com.aliexpress.android.moduleaidetail.ui.sku.provider.EUUSSkuProvider;
import com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class o implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7147b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f7146a = i10;
        this.f7147b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f7147b;
        switch (this.f7146a) {
            case 0:
                FeedbackContainer.c((FeedbackContainer) obj, view);
                break;
            case 1:
                EUUSSkuProvider.B((EUUSSkuProvider) obj, view);
                break;
            case 2:
                SNSLoginView.a((SNSLoginView) obj, view);
                break;
            case 3:
                OpenWalletCommonPageFragment.T2((OpenWalletCommonPageFragment) obj, view);
                break;
            case 4:
                String str = DetailStoreCombineRcmdActivity.KEY_TPP_PARAMS;
                DetailStoreCombineRcmdActivity detailStoreCombineRcmdActivity = (DetailStoreCombineRcmdActivity) obj;
                ke.i.F("DetailCombineRec", "detail_cart_exp_click", detailStoreCombineRcmdActivity.getKvMap());
                Nav.d(detailStoreCombineRcmdActivity).z("https://m.aliexpress.com/shopcart/detail.htm");
                break;
            case 5:
                ft0.a.U((ft0.a) obj, view);
                break;
            default:
                wg.b.b((wg.b) obj, view);
                break;
        }
    }
}
