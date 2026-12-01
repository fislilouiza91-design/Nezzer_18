package com.alibaba.analytics.core.config;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f10999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11000b;

    public a(Context context, boolean z12) {
        this.f10999a = context;
        this.f11000b = z12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f10999a;
        if (context == null) {
            return;
        }
        try {
            File fileStreamPath = context.getFileStreamPath("3c9b584e65e6c983");
            boolean zExists = fileStreamPath.exists();
            boolean z12 = this.f11000b;
            if (zExists) {
                if (z12) {
                    return;
                }
                fileStreamPath.delete();
            } else if (z12) {
                fileStreamPath.createNewFile();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
