package com.airbnb.lottie;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements Callable<n<d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f6480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6482c;

    public g(Context context, String str, String str2) {
        this.f6480a = context;
        this.f6481b = str;
        this.f6482c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final n<d> call() throws Exception {
        String str = this.f6481b;
        try {
            boolean zEndsWith = str.endsWith(".zip");
            Context context = this.f6480a;
            String str2 = this.f6482c;
            if (!zEndsWith) {
                return e.c(context.getAssets().open(str), str2);
            }
            ZipInputStream zipInputStream = new ZipInputStream(context.getAssets().open(str));
            try {
                return e.f(zipInputStream, str2);
            } finally {
                d7.i.b(zipInputStream);
            }
        } catch (IOException e10) {
            return new n<>((Throwable) e10);
        }
    }
}
