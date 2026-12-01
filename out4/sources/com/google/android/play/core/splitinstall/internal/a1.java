package com.google.android.play.core.splitinstall.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a1 implements Runnable {

    @Nullable
    public final xi1.h a;

    public a1() {
        this.a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            xi1.h hVar = this.a;
            if (hVar != null) {
                hVar.c(e);
            }
        }
    }

    public a1(@Nullable xi1.h hVar) {
        this.a = hVar;
    }
}
