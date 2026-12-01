package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.Property;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h extends Drawable implements t2.c {
    public static final c l = new c(Float.class, "growFraction");
    public final Context a;
    public final com.google.android.material.progressindicator.b b;
    public ValueAnimator d;
    public ValueAnimator e;
    public ArrayList f;
    public t2.c.a g;
    public boolean h;
    public float i;
    public int k;
    public final Paint j = new Paint();
    public com.google.android.material.progressindicator.a c = new com.google.android.material.progressindicator.a();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            h hVar = h.this;
            ArrayList arrayList = hVar.f;
            if (arrayList == null || hVar.h) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((t2.c.a) it.next()).getClass();
            }
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            h hVar = h.this;
            h.super.setVisible(false, false);
            t2.c.a aVar = hVar.g;
            if (aVar != null) {
                aVar.a(hVar);
            }
            ArrayList arrayList = hVar.f;
            if (arrayList == null || hVar.h) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((t2.c.a) it.next()).a(hVar);
            }
        }
    }

    public static class c extends Property<h, Float> {
        @Override // android.util.Property
        public final Float get(h hVar) {
            return Float.valueOf(hVar.getGrowFraction());
        }

        @Override // android.util.Property
        public final void set(h hVar, Float f) {
            hVar.setGrowFraction(f.floatValue());
        }
    }

    public h(@NonNull Context context, @NonNull com.google.android.material.progressindicator.b bVar) {
        this.a = context;
        this.b = bVar;
        setAlpha(255);
    }

    private void setHideAnimator(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    private void setShowAnimator(@NonNull ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    public final void b(@NonNull t2.c.a aVar) {
        if (this.f == null) {
            this.f = new ArrayList();
        }
        if (this.f.contains(aVar)) {
            return;
        }
        this.f.add(aVar);
    }

    public final boolean c() {
        ValueAnimator valueAnimator = this.e;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public final boolean d() {
        ValueAnimator valueAnimator = this.d;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public final boolean e(boolean z, boolean z2, boolean z3) {
        com.google.android.material.progressindicator.a aVar = this.c;
        ContentResolver contentResolver = this.a.getContentResolver();
        aVar.getClass();
        return f(z, z2, z3 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > BitmapDescriptorFactory.HUE_RED);
    }

    public boolean f(boolean z, boolean z2, boolean z3) {
        ValueAnimator valueAnimator = this.d;
        c cVar = l;
        if (valueAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, cVar, BitmapDescriptorFactory.HUE_RED, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.d.setInterpolator(aj1.a.b);
            setShowAnimator(this.d);
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, cVar, 1.0f, BitmapDescriptorFactory.HUE_RED);
            this.e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.e.setInterpolator(aj1.a.b);
            setHideAnimator(this.e);
        }
        if (isVisible() || z) {
            ValueAnimator valueAnimator2 = z ? this.d : this.e;
            if (!z3) {
                if (valueAnimator2.isRunning()) {
                    valueAnimator2.end();
                } else {
                    boolean z4 = this.h;
                    this.h = true;
                    new ValueAnimator[]{valueAnimator2}[0].end();
                    this.h = z4;
                }
                return super.setVisible(z, false);
            }
            if (!z3 || !valueAnimator2.isRunning()) {
                boolean z5 = !z || super.setVisible(z, false);
                com.google.android.material.progressindicator.b bVar = this.b;
                if (!z ? bVar.f != 0 : bVar.e != 0) {
                    boolean z6 = this.h;
                    this.h = true;
                    new ValueAnimator[]{valueAnimator2}[0].end();
                    this.h = z6;
                    return z5;
                }
                if (z2 || !valueAnimator2.isPaused()) {
                    valueAnimator2.start();
                    return z5;
                }
                valueAnimator2.resume();
                return z5;
            }
        }
        return false;
    }

    public final void g(@NonNull BaseProgressIndicator.d dVar) {
        ArrayList arrayList = this.f;
        if (arrayList == null || !arrayList.contains(dVar)) {
            return;
        }
        this.f.remove(dVar);
        if (this.f.isEmpty()) {
            this.f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.k;
    }

    public float getGrowFraction() {
        com.google.android.material.progressindicator.b bVar = this.b;
        if (bVar.e == 0 && bVar.f == 0) {
            return 1.0f;
        }
        return this.i;
    }

    @NonNull
    public ValueAnimator getHideAnimator() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final boolean isRunning() {
        return d() || c();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.k = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.j.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setGrowFraction(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.i != f) {
            this.i = f;
            invalidateSelf();
        }
    }

    public void setInternalAnimationCallback(@NonNull t2.c.a aVar) {
        this.g = aVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return e(z, z2, true);
    }

    public final void start() {
        f(true, true, false);
    }

    public final void stop() {
        f(false, true, false);
    }
}
