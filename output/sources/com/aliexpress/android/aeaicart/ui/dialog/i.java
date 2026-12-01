package com.aliexpress.android.aeaicart.ui.dialog;

import android.view.View;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16648b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f16647a = i12;
        this.f16648b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f16647a) {
            case 0:
                CartManageDialog.G2((CartManageDialog) this.f16648b, view);
                break;
            default:
                SkySetPasswordActivity.n((SkySetPasswordActivity) this.f16648b, view);
                break;
        }
    }
}
