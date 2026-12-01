package com.aliexpress.android.aeaicart.ui;

import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import tu.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16534b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f16533a = i12;
        this.f16534b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16533a) {
            case 0:
                CartPageFragment.M2((CartPageFragment) this.f16534b);
                break;
            default:
                n.l((RemoteImageView) this.f16534b);
                break;
        }
    }
}
