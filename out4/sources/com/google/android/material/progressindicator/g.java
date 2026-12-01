package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.provider.Settings;
import android.util.AndroidRuntimeException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.progressindicator.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<S extends b> extends h {
    public static final a r = new a();
    public i<S> m;
    public final e2.e n;
    public final e2.d o;
    public float p;
    public boolean q;

    public static class a extends e2.c<g> {
    }

    public g(@NonNull Context context, @NonNull b bVar, @NonNull i<S> iVar) {
        super(context, bVar);
        this.q = false;
        setDrawingDelegate(iVar);
        e2.e eVar = new e2.e();
        this.n = eVar;
        eVar.b = 1.0f;
        eVar.c = false;
        eVar.a = Math.sqrt(50.0f);
        eVar.c = false;
        e2.d dVar = new e2.d(this);
        dVar.s = Float.MAX_VALUE;
        this.o = dVar;
        dVar.r = eVar;
        setGrowFraction(1.0f);
    }

    private float getIndicatorFraction() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndicatorFraction(float f) {
        this.p = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            i<S> iVar = this.m;
            float growFraction = getGrowFraction();
            iVar.a.a();
            iVar.a(growFraction, canvas);
            i<S> iVar2 = this.m;
            Paint paint = this.j;
            iVar2.c(canvas, paint);
            this.m.b(canvas, paint, BitmapDescriptorFactory.HUE_RED, getIndicatorFraction(), fj1.a.a(this.b.c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.h
    public final boolean f(boolean z, boolean z2, boolean z3) {
        boolean zF = super.f(z, z2, z3);
        com.google.android.material.progressindicator.a aVar = this.c;
        ContentResolver contentResolver = this.a.getContentResolver();
        aVar.getClass();
        float f = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f == BitmapDescriptorFactory.HUE_RED) {
            this.q = true;
            return zF;
        }
        this.q = false;
        float f2 = 50.0f / f;
        e2.e eVar = this.n;
        eVar.getClass();
        if (f2 <= BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        eVar.a = Math.sqrt(f2);
        eVar.c = false;
        return zF;
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @NonNull
    public i<S> getDrawingDelegate() {
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.m.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.m.e();
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        e2.d dVar = this.o;
        dVar.getClass();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (((e2.b) dVar).f) {
            dVar.b(true);
        }
        setIndicatorFraction(getLevel() / 10000.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        boolean z = this.q;
        e2.d dVar = this.o;
        if (z) {
            dVar.getClass();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
            }
            if (((e2.b) dVar).f) {
                dVar.b(true);
            }
            setIndicatorFraction(i / 10000.0f);
            return true;
        }
        ((e2.b) dVar).b = getIndicatorFraction() * 10000.0f;
        ((e2.b) dVar).c = true;
        float f = i;
        if (((e2.b) dVar).f) {
            dVar.s = f;
            return true;
        }
        if (dVar.r == null) {
            dVar.r = new e2.e(f);
        }
        e2.e eVar = dVar.r;
        double d = f;
        eVar.i = d;
        double d2 = (float) d;
        if (d2 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        float f2 = ((e2.b) dVar).g;
        if (d2 < f2) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(((e2.b) dVar).i * 0.75f);
        eVar.d = dAbs;
        eVar.e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z2 = ((e2.b) dVar).f;
        if (!z2 && !z2) {
            ((e2.b) dVar).f = true;
            if (!((e2.b) dVar).c) {
                ((e2.b) dVar).e.getClass();
                ((e2.b) dVar).b = ((e2.b) dVar).d.getIndicatorFraction() * 10000.0f;
            }
            float f3 = ((e2.b) dVar).b;
            if (f3 > Float.MAX_VALUE || f3 < f2) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            ThreadLocal threadLocal = e2.a.f;
            if (threadLocal.get() == null) {
                threadLocal.set(new e2.a());
            }
            e2.a aVar = (e2.a) threadLocal.get();
            ArrayList arrayList = aVar.b;
            if (arrayList.size() == 0) {
                if (aVar.d == null) {
                    aVar.d = new e2.a.d(aVar.c);
                }
                e2.a.d dVar2 = aVar.d;
                dVar2.b.postFrameCallback(dVar2.c);
            }
            if (!arrayList.contains(dVar)) {
                arrayList.add(dVar);
                return true;
            }
        }
        return true;
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.h, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(@NonNull i<S> iVar) {
        this.m = iVar;
        iVar.b = this;
    }

    public void setLevelByFraction(float f) {
        setLevel((int) (f * 10000.0f));
    }
}
