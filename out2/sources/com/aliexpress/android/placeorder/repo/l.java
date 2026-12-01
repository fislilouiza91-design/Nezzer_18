package com.aliexpress.android.placeorder.repo;

import android.webkit.ValueCallback;
import com.aliexpress.adc.webview.impl.system.BaseSystemWebview;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;

    public /* synthetic */ l(BaseSystemWebview baseSystemWebview, String str) {
        this.b = baseSystemWebview;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k.c.a((Lambda) this.b, (Exception) this.c);
                break;
            default:
                super/*android.taobao.windvane.webview.WVWebView*/.evaluateJavascript((String) this.c, (ValueCallback) null);
                break;
        }
    }

    public /* synthetic */ l(kv1.l lVar, Exception exc) {
        this.b = (Lambda) lVar;
        this.c = exc;
    }
}
