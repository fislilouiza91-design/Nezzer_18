package com.alibaba.aliexpress.android.search.recommend;

import android.os.Bundle;
import com.alibaba.aliexpresshd.home.ui.MainActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7482c;

    public /* synthetic */ i(Object obj, Object obj2, int i10) {
        this.f7480a = i10;
        this.f7481b = obj;
        this.f7482c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7480a) {
            case 0:
                RcmdController.c.d((RcmdController) this.f7481b, (ia.d) this.f7482c);
                break;
            default:
                MainActivity.n((MainActivity) this.f7481b, (Bundle) this.f7482c);
                break;
        }
    }
}
