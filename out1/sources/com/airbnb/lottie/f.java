package com.airbnb.lottie;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f implements Callable<n<d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f6477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6479c;

    public f(Context context, String str, String str2) {
        this.f6477a = context;
        this.f6478b = str;
        this.f6479c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final n<d> call() throws Exception {
        return b7.b.b(this.f6477a, this.f6478b, this.f6479c);
    }
}
