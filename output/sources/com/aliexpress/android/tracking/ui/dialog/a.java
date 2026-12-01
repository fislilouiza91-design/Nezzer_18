package com.aliexpress.android.tracking.ui.dialog;

import android.view.View;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayoutV2;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.sky.user.ui.fragments.cpf.SkyCpfVerifyFragment;
import com.lazada.msg.ui.view.guide.GuideLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24926b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f24925a = i12;
        this.f24926b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24925a) {
            case 0:
                c.c(view, (c) this.f24926b);
                break;
            case 1:
                SkyCpfVerifyFragment.S2((SkyCpfVerifyFragment) this.f24926b, view);
                break;
            case 2:
                GuideLayout.b(view, (GuideLayout) this.f24926b);
                break;
            case 3:
                ActivateSearchBarLayoutV2.e((ActivateSearchBarLayoutV2) this.f24926b, view);
                break;
            default:
                ((ShareDialogFragment5ShareCode) this.f24926b).dismissAllowingStateLoss();
                break;
        }
    }
}
