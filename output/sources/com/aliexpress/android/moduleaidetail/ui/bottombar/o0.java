package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.content.Context;
import com.aliexpress.module.myae.floors.elitepopup.ANCElitePopupView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class o0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21180b;

    public /* synthetic */ o0(Object obj, int i12) {
        this.f21179a = i12;
        this.f21180b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21179a) {
            case 0:
                q0.a((q0) this.f21180b);
                break;
            case 1:
                ANCElitePopupView.b((ANCElitePopupView) this.f21180b);
                break;
            default:
                rk0.a.a((Context) this.f21180b);
                break;
        }
    }
}
