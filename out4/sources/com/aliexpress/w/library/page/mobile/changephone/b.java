package com.aliexpress.w.library.page.mobile.changephone;

import android.view.View;
import com.aliexpress.module.account.MyAccountAddEmailFragment;
import com.aliexpress.w.library.widget.WalletFrameTextInputLayout;
import tu.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ChangePhoneNumberActivity.u((ChangePhoneNumberActivity) this.b, view);
                break;
            case 1:
                WalletFrameTextInputLayout.a((WalletFrameTextInputLayout) this.b, view);
                break;
            case 2:
                k.b((k) this.b, view);
                break;
            default:
                MyAccountAddEmailFragment.E2((MyAccountAddEmailFragment) this.b, view);
                break;
        }
    }
}
