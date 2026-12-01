package com.google.android.material.timepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class ClockHandView extends View {
    public final ArrayList a;
    public final int b;
    public final float c;
    public final Paint d;
    public final RectF e;

    @Px
    public final int f;
    public float g;
    public boolean h;
    public double i;
    public int j;

    public interface a {
        void a(@FloatRange(from = 0.0d, to = 360.0d) float f);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 2130969818);
    }

    public final void a(@FloatRange(from = 0.0d, to = 360.0d) float f) {
        float f2 = f % 360.0f;
        this.g = f2;
        this.i = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        float fCos = (this.j * ((float) Math.cos(this.i))) + (getWidth() / 2);
        float fSin = (this.j * ((float) Math.sin(this.i))) + height;
        float f3 = this.b;
        this.e.set(fCos - f3, fSin - f3, fCos + f3, fSin + f3);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(f2);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float fCos = (this.j * ((float) Math.cos(this.i))) + f;
        float f2 = height;
        float fSin = (this.j * ((float) Math.sin(this.i))) + f2;
        Paint paint = this.d;
        paint.setStrokeWidth(BitmapDescriptorFactory.HUE_RED);
        int i = this.b;
        canvas.drawCircle(fCos, fSin, i, paint);
        double dSin = Math.sin(this.i);
        double dCos = Math.cos(this.i);
        double d = this.j - i;
        paint.setStrokeWidth(this.f);
        canvas.drawLine(f, f2, width + ((int) (dCos * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f2, this.c, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a(this.g);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked != 0) {
            z = (actionMasked == 1 || actionMasked == 2) ? this.h : false;
            z2 = false;
        } else {
            this.h = false;
            z = false;
            z2 = true;
        }
        boolean z4 = this.h;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z5 = this.g != f;
        if (z2 && z5) {
            z3 = true;
        } else if (z5 || z) {
            a(f);
            z3 = true;
        }
        this.h = z4 | z3;
        return true;
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
        Paint paint = new Paint();
        this.d = paint;
        this.e = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Y, i, 2131952989);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f = resources.getDimensionPixelSize(2131165991);
        this.c = resources.getDimensionPixelSize(2131165989);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        a(BitmapDescriptorFactory.HUE_RED);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.d.s(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
