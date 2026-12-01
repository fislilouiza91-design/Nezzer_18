package com.alibaba.aliexpress.res.widget.rounded;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable f10161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable f10162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f10164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f10166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f10174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10175q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10176r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f10177s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f10178t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f10179u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10180v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f10181w;

    public a(Context context, View view, AttributeSet attributeSet) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f10161c = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.f10162d = gradientDrawable2;
        this.f10179u = new float[8];
        this.f10159a = view;
        this.f10160b = context;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable2.setOrientation(orientation);
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25012e3);
            this.f10163e = typedArrayObtainStyledAttributes.getColor(0, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId != 0) {
                int[] intArray = context.getResources().getIntArray(resourceId);
                this.f10164f = intArray;
                this.f10163e = intArray[0];
            } else {
                this.f10164f = new int[]{this.f10163e};
            }
            this.f10165g = typedArrayObtainStyledAttributes.getColor(2, Integer.MAX_VALUE);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 != 0) {
                int[] intArray2 = context.getResources().getIntArray(resourceId2);
                this.f10166h = intArray2;
                this.f10165g = intArray2[0];
            } else {
                this.f10166h = new int[]{this.f10165g};
            }
            this.f10167i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.f10172n = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
            this.f10173o = typedArrayObtainStyledAttributes.getColor(12, 0);
            this.f10174p = typedArrayObtainStyledAttributes.getColor(13, Integer.MAX_VALUE);
            this.f10175q = typedArrayObtainStyledAttributes.getColor(15, Integer.MAX_VALUE);
            this.f10176r = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.f10177s = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.f10168j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.f10169k = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.f10170l = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f10171m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.f10178t = typedArrayObtainStyledAttributes.getBoolean(10, true);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public final void a(int i12) {
        this.f10163e = i12;
        this.f10164f = new int[]{i12};
        b();
    }

    public final void b() {
        int i12 = this.f10175q;
        int i13 = this.f10174p;
        int i14 = this.f10165g;
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z12 = this.f10178t;
        View view = this.f10159a;
        GradientDrawable gradientDrawable = this.f10161c;
        if (z12) {
            h(gradientDrawable, this.f10164f, this.f10173o);
            view.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i14, i14, i14, this.f10163e}), gradientDrawable, null));
        } else {
            h(gradientDrawable, this.f10164f, this.f10173o);
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            if (i14 != Integer.MAX_VALUE || i13 != Integer.MAX_VALUE) {
                GradientDrawable gradientDrawable2 = this.f10162d;
                int[] iArr = i14 == Integer.MAX_VALUE ? this.f10164f : this.f10166h;
                if (i13 == Integer.MAX_VALUE) {
                    i13 = this.f10173o;
                }
                h(gradientDrawable2, iArr, i13);
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
            }
            view.setBackground(stateListDrawable);
        }
        if (!(view instanceof TextView) || i12 == Integer.MAX_VALUE) {
            return;
        }
        ((TextView) view).setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{R.attr.state_pressed}}, new int[]{((TextView) view).getTextColors().getDefaultColor(), i12}));
    }

    public final void c(float f12) {
        this.f10167i = (int) ((f12 * this.f10160b.getResources().getDisplayMetrics().density) + 0.5f);
        b();
    }

    public final void d(float f12) {
        this.f10170l = f12;
        b();
    }

    public final void e(float f12) {
        this.f10171m = f12;
        b();
    }

    public final void f(float f12) {
        this.f10168j = f12;
        b();
    }

    public final void g(float f12) {
        this.f10169k = f12;
        b();
    }

    public final void h(GradientDrawable gradientDrawable, int[] iArr, int i12) {
        if (gradientDrawable == null || iArr == null) {
            return;
        }
        if (iArr.length < 2) {
            gradientDrawable.setColor(iArr[0]);
        } else {
            gradientDrawable.setColors(iArr);
        }
        float f12 = this.f10168j;
        if (f12 > 0.0f || this.f10169k > 0.0f || this.f10171m > 0.0f || this.f10170l > 0.0f) {
            float[] fArr = this.f10179u;
            fArr[0] = f12;
            fArr[1] = f12;
            float f13 = this.f10169k;
            fArr[2] = f13;
            fArr[3] = f13;
            float f14 = this.f10171m;
            fArr[4] = f14;
            fArr[5] = f14;
            float f15 = this.f10170l;
            fArr[6] = f15;
            fArr[7] = f15;
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(this.f10167i);
        }
        int i13 = this.f10180v;
        if (i13 != 0) {
            gradientDrawable.setStroke(this.f10172n, i12, this.f10181w, i13);
        } else {
            gradientDrawable.setStroke(this.f10172n, i12);
        }
    }
}
