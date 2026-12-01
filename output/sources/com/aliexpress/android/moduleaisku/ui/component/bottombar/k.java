package com.aliexpress.android.moduleaisku.ui.component.bottombar;

import android.view.KeyEvent;
import android.view.View;
import com.aliexpress.component.photopickerv2.activity.multi.config.CustomPreviewControllerView;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyBindActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f22549b;

    public /* synthetic */ k(KeyEvent.Callback callback, int i12) {
        this.f22548a = i12;
        this.f22549b = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyEvent.Callback callback = this.f22549b;
        switch (this.f22548a) {
            case 0:
                AISkuSKUBottomBarView.r((AISkuSKUBottomBarView) callback, view);
                break;
            case 1:
                int i12 = CustomPreviewControllerView.f26731k;
                ((CustomPreviewControllerView) callback).onBackPressed();
                break;
            default:
                SkyPasskeyBindActivity.n((SkyPasskeyBindActivity) callback, view);
                break;
        }
    }
}
