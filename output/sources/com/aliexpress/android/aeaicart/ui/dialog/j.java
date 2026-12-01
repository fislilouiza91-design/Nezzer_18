package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16656b;

    public /* synthetic */ j(Object obj, int i12) {
        this.f16655a = i12;
        this.f16656b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16655a) {
            case 0:
                CartManageDialog.H2((CartManageDialog) this.f16656b, view);
                break;
            case 1:
                SkySetPasswordActivity.o((SkySetPasswordActivity) this.f16656b, view);
                break;
            case 2:
                d90.e.a((d90.e) this.f16656b, view);
                break;
            default:
                tv0.a.u((iw0.d) this.f16656b, view);
                break;
        }
    }
}
