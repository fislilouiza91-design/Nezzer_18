package com.alibaba.aliexpresshd.home.splash;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.aliexpress.adc.webview.impl.uc.BaseUCWebview;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f8468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8469c;

    public /* synthetic */ y(KeyEvent.Callback callback, Object obj, int i10) {
        this.f8467a = i10;
        this.f8468b = callback;
        this.f8469c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8467a) {
            case 0:
                a0.q((MainActivity) this.f8468b, (a0) this.f8469c);
                break;
            case 1:
                dh.f.b((ViewGroup) this.f8468b, (FrameLayout) this.f8469c);
                break;
            default:
                BaseUCWebview.a(this.f8468b, (String) this.f8469c);
                break;
        }
    }
}
