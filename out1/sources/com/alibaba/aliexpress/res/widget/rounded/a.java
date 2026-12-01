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
import androidx.appcompat.widget.ActivityChooserView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f8052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable f8054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable f8055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f8057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f8059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8064m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8069r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f8070s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f8071t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f8072u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8073v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8074w;

    public a(Context context, View view, AttributeSet attributeSet) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f8054c = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.f8055d = gradientDrawable2;
        this.f8072u = new float[8];
        this.f8052a = view;
        this.f8053b = context;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable2.setOrientation(orientation);
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.e3);
            this.f8056e = typedArrayObtainStyledAttributes.getColor(0, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId != 0) {
                int[] intArray = context.getResources().getIntArray(resourceId);
                this.f8057f = intArray;
                this.f8056e = intArray[0];
            } else {
                this.f8057f = new int[]{this.f8056e};
            }
            this.f8058g = typedArrayObtainStyledAttributes.getColor(2, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 != 0) {
                int[] intArray2 = context.getResources().getIntArray(resourceId2);
                this.f8059h = intArray2;
                this.f8058g = intArray2[0];
            } else {
                this.f8059h = new int[]{this.f8058g};
            }
            this.f8060i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.f8065n = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
            this.f8066o = typedArrayObtainStyledAttributes.getColor(12, 0);
            this.f8067p = typedArrayObtainStyledAttributes.getColor(13, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            this.f8068q = typedArrayObtainStyledAttributes.getColor(15, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
            this.f8069r = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.f8070s = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.f8061j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.f8062k = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.f8063l = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f8064m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.f8071t = typedArrayObtainStyledAttributes.getBoolean(10, true);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final void a(int i10) {
        this.f8056e = i10;
        this.f8057f = new int[]{i10};
        b();
    }

    public final void b() {
        int i10 = this.f8068q;
        int i11 = this.f8067p;
        int i12 = this.f8058g;
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z10 = this.f8071t;
        View view = this.f8052a;
        GradientDrawable gradientDrawable = this.f8054c;
        if (z10) {
            h(gradientDrawable, this.f8057f, this.f8066o);
            view.setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i12, i12, i12, this.f8056e}), gradientDrawable, null));
        } else {
            h(gradientDrawable, this.f8057f, this.f8066o);
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            if (i12 != Integer.MAX_VALUE || i11 != Integer.MAX_VALUE) {
                GradientDrawable gradientDrawable2 = this.f8055d;
                int[] iArr = i12 == Integer.MAX_VALUE ? this.f8057f : this.f8059h;
                if (i11 == Integer.MAX_VALUE) {
                    i11 = this.f8066o;
                }
                h(gradientDrawable2, iArr, i11);
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
            }
            view.setBackground(stateListDrawable);
        }
        if (!(view instanceof TextView) || i10 == Integer.MAX_VALUE) {
            return;
        }
        ((TextView) view).setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{R.attr.state_pressed}}, new int[]{((TextView) view).getTextColors().getDefaultColor(), i10}));
    }

    public final void c(float f10) {
        this.f8060i = (int) ((f10 * this.f8053b.getResources().getDisplayMetrics().density) + 0.5f);
        b();
    }

    public final void d(float f10) {
        this.f8063l = f10;
        b();
    }

    public final void e(float f10) {
        this.f8064m = f10;
        b();
    }

    public final void f(float f10) {
        this.f8061j = f10;
        b();
    }

    public final void g(float f10) {
        this.f8062k = f10;
        b();
    }

    public final void h(GradientDrawable gradientDrawable, int[] iArr, int i10) {
        if (gradientDrawable == null || iArr == null) {
            return;
        }
        if (iArr.length < 2) {
            gradientDrawable.setColor(iArr[0]);
        } else {
            gradientDrawable.setColors(iArr);
        }
        float f10 = this.f8061j;
        if (f10 > 0.0f || this.f8062k > 0.0f || this.f8064m > 0.0f || this.f8063l > 0.0f) {
            float[] fArr = this.f8072u;
            fArr[0] = f10;
            fArr[1] = f10;
            float f11 = this.f8062k;
            fArr[2] = f11;
            fArr[3] = f11;
            float f12 = this.f8064m;
            fArr[4] = f12;
            fArr[5] = f12;
            float f13 = this.f8063l;
            fArr[6] = f13;
            fArr[7] = f13;
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(this.f8060i);
        }
        int i11 = this.f8073v;
        if (i11 != 0) {
            gradientDrawable.setStroke(this.f8065n, i10, this.f8074w, i11);
        } else {
            gradientDrawable.setStroke(this.f8065n, i10);
        }
    }
}
