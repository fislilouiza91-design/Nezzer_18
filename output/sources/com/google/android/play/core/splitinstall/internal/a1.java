package com.google.android.play.core.splitinstall.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final xi1.h f46230a;

    public a1() {
        this.f46230a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e12) {
            xi1.h hVar = this.f46230a;
            if (hVar != null) {
                hVar.c(e12);
            }
        }
    }

    public a1(@Nullable xi1.h hVar) {
        this.f46230a = hVar;
    }
}
