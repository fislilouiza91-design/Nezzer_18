package com.aliexpress.android.placeorder.ui.half;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24534b;

    public /* synthetic */ f(Object obj, int i12) {
        this.f24533a = i12;
        this.f24534b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f24533a) {
            case 0:
                SemiNavigationView.a((SemiNavigationView) this.f24534b, view);
                break;
            default:
                ht0.b.c((ht0.b) this.f24534b, view);
                break;
        }
    }
}
