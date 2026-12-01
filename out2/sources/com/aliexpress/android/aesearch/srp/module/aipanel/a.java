package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.view.View;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import com.aliexpress.module.share.ui.ShareDialogFragment4RealFarm;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                AiGuidePanelView.f(view, (kv1.a) this.b);
                break;
            case 1:
                ((ShareDialogFragment4RealFarm) this.b).dismissAllowingStateLoss();
                break;
            default:
                CouponCodeDialogV3Fragment.T2((CouponCodeDialogV3Fragment) this.b, view);
                break;
        }
    }
}
