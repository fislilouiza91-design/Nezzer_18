package com.aliexpress.android.placeorder.repo;

import com.aliexpress.adc.webview.impl.system.BaseSystemWebview;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24227a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f24229c;

    public /* synthetic */ l(BaseSystemWebview baseSystemWebview, String str) {
        this.f24228b = baseSystemWebview;
        this.f24229c = str;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24227a) {
            case 0:
                k.c.a((Lambda) this.f24228b, (Exception) this.f24229c);
                break;
            default:
                super/*android.taobao.windvane.webview.WVWebView*/.evaluateJavascript((String) this.f24229c, null);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l(kv1.l lVar, Exception exc) {
        this.f24228b = (Lambda) lVar;
        this.f24229c = exc;
    }
}
