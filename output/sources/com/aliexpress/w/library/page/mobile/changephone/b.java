package com.aliexpress.w.library.page.mobile.changephone;

import android.view.View;
import com.aliexpress.module.account.MyAccountAddEmailFragment;
import com.aliexpress.w.library.widget.WalletFrameTextInputLayout;
import tu.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40618b;

    public /* synthetic */ b(Object obj, int i12) {
        this.f40617a = i12;
        this.f40618b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f40617a) {
            case 0:
                ChangePhoneNumberActivity.u((ChangePhoneNumberActivity) this.f40618b, view);
                break;
            case 1:
                WalletFrameTextInputLayout.a((WalletFrameTextInputLayout) this.f40618b, view);
                break;
            case 2:
                k.b((k) this.f40618b, view);
                break;
            default:
                MyAccountAddEmailFragment.E2((MyAccountAddEmailFragment) this.f40618b, view);
                break;
        }
    }
}
