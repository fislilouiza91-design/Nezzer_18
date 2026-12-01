package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Callable<n<d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f6483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f6484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6485c;

    public h(WeakReference weakReference, Context context, int i10) {
        this.f6483a = weakReference;
        this.f6484b = context;
        this.f6485c = i10;
    }

    @Override // java.util.concurrent.Callable
    public final n<d> call() throws Exception {
        Context context = (Context) this.f6483a.get();
        if (context == null) {
            context = this.f6484b;
        }
        int i10 = this.f6485c;
        try {
            return e.c(context.getResources().openRawResource(i10), e.g(i10, context));
        } catch (Resources.NotFoundException e10) {
            return new n<>((Throwable) e10);
        }
    }
}
