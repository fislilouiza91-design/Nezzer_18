package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelScrollView;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelView;
import com.aliexpress.module.share.ui.ShareDialogFragment4RealFarm;
import com.aliexpress.w.library.page.open.fragment.OpenSetPasswordFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartPriceReductionDialog.G2((CartPriceReductionDialog) this.b, view);
                break;
            case 1:
                AiGuidePanelView.d((AiGuidePanelScrollView) this.b, view);
                break;
            case 2:
                OpenSetPasswordFragment.q3((OpenSetPasswordFragment) this.b, view);
                break;
            default:
                ((ShareDialogFragment4RealFarm) this.b).dismissAllowingStateLoss();
                break;
        }
    }
}
