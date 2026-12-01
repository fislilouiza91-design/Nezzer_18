package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.braintreepayments.api.d1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class CircularRevealHelper {
    public final ViewGroup a;

    @NonNull
    public final View b;

    @NonNull
    public final Paint c;

    @Nullable
    public b.d d;

    @Nullable
    public Drawable e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Strategy {
    }

    public interface a {
        void actualDraw(Canvas canvas);

        boolean actualIsOpaque();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CircularRevealHelper(a aVar) {
        this.a = (ViewGroup) aVar;
        View view = (View) aVar;
        this.b = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.ViewGroup, com.google.android.material.circularreveal.CircularRevealHelper$a] */
    public final void a(@NonNull Canvas canvas) {
        Canvas canvas2;
        b.d dVar = this.d;
        boolean z = dVar == null || dVar.c == Float.MAX_VALUE;
        Paint paint = this.c;
        ?? r1 = this.a;
        View view = this.b;
        if (z) {
            r1.actualDraw(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            r1.actualDraw(canvas);
            if (Color.alpha(paint.getColor()) != 0) {
                canvas2 = canvas;
                canvas2.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, view.getWidth(), view.getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = this.e;
        if (drawable == null || this.d == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.d.a - (bounds.width() / 2.0f);
        float fHeight = this.d.b - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        this.e.draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    @Nullable
    public final b.d b() {
        b.d dVar = this.d;
        if (dVar == null) {
            return null;
        }
        b.d dVar2 = new b.d(dVar);
        if (dVar2.c == Float.MAX_VALUE) {
            float f = dVar2.a;
            float f2 = dVar2.b;
            View view = this.b;
            dVar2.c = d1.a(f, f2, view.getWidth(), view.getHeight());
        }
        return dVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup, com.google.android.material.circularreveal.CircularRevealHelper$a] */
    public final boolean c() {
        if (this.a.actualIsOpaque()) {
            b.d dVar = this.d;
            if (dVar == null || dVar.c == Float.MAX_VALUE) {
                return true;
            }
        }
        return false;
    }

    public final void d(@Nullable Drawable drawable) {
        this.e = drawable;
        this.b.invalidate();
    }

    public final void e(@ColorInt int i) {
        this.c.setColor(i);
        this.b.invalidate();
    }

    public final void f(@Nullable b.d dVar) {
        View view = this.b;
        if (dVar == null) {
            this.d = null;
        } else {
            b.d dVar2 = this.d;
            if (dVar2 == null) {
                this.d = new b.d(dVar);
            } else {
                float f = dVar.a;
                float f2 = dVar.b;
                float f3 = dVar.c;
                dVar2.a = f;
                dVar2.b = f2;
                dVar2.c = f3;
            }
            if (dVar.c + 1.0E-4f >= d1.a(dVar.a, dVar.b, view.getWidth(), view.getHeight())) {
                this.d.c = Float.MAX_VALUE;
            }
        }
        view.invalidate();
    }
}
