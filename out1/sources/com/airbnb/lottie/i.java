package com.airbnb.lottie;

import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i implements Callable<n<d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f6486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6487b;

    public i(InputStream inputStream, String str) {
        this.f6486a = inputStream;
        this.f6487b = str;
    }

    @Override // java.util.concurrent.Callable
    public final n<d> call() throws Exception {
        return e.c(this.f6486a, this.f6487b);
    }
}
