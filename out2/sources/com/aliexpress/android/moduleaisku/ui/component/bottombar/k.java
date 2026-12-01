package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.KeyEvent;
import android.view.View;
import com.aliexpress.component.photopickerv2.activity.multi.config.CustomPreviewControllerView;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ k(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SkyPasskeyBindActivity skyPasskeyBindActivity = this.b;
        switch (this.a) {
            case 0:
                AISkuSKUBottomBarView.r((AISkuSKUBottomBarView) skyPasskeyBindActivity, view);
                break;
            case 1:
                int i = CustomPreviewControllerView.k;
                ((CustomPreviewControllerView) skyPasskeyBindActivity).onBackPressed();
                break;
            default:
                SkyPasskeyBindActivity.n(skyPasskeyBindActivity, view);
                break;
        }
    }
}
