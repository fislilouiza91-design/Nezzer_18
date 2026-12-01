package com.alibaba.aliexpress.android.search.activate.nav.activate;

import android.content.DialogInterface;
import com.aliexpress.module.home.debug.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8761a;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i12) {
        switch (this.f8761a) {
            case 0:
                ActivateNativeViewHolder.T(dialogInterface, i12);
                break;
            default:
                v.e(dialogInterface, i12);
                break;
        }
    }
}
