package com.uc.webview.export;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.uc.webview.internal.setup.d1;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements Runnable {
    public final /* synthetic */ Class a;
    public final /* synthetic */ Class[] b;
    public final /* synthetic */ Object[] c;
    public final /* synthetic */ ValueCallback d;

    public e(Class cls, Class[] clsArr, Object[] objArr, ValueCallback valueCallback) {
        this.a = cls;
        this.b = clsArr;
        this.c = objArr;
        this.d = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Constructor declaredConstructor = this.a.getDeclaredConstructor(this.b);
            declaredConstructor.setAccessible(true);
            Handler handler = new Handler(Looper.getMainLooper());
            d dVar = new d(this, declaredConstructor);
            if (d1.a.b.a(32) && WebView.getCoreType() == 0) {
                throw new RuntimeException("coreType is not valid. init maybe failed.");
            }
            handler.postAtFrontOfQueue(dVar);
        } catch (Throwable th) {
            this.d.onReceiveValue(new Pair(null, th));
        }
    }
}
