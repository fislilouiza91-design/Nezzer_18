package com.alibaba.global.payment.ui.widgets;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarHolder;
import com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView;
import com.aliexpress.framework.widget.PlusMinusEditText;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14463b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f14462a = i12;
        this.f14463b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14462a) {
            case 0:
                AddCardView.i((AddCardView) this.f14463b, view);
                break;
            case 1:
                DeepInsightBarHolder.S((DeepInsightBarHolder) this.f14463b, view);
                break;
            case 2:
                ReviewSummaryPageView.e((ReviewSummaryPageView) this.f14463b, view);
                break;
            case 3:
                com.aliexpress.android.tracking.ui.dialog.c.d(view, (com.aliexpress.android.tracking.ui.dialog.c) this.f14463b);
                break;
            case 4:
                PlusMinusEditText.b((PlusMinusEditText) this.f14463b);
                break;
            case 5:
                com.aliexpress.module.global.payment.front.ui.k.e((com.aliexpress.module.global.payment.front.ui.k) this.f14463b, view);
                break;
            case 6:
                SkyCpfVerifyFragment.O2((SkyCpfVerifyFragment) this.f14463b, view);
                break;
            default:
                ((ShareDialogFragment5ShareCode) this.f14463b).dismissAllowingStateLoss();
                break;
        }
    }
}
