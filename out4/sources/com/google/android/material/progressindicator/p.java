package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends j<ObjectAnimator> {
    public static final int[] l = {533, 567, 850, 750};
    public static final int[] m = {1267, 1000, 333, 0};
    public static final a n = new a(Float.class, "animationFraction");
    public ObjectAnimator d;
    public final Interpolator[] e;
    public final LinearProgressIndicatorSpec f;
    public int g;
    public boolean h;
    public float i;
    public boolean j;
    public BaseProgressIndicator.c k;

    public static class a extends Property<p, Float> {
        @Override // android.util.Property
        public final Float get(p pVar) {
            return Float.valueOf(pVar.i);
        }

        @Override // android.util.Property
        public final void set(p pVar, Float f) {
            p pVar2 = pVar;
            float fFloatValue = f.floatValue();
            pVar2.i = fFloatValue;
            int i = (int) (fFloatValue * 1800.0f);
            for (int i2 = 0; i2 < 4; i2++) {
                pVar2.b[i2] = Math.max(BitmapDescriptorFactory.HUE_RED, Math.min(1.0f, pVar2.e[i2].getInterpolation((i - p.m[i2]) / p.l[i2])));
            }
            if (pVar2.h) {
                Arrays.fill(pVar2.c, fj1.a.a(pVar2.f.c[pVar2.g], pVar2.a.getAlpha()));
                pVar2.h = false;
            }
            pVar2.a.invalidateSelf();
        }
    }

    public p(@NonNull Context context, @NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.g = 0;
        this.k = null;
        this.f = linearProgressIndicatorSpec;
        this.e = new Interpolator[]{AnimationUtils.loadInterpolator(context, 2130837518), AnimationUtils.loadInterpolator(context, 2130837519), AnimationUtils.loadInterpolator(context, 2130837520), AnimationUtils.loadInterpolator(context, 2130837521)};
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
        this.g = 0;
        int iA = fj1.a.a(this.f.c[0], this.a.getAlpha());
        int[] iArr = this.c;
        iArr[0] = iA;
        iArr[1] = iA;
    }

    @Override // com.google.android.material.progressindicator.j
    public final void c(@NonNull BaseProgressIndicator.c cVar) {
        this.k = cVar;
    }

    @Override // com.google.android.material.progressindicator.j
    public final void d() {
        if (!this.a.isVisible()) {
            a();
        } else {
            this.j = true;
            this.d.setRepeatCount(0);
        }
    }

    @Override // com.google.android.material.progressindicator.j
    public final void e() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, n, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new o(this));
        }
        this.g = 0;
        int iA = fj1.a.a(this.f.c[0], this.a.getAlpha());
        int[] iArr = this.c;
        iArr[0] = iA;
        iArr[1] = iA;
        this.d.start();
    }

    @Override // com.google.android.material.progressindicator.j
    public final void f() {
        this.k = null;
    }
}
