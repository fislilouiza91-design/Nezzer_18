package com.etao.feimagesearch.detect;

import com.google.android.play.core.splitinstall.internal.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class DetectRegion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f41908a = p.b(12.0f);

    public enum Point {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        CENTER,
        LEFT_TOP,
        LEFT_BOTTOM,
        RIGHT_TOP,
        RIGHT_BOTTOM,
        NULL
    }

    public static float a(float f12, float f13, float f14, float f15) {
        return (float) Math.sqrt(Math.pow(f15 - f13, 2.0d) + Math.pow(f14 - f12, 2.0d));
    }
}
