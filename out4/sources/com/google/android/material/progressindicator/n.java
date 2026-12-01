package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends j<ObjectAnimator> {
    public static final a j = new a(Float.class, "animationFraction");
    public ObjectAnimator d;
    public final h2.b e;
    public final LinearProgressIndicatorSpec f;
    public int g;
    public boolean h;
    public float i;

    public static class a extends Property<n, Float> {
        @Override // android.util.Property
        public final Float get(n nVar) {
            return Float.valueOf(nVar.i);
        }

        @Override // android.util.Property
        public final void set(n nVar, Float f) {
            n nVar2 = nVar;
            float fFloatValue = f.floatValue();
            nVar2.i = fFloatValue;
            float[] fArr = nVar2.b;
            fArr[0] = 0.0f;
            float f2 = ((int) (fFloatValue * 333.0f)) / 667;
            h2.b bVar = nVar2.e;
            float interpolation = bVar.getInterpolation(f2);
            fArr[2] = interpolation;
            fArr[1] = interpolation;
            float interpolation2 = bVar.getInterpolation(f2 + 0.49925038f);
            fArr[4] = interpolation2;
            fArr[3] = interpolation2;
            fArr[5] = 1.0f;
            if (nVar2.h && interpolation2 < 1.0f) {
                int[] iArr = nVar2.c;
                iArr[2] = iArr[1];
                iArr[1] = iArr[0];
                iArr[0] = fj1.a.a(nVar2.f.c[nVar2.g], nVar2.a.getAlpha());
                nVar2.h = false;
            }
            nVar2.a.invalidateSelf();
        }
    }

    public n(@NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.g = 1;
        this.f = linearProgressIndicatorSpec;
        this.e = new h2.b();
    }

    @Override // com.google.android.material.progressindicator.j
    public final void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.j
    public final void b() {
        this.h = true;
        this.g = 1;
        Arrays.fill(this.c, fj1.a.a(this.f.c[0], this.a.getAlpha()));
    }

    @Override // com.google.android.material.progressindicator.j
    public final void d() {
    }

    @Override // com.google.android.material.progressindicator.j
    public final void e() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, j, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new m(this));
        }
        this.h = true;
        this.g = 1;
        Arrays.fill(this.c, fj1.a.a(this.f.c[0], this.a.getAlpha()));
        this.d.start();
    }

    @Override // com.google.android.material.progressindicator.j
    public final void f() {
    }

    @Override // com.google.android.material.progressindicator.j
    public final void c(@Nullable BaseProgressIndicator.c cVar) {
    }
}
