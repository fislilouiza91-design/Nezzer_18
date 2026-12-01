package com.aliexpress.module.placeorder.biz.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.fragment.app.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoundedTextView f34459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable f34461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GradientDrawable f34462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f34464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f34466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f34469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f34470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f34471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f34472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f34473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f34474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f34475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f34476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f34477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f34478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float[] f34479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f34480v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f34481w;

    public d(RoundedTextView roundedTextView, Context context, AttributeSet attributeSet) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f34461c = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.f34462d = gradientDrawable2;
        this.f34479u = new float[8];
        this.f34459a = roundedTextView;
        this.f34460b = context;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        gradientDrawable.setOrientation(orientation);
        gradientDrawable2.setOrientation(orientation);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1811633679")) {
            iSurgeon.surgeon$dispatch("-1811633679", new Object[]{this, context, attributeSet});
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25012e3);
            this.f34463e = typedArrayObtainStyledAttributes.getColor(0, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId != 0) {
                int[] intArray = context.getResources().getIntArray(resourceId);
                this.f34464f = intArray;
                this.f34463e = intArray[0];
            } else {
                this.f34464f = new int[]{this.f34463e};
            }
            this.f34465g = typedArrayObtainStyledAttributes.getColor(2, Integer.MAX_VALUE);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId2 != 0) {
                int[] intArray2 = context.getResources().getIntArray(resourceId2);
                this.f34466h = intArray2;
                this.f34465g = intArray2[0];
            } else {
                this.f34466h = new int[]{this.f34465g};
            }
            this.f34467i = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            this.f34472n = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
            this.f34473o = typedArrayObtainStyledAttributes.getColor(12, 0);
            this.f34474p = typedArrayObtainStyledAttributes.getColor(13, Integer.MAX_VALUE);
            this.f34475q = typedArrayObtainStyledAttributes.getColor(15, Integer.MAX_VALUE);
            this.f34476r = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.f34477s = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.f34468j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.f34469k = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
            this.f34470l = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f34471m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.f34478t = typedArrayObtainStyledAttributes.getBoolean(10, true);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public final int a(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "938406942") ? ((Integer) iSurgeon.surgeon$dispatch("938406942", new Object[]{this, Float.valueOf(f12)})).intValue() : (int) ((f12 * this.f34460b.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1173870443") ? ((Boolean) iSurgeon.surgeon$dispatch("-1173870443", new Object[]{this})).booleanValue() : this.f34476r;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1802004614") ? ((Boolean) iSurgeon.surgeon$dispatch("-1802004614", new Object[]{this})).booleanValue() : this.f34477s;
    }

    public final void d(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284031855")) {
            iSurgeon.surgeon$dispatch("1284031855", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f34463e = i12;
        this.f34464f = new int[]{i12};
        e();
    }

    public final void e() {
        int i12 = this.f34475q;
        int i13 = this.f34474p;
        int i14 = this.f34465g;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1500286563")) {
            iSurgeon.surgeon$dispatch("-1500286563", new Object[]{this});
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z12 = this.f34478t;
        RoundedTextView roundedTextView = this.f34459a;
        GradientDrawable gradientDrawable = this.f34461c;
        if (z12) {
            h(gradientDrawable, this.f34464f, this.f34473o);
            int i15 = this.f34463e;
            ISurgeon iSurgeon2 = $surgeonFlag;
            roundedTextView.setBackground(new RippleDrawable(InstrumentAPI.support(iSurgeon2, "-1296151609") ? (ColorStateList) iSurgeon2.surgeon$dispatch("-1296151609", new Object[]{this, Integer.valueOf(i15), Integer.valueOf(i14)}) : new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i14, i14, i14, i15}), gradientDrawable, null));
        } else {
            h(gradientDrawable, this.f34464f, this.f34473o);
            stateListDrawable.addState(new int[]{-16842919}, gradientDrawable);
            if (i14 != Integer.MAX_VALUE || i13 != Integer.MAX_VALUE) {
                GradientDrawable gradientDrawable2 = this.f34462d;
                int[] iArr = i14 == Integer.MAX_VALUE ? this.f34464f : this.f34466h;
                if (i13 == Integer.MAX_VALUE) {
                    i13 = this.f34473o;
                }
                h(gradientDrawable2, iArr, i13);
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
            }
            roundedTextView.setBackground(stateListDrawable);
        }
        if (!g0.b(roundedTextView) || i12 == Integer.MAX_VALUE) {
            return;
        }
        roundedTextView.setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{R.attr.state_pressed}}, new int[]{roundedTextView.getTextColors().getDefaultColor(), i12}));
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635913353")) {
            iSurgeon.surgeon$dispatch("1635913353", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34467i = a(i12);
            e();
        }
    }

    public final void g(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-113549265")) {
            iSurgeon.surgeon$dispatch("-113549265", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            this.f34480v = i12;
            this.f34481w = i13;
        }
    }

    public final void h(GradientDrawable gradientDrawable, int[] iArr, int i12) {
        int i13 = this.f34470l;
        int i14 = this.f34471m;
        int i15 = this.f34469k;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562289150")) {
            iSurgeon.surgeon$dispatch("562289150", new Object[]{this, gradientDrawable, iArr, Integer.valueOf(i12)});
            return;
        }
        if (iArr.length < 2) {
            gradientDrawable.setColor(iArr[0]);
        } else {
            gradientDrawable.setColors(iArr);
        }
        int i16 = this.f34468j;
        if (i16 > 0 || i15 > 0 || i14 > 0 || i13 > 0) {
            float f12 = i16;
            float[] fArr = this.f34479u;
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
            gradientDrawable.setCornerRadius(this.f34467i);
        }
        int i17 = this.f34480v;
        if (i17 != 0) {
            gradientDrawable.setStroke(this.f34472n, i12, this.f34481w, i17);
        } else {
            gradientDrawable.setStroke(this.f34472n, i12);
        }
    }

    public final void i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "696878501")) {
            iSurgeon.surgeon$dispatch("696878501", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34473o = i12;
            e();
        }
    }

    public final void j(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335587003")) {
            iSurgeon.surgeon$dispatch("-1335587003", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f34472n = a(f12);
            e();
        }
    }
}
