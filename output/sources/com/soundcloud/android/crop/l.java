package com.soundcloud.android.crop;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f48716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48717b;

    public l(Bitmap bitmap, int i12) {
        this.f48716a = bitmap;
        this.f48717b = i12 % 360;
    }

    public final int a() {
        Bitmap bitmap = this.f48716a;
        if (bitmap == null) {
            return 0;
        }
        return (this.f48717b / 90) % 2 != 0 ? bitmap.getWidth() : bitmap.getHeight();
    }

    public final int b() {
        Bitmap bitmap = this.f48716a;
        if (bitmap == null) {
            return 0;
        }
        return (this.f48717b / 90) % 2 != 0 ? bitmap.getHeight() : bitmap.getWidth();
    }
}
