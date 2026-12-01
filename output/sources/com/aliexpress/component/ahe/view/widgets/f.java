package com.aliexpress.component.ahe.view.widgets;

import android.graphics.Typeface;
import android.view.View;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25735c;

    public /* synthetic */ f(Object obj, Object obj2, int i12) {
        this.f25733a = i12;
        this.f25734b = obj;
        this.f25735c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25733a) {
            case 0:
                ProgressContainer.a((ProgressContainer) this.f25734b, (LinkedHashMap) this.f25735c);
                break;
            case 1:
                l60.f.a((View) this.f25734b, (l60.f.b) this.f25735c);
                break;
            default:
                ((androidx.core.content.res.a.e) this.f25734b).lambda$callbackSuccessAsync$0((Typeface) this.f25735c);
                break;
        }
    }
}
