package com.aliexpress.component.ahe.view.widgets;

import android.graphics.Typeface;
import android.view.View;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ProgressContainer.a((ProgressContainer) this.b, (LinkedHashMap) this.c);
                break;
            case 1:
                l60.f.a((View) this.b, (l60.f.b) this.c);
                break;
            default:
                androidx.core.content.res.a.e.a((androidx.core.content.res.a.e) this.b, (Typeface) this.c);
                break;
        }
    }
}
