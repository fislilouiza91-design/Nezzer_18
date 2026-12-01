package com.aliexpress.module.global.payment.wallet.widget;

import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.sky.user.widgets.SkyEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class h implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f31141b;

    public /* synthetic */ h(ViewGroup viewGroup, int i12) {
        this.f31140a = i12;
        this.f31141b = viewGroup;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z12) {
        switch (this.f31140a) {
            case 0:
                WalletInputLayout.u((WalletInputLayout) this.f31141b, view, z12);
                break;
            default:
                SkyEditText.e((SkyEditText) this.f31141b, view, z12);
                break;
        }
    }
}
