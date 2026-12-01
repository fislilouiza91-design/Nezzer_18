package com.alibaba.analytics.core.config;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f8892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8893b;

    public a(Context context, boolean z10) {
        this.f8892a = context;
        this.f8893b = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f8892a;
        if (context == null) {
            return;
        }
        try {
            File fileStreamPath = context.getFileStreamPath("3c9b584e65e6c983");
            boolean zExists = fileStreamPath.exists();
            boolean z10 = this.f8893b;
            if (zExists) {
                if (z10) {
                    return;
                }
                fileStreamPath.delete();
            } else if (z10) {
                fileStreamPath.createNewFile();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
