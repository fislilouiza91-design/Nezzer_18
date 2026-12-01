package com.alibaba.aliexpress.android.search.core.loadmore;

import android.view.View;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.aliexpress.android.aehome.modules.topBar.ui.CoinEntryView;
import com.aliexpress.android.moduleaidetail.ui.headerimage.ReviewSummaryPageView;
import com.aliexpress.framework.widget.PlusMinusEditText;
import com.aliexpress.module.global.payment.front.ui.k;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import com.aliexpress.w.library.page.open.fragment.OpenStepsFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9154b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f9153a = i12;
        this.f9154b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f9153a) {
            case 0:
                b.e((b) this.f9154b, view);
                break;
            case 1:
                CoinEntryView.c((CoinEntryView) this.f9154b, view);
                break;
            case 2:
                ReviewSummaryPageView.d((ReviewSummaryPageView) this.f9154b, view);
                break;
            case 3:
                com.aliexpress.android.tracking.ui.dialog.c.a(view, (com.aliexpress.android.tracking.ui.dialog.c) this.f9154b);
                break;
            case 4:
                PlusMinusEditText.a((PlusMinusEditText) this.f9154b);
                break;
            case 5:
                k.c((k) this.f9154b, view);
                break;
            case 6:
                SkyCpfVerifyFragment.Q2((SkyCpfVerifyFragment) this.f9154b, view);
                break;
            case 7:
                OpenStepsFragment.n3((OpenStepsFragment) this.f9154b, view);
                break;
            case 8:
                ActivateSearchBarLayoutV2.f((ActivateSearchBarLayoutV2) this.f9154b, view);
                break;
            default:
                ((ShareDialogFragment5ShareCode) this.f9154b).dismissAllowingStateLoss();
                break;
        }
    }
}
