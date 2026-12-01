package com.aliexpress.module.cart.anc.biz;

import android.view.View;
import androidx.p004lifecycle.x;
import com.aliexpress.module.cart.cod.dialog.CODPaymentMethodDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f28561b;

    public /* synthetic */ c(x xVar, int i12) {
        this.f28560a = i12;
        this.f28561b = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28560a) {
            case 0:
                ANCCartChoiceBarImpl.e((ANCCartChoiceBarImpl) this.f28561b, view);
                break;
            default:
                CODPaymentMethodDialog.H2((CODPaymentMethodDialog) this.f28561b, view);
                break;
        }
    }
}
