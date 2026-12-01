package com.facebook;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Context context = p.k;
        if (context != null) {
            return context.getCacheDir();
        }
        kotlin.jvm.internal.i.o("applicationContext");
        throw null;
    }
}
