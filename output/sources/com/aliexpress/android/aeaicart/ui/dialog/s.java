package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView;
import com.aliexpress.sky.user.ui.TroubleSignInDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16693b;

    public /* synthetic */ s(Object obj, int i12) {
        this.f16692a = i12;
        this.f16693b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16692a) {
            case 0:
                CartPriceReductionDialog.F2((CartPriceReductionDialog) this.f16693b, view);
                break;
            case 1:
                ReviewSummaryPageView.c((ReviewSummaryPageView) this.f16693b, view);
                break;
            case 2:
                TroubleSignInDialog.F2((TroubleSignInDialog) this.f16693b, view);
                break;
            default:
                FloatingSearchView.c cVar = ((FloatingSearchView) this.f16693b).f9657f;
                if (cVar != null) {
                    ((com.alibaba.aliexpress.android.search.widget.e) cVar).a();
                }
                break;
        }
    }
}
