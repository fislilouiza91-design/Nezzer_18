package com.uc.webview.internal.stats;

import android.text.TextUtils;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements ValueCallback {
    public final /* synthetic */ ValueCallback a;
    public final /* synthetic */ e b;
    public final /* synthetic */ boolean c;

    public d(ValueCallback valueCallback, c cVar, boolean z) {
        this.a = valueCallback;
        this.b = cVar;
        this.c = z;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        if (TextUtils.isEmpty(str)) {
            j.a(this.a, str);
            return;
        }
        h hVar = new h("cmfss", this.b);
        hVar.h = this.c;
        hVar.i = new f(str);
        hVar.a(0L);
    }
}
