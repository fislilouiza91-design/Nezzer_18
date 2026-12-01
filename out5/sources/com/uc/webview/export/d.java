package com.uc.webview.export;

import android.util.Pair;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements Runnable {
    public final /* synthetic */ Constructor a;
    public final /* synthetic */ e b;

    public d(e eVar, Constructor constructor) {
        this.b = eVar;
        this.a = constructor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.d.onReceiveValue(new Pair((WebView) this.a.newInstance(this.b.c), null));
        } catch (Throwable th) {
            this.b.d.onReceiveValue(new Pair(null, th));
        }
    }
}
