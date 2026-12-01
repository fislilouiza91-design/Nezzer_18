package com.google.android.play.core.splitinstall.internal;

import android.content.Context;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements com.google.android.play.core.splitinstall.y {
    public final Context a;
    public final wj1.f b;
    public final l c;
    public final ThreadPoolExecutor d;

    public i(Context context, ThreadPoolExecutor threadPoolExecutor, l lVar, wj1.f fVar) {
        this.a = context;
        this.b = fVar;
        this.c = lVar;
        this.d = threadPoolExecutor;
    }

    @Override // com.google.android.play.core.splitinstall.y
    public final void a(List list, com.google.android.play.core.splitinstall.w wVar) {
        if (wj1.a.e.get() == null) {
            throw new IllegalStateException("Ingestion should only be called in SplitCompat mode.");
        }
        this.d.execute(new h(this, list, wVar));
    }
}
