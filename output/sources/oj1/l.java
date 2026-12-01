package oj1;

import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f64375a;

    public l(@FloatRange(from = 0.0d, to = 1.0d) float f12) {
        this.f64375a = f12;
    }

    @Override // oj1.c
    public final float a(@NonNull RectF rectF) {
        return rectF.height() * this.f64375a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f64375a == ((l) obj).f64375a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f64375a)});
    }
}
