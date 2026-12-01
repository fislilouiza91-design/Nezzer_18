package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.alibaba.aliexpress.android.search.view.FloatingSearchView;
import com.aliexpress.module.share.ui.ShareDialogFragment5ShareCode;
import com.aliexpress.sky.user.ui.TroubleSignInDialog;
import com.lazada.msg.ui.view.guide.GuideLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16695b;

    public /* synthetic */ t(Object obj, int i12) {
        this.f16694a = i12;
        this.f16695b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16694a) {
            case 0:
                CartPriceReductionDialog.E2((CartPriceReductionDialog) this.f16695b, view);
                break;
            case 1:
                TroubleSignInDialog.E2((TroubleSignInDialog) this.f16695b, view);
                break;
            case 2:
                GuideLayout.d(view, (GuideLayout) this.f16695b);
                break;
            case 3:
                ((ShareDialogFragment5ShareCode) this.f16695b).dismissAllowingStateLoss();
                break;
            default:
                FloatingSearchView.d dVar = ((FloatingSearchView) this.f16695b).f9658g;
                if (dVar != null) {
                    ((com.alibaba.aliexpress.android.search.widget.f) dVar).a();
                }
                break;
        }
    }
}
