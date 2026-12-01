package oj1;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f64367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f64368b;

    public b(float f12, @NonNull c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f64367a;
            f12 += ((b) cVar).f64368b;
        }
        this.f64367a = cVar;
        this.f64368b = f12;
    }

    @Override // oj1.c
    public final float a(@NonNull RectF rectF) {
        return Math.max(0.0f, this.f64367a.a(rectF) + this.f64368b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f64367a.equals(bVar.f64367a) && this.f64368b == bVar.f64368b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f64367a, Float.valueOf(this.f64368b)});
    }
}
