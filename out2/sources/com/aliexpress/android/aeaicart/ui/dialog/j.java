package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                CartManageDialog.H2((CartManageDialog) this.b, view);
                break;
            case 1:
                SkySetPasswordActivity.o((SkySetPasswordActivity) this.b, view);
                break;
            case 2:
                d90.e.a((d90.e) this.b, view);
                break;
            default:
                tv0.a.u((iw0.d) this.b, view);
                break;
        }
    }
}
