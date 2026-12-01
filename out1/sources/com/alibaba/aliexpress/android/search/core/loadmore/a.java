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
    public final /* synthetic */ int f7049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7050b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f7049a = i10;
        this.f7050b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f7049a) {
            case 0:
                b.e((b) this.f7050b, view);
                break;
            case 1:
                CoinEntryView.c((CoinEntryView) this.f7050b, view);
                break;
            case 2:
                ReviewSummaryPageView.d((ReviewSummaryPageView) this.f7050b, view);
                break;
            case 3:
                com.aliexpress.android.tracking.ui.dialog.c.a(view, (com.aliexpress.android.tracking.ui.dialog.c) this.f7050b);
                break;
            case 4:
                PlusMinusEditText.a((PlusMinusEditText) this.f7050b);
                break;
            case 5:
                k.c((k) this.f7050b, view);
                break;
            case 6:
                SkyCpfVerifyFragment.Q2((SkyCpfVerifyFragment) this.f7050b, view);
                break;
            case 7:
                OpenStepsFragment.n3((OpenStepsFragment) this.f7050b, view);
                break;
            case 8:
                ActivateSearchBarLayoutV2.f((ActivateSearchBarLayoutV2) this.f7050b, view);
                break;
            default:
                ((ShareDialogFragment5ShareCode) this.f7050b).dismissAllowingStateLoss();
                break;
        }
    }
}
