package com.google.android.material.progressindicator;

import android.animation.Animator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class j<T extends Animator> {
    public k a;
    public final float[] b;
    public final int[] c;

    public j(int i) {
        this.b = new float[i * 2];
        this.c = new int[i];
    }

    public abstract void a();

    public abstract void b();

    public abstract void c(@NonNull BaseProgressIndicator.c cVar);

    public abstract void d();

    public abstract void e();

    public abstract void f();
}
