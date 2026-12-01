package com.alibaba.aliexpress.android.search.recommend;

import android.os.Bundle;
import com.alibaba.aliexpresshd.home.ui.MainActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9587c;

    public /* synthetic */ i(Object obj, Object obj2, int i12) {
        this.f9585a = i12;
        this.f9586b = obj;
        this.f9587c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9585a) {
            case 0:
                RcmdController.c.d((RcmdController) this.f9586b, (ia.d) this.f9587c);
                break;
            default:
                MainActivity.n((MainActivity) this.f9586b, (Bundle) this.f9587c);
                break;
        }
    }
}
