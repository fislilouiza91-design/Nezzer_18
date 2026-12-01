package h2;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f54316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f54317b;

    public d(float[] fArr) {
        this.f54316a = fArr;
        this.f54317b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f12) {
        if (f12 >= 1.0f) {
            return 1.0f;
        }
        if (f12 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f54316a;
        int iMin = Math.min((int) ((fArr.length - 1) * f12), fArr.length - 2);
        float f13 = this.f54317b;
        float f14 = (f12 - (iMin * f13)) / f13;
        float f15 = fArr[iMin];
        return androidx.appcompat.graphics.drawable.a.a(fArr[iMin + 1], f15, f14, f15);
    }
}
