package com.alibaba.felin.core.progress.horizontal;

import android.animation.Animator;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c extends i implements Animatable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Animator[] f12025i;

    @Override // com.alibaba.felin.core.progress.horizontal.i, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        for (Animator animator : this.f12025i) {
            if (animator.isStarted()) {
                invalidateSelf();
                return;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        for (Animator animator : this.f12025i) {
            if (animator.isRunning()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        for (Animator animator : this.f12025i) {
            if (animator.isStarted()) {
                return;
            }
        }
        for (Animator animator2 : this.f12025i) {
            animator2.start();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        for (Animator animator : this.f12025i) {
            animator.end();
        }
    }
}
