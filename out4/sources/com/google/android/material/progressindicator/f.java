package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends j<ObjectAnimator> {
    public static final int[] l = {0, 1350, 2700, 4050};
    public static final int[] m = {667, 2017, 3367, 4717};
    public static final int[] n = {1000, 2350, 3700, 5050};
    public static final a o = new a(Float.class, "animationFraction");
    public static final b p = new b(Float.class, "completeEndFraction");
    public ObjectAnimator d;
    public ObjectAnimator e;
    public final h2.b f;
    public final CircularProgressIndicatorSpec g;
    public int h;
    public float i;
    public float j;
    public BaseProgressIndicator.c k;

    public static class a extends Property<f, Float> {
        @Override // android.util.Property
        public final Float get(f fVar) {
            return Float.valueOf(fVar.i);
        }

        @Override // android.util.Property
        public final void set(f fVar, Float f) {
            h2.b bVar;
            f fVar2 = fVar;
            float fFloatValue = f.floatValue();
            fVar2.i = fFloatValue;
            int i = (int) (5400.0f * fFloatValue);
            float f2 = fFloatValue * 1520.0f;
            float[] fArr = fVar2.b;
            fArr[0] = (-20.0f) + f2;
            fArr[1] = f2;
            int i2 = 0;
            while (true) {
                bVar = fVar2.f;
                if (i2 >= 4) {
                    break;
                }
                float f3 = 667;
                fArr[1] = (bVar.getInterpolation((i - f.l[i2]) / f3) * 250.0f) + fArr[1];
                fArr[0] = (bVar.getInterpolation((i - f.m[i2]) / f3) * 250.0f) + fArr[0];
                i2++;
            }
            float f4 = fArr[0];
            float f5 = fArr[1];
            float f6 = ((f5 - f4) * fVar2.j) + f4;
            fArr[0] = f6;
            fArr[0] = f6 / 360.0f;
            fArr[1] = f5 / 360.0f;
            for (int i3 = 0; i3 < 4; i3++) {
                float f7 = (i - f.n[i3]) / 333;
                if (f7 >= BitmapDescriptorFactory.HUE_RED && f7 <= 1.0f) {
                    int i4 = i3 + fVar2.h;
                    CircularProgressIndicatorSpec circularProgressIndicatorSpec = fVar2.g;
                    int[] iArr = circularProgressIndicatorSpec.c;
                    int length = i4 % iArr.length;
                    fVar2.c[0] = aj1.c.a(bVar.getInterpolation(f7), Integer.valueOf(fj1.a.a(iArr[length], fVar2.a.getAlpha())), Integer.valueOf(fj1.a.a(circularProgressIndicatorSpec.c[(length + 1) % iArr.length], fVar2.a.getAlpha()))).intValue();
                    break;
                }
            }
            fVar2.a.invalidateSelf();
        }
    }

    public static class b extends Property<f, Float> {
        @Override // android.util.Property
        public final Float get(f fVar) {
            return Float.valueOf(fVar.j);
        }

        @Override // android.util.Property
        public final void set(f fVar, Float f) {
            fVar.j = f.floatValue();
        }
    }

    public f(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.h = 0;
        this.k = null;
        this.g = circularProgressIndicatorSpec;
        this.f = new h2.b();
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
        this.h = 0;
        this.c[0] = fj1.a.a(this.g.c[0], this.a.getAlpha());
        this.j = BitmapDescriptorFactory.HUE_RED;
    }

    @Override // com.google.android.material.progressindicator.j
    public final void c(@NonNull BaseProgressIndicator.c cVar) {
        this.k = cVar;
    }

    @Override // com.google.android.material.progressindicator.j
    public final void d() {
        if (this.e.isRunning()) {
            return;
        }
        if (this.a.isVisible()) {
            this.e.start();
        } else {
            a();
        }
    }

    @Override // com.google.android.material.progressindicator.j
    public final void e() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, o, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new d(this));
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, p, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.e.setInterpolator(this.f);
            this.e.addListener(new e(this));
        }
        this.h = 0;
        this.c[0] = fj1.a.a(this.g.c[0], this.a.getAlpha());
        this.j = BitmapDescriptorFactory.HUE_RED;
        this.d.start();
    }

    @Override // com.google.android.material.progressindicator.j
    public final void f() {
        this.k = null;
    }
}
