package com.aliexpress.android.aehome.page;

import android.app.Application;
import com.aliexpress.module.view.im.ImConversationDetailContainerFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18053b;

    public /* synthetic */ h(Object obj, int i12) {
        this.f18052a = i12;
        this.f18053b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18052a) {
            case 0:
                l.O0((l) this.f18053b);
                break;
            case 1:
                ((ImConversationDetailContainerFragment.e) this.f18053b).f38801a.T2(true);
                break;
            case 2:
                j51.a.a((Application) this.f18053b);
                break;
            default:
                tw0.a.b((tw0.a) this.f18053b);
                break;
        }
    }
}
