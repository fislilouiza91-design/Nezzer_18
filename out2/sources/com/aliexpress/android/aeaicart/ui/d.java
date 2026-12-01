package com.aliexpress.android.aeaicart.ui;

import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import tu.n;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CartPageFragment.M2((CartPageFragment) this.b);
                break;
            default:
                n.l((RemoteImageView) this.b);
                break;
        }
    }
}
