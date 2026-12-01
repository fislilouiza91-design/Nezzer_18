package com.aliexpress.module.cart.widget;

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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f29698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f29699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable f29700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable f29701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f29703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f29705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29706i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f29707j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f29708k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29709l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f29710m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f29711n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f29713p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f29714q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f29715r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f29716s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f29717t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f29718u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f29719v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f29720w;

    public o(Context context, View view, AttributeSet attributeSet) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f29700c = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.f29701d = gradientDrawable2;
        this.f29718u = new float[8];
        this.f29698a = view;
        this.f29699b = context;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable2.setOrientation(orientation);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594810747")) {
            iSurgeon.surgeon$dispatch("-1594810747", new Object[]{this, context, attributeSet});
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25012e3);
            this.f29702e = typedArrayObtainStyledAttributes.getColor(0, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId != 0) {
                int[] intArray = context.getResources().getIntArray(resourceId);
                this.f29703f = intArray;
                this.f29702e = intArray[0];
            } else {
                this.f29703f = new int[]{this.f29702e};
            }
            this.f29704g = typedArrayObtainStyledAttributes.getColor(2, Integer.MAX_VALUE);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 != 0) {
                int[] intArray2 = context.getResources().getIntArray(resourceId2);
                this.f29705h = intArray2;
                this.f29704g = intArray2[0];
            } else {
                this.f29705h = new int[]{this.f29704g};
            }
            this.f29706i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.f29711n = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
            this.f29712o = typedArrayObtainStyledAttributes.getColor(12, 0);
            this.f29713p = typedArrayObtainStyledAttributes.getColor(13, Integer.MAX_VALUE);
            this.f29714q = typedArrayObtainStyledAttributes.getColor(15, Integer.MAX_VALUE);
            this.f29715r = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.f29716s = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.f29707j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.f29708k = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.f29709l = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f29710m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.f29717t = typedArrayObtainStyledAttributes.getBoolean(10, true);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public final int a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-363383886") ? ((Integer) iSurgeon.surgeon$dispatch("-363383886", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) ((f12 * this.f29699b.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "852077097") ? ((Boolean) iSurgeon.surgeon$dispatch("852077097", new Object[]{this})).booleanValue() : this.f29715r;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "223942926") ? ((Boolean) iSurgeon.surgeon$dispatch("223942926", new Object[]{this})).booleanValue() : this.f29716s;
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336103845")) {
            iSurgeon.surgeon$dispatch("-336103845", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f29702e = i12;
        this.f29703f = new int[]{i12};
        e();
    }

    public final void e() {
        int i12 = this.f29714q;
        int i13 = this.f29713p;
        int i14 = this.f29704g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734624137")) {
            iSurgeon.surgeon$dispatch("1734624137", new Object[]{this});
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z12 = this.f29717t;
        View view = this.f29698a;
        GradientDrawable gradientDrawable = this.f29700c;
        if (z12) {
            h(gradientDrawable, this.f29703f, this.f29712o);
            int i15 = this.f29702e;
            ISurgeon iSurgeon2 = $surgeonFlag;
            view.setBackground(new RippleDrawable(InstrumentAPI.support(iSurgeon2, "753046619") ? (ColorStateList) iSurgeon2.surgeon$dispatch("753046619", new Object[]{this, Integer.valueOf(i15), Integer.valueOf(i14)}) : new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i14, i14, i14, i15}), gradientDrawable, null));
        } else {
            h(gradientDrawable, this.f29703f, this.f29712o);
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            if (i14 != Integer.MAX_VALUE || i13 != Integer.MAX_VALUE) {
                GradientDrawable gradientDrawable2 = this.f29701d;
                int[] iArr = i14 == Integer.MAX_VALUE ? this.f29703f : this.f29705h;
                if (i13 == Integer.MAX_VALUE) {
                    i13 = this.f29712o;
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

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1910577891")) {
            iSurgeon.surgeon$dispatch("-1910577891", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f29706i = a(i12);
            e();
        }
    }

    public final void g(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1790576667")) {
            iSurgeon.surgeon$dispatch("1790576667", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.f29719v = i12;
            this.f29720w = i13;
        }
    }

    public final void h(GradientDrawable gradientDrawable, int[] iArr, int i12) {
        int i13 = this.f29709l;
        int i14 = this.f29710m;
        int i15 = this.f29708k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126433170")) {
            iSurgeon.surgeon$dispatch("126433170", new Object[]{this, gradientDrawable, iArr, Integer.valueOf(i12)});
            return;
        }
        if (iArr.length < 2) {
            gradientDrawable.setColor(iArr[0]);
        } else {
            gradientDrawable.setColors(iArr);
        }
        int i16 = this.f29707j;
        if (i16 > 0 || i15 > 0 || i14 > 0 || i13 > 0) {
            float f12 = i16;
            float[] fArr = this.f29718u;
            fArr[0] = f12;
            fArr[1] = f12;
            float f13 = i15;
            fArr[2] = f13;
            fArr[3] = f13;
            float f14 = i14;
            fArr[4] = f14;
            fArr[5] = f14;
            float f15 = i13;
            fArr[6] = f15;
            fArr[7] = f15;
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(this.f29706i);
        }
        int i17 = this.f29719v;
        if (i17 != 0) {
            gradientDrawable.setStroke(this.f29711n, i12, this.f29720w, i17);
        } else {
            gradientDrawable.setStroke(this.f29711n, i12);
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110261103")) {
            iSurgeon.surgeon$dispatch("-110261103", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f29712o = i12;
            e();
        }
    }

    public final void j(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2142726607")) {
            iSurgeon.surgeon$dispatch("-2142726607", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f29711n = a(f12);
            e();
        }
    }
}
