package com.airbnb.lottie;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Callable<n<d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f8581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8583c;

    public f(Context context, String str, String str2) {
        this.f8581a = context;
        this.f8582b = str;
        this.f8583c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final n<d> call() throws Exception {
        return b7.b.b(this.f8581a, this.f8582b, this.f8583c);
    }
}
