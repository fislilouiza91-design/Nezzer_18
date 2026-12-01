package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView;
import com.aliexpress.sky.user.ui.TroubleSignInDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartPriceReductionDialog.F2((CartPriceReductionDialog) this.b, view);
                break;
            case 1:
                ReviewSummaryPageView.c((ReviewSummaryPageView) this.b, view);
                break;
            case 2:
                TroubleSignInDialog.F2((TroubleSignInDialog) this.b, view);
                break;
            default:
                com.alibaba.aliexpress.android.search.widget.e eVar = ((FloatingSearchView) this.b).f;
                if (eVar != null) {
                    eVar.a();
                }
                break;
        }
    }
}
