package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f1325a = Math.cos(Math.toRadians(45.0d));

    public static float a(float f12, float f13, boolean z12) {
        if (!z12) {
            return f12;
        }
        return (float) (((1.0d - f1325a) * ((double) f13)) + ((double) f12));
    }

    public static float b(float f12, float f13, boolean z12) {
        if (!z12) {
            return f12 * 1.5f;
        }
        return (float) (((1.0d - f1325a) * ((double) f13)) + ((double) (f12 * 1.5f)));
    }
}
