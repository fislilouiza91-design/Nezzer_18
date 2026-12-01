package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.module.share.ui.ShareDialogFragment4RealFarm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19464b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f19463a = i12;
        this.f19464b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f19463a) {
            case 0:
                AiGuidePanelView.f(view, (kv1.a) this.f19464b);
                break;
            case 1:
                ((ShareDialogFragment4RealFarm) this.f19464b).dismissAllowingStateLoss();
                break;
            default:
                CouponCodeDialogV3Fragment.T2((CouponCodeDialogV3Fragment) this.f19464b, view);
                break;
        }
    }
}
