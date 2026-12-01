package com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager;

import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public StackLayoutManager.ScrollOrientation f6034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6043j;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6044a;

        static {
            int[] iArr = new int[StackLayoutManager.ScrollOrientation.values().length];
            f6044a = iArr;
            try {
                iArr[StackLayoutManager.ScrollOrientation.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6044a[StackLayoutManager.ScrollOrientation.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6044a[StackLayoutManager.ScrollOrientation.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6044a[StackLayoutManager.ScrollOrientation.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final void a(StackLayoutManager stackLayoutManager, int i10, float f10, View view, int i11, com.ahe.android.hybridengine.widget.recycler.stacklayoutmanager.a aVar) {
        float fA;
        int iIntValue;
        float fA2;
        int iIntValue2;
        int iIntValue3;
        float f11;
        int iMax;
        int iIntValue4;
        float f12;
        int iMax2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "372519401")) {
            iSurgeon.surgeon$dispatch("372519401", new Object[]{this, stackLayoutManager, Integer.valueOf(i10), Float.valueOf(f10), view, Integer.valueOf(i11), aVar});
            return;
        }
        this.f6041h = stackLayoutManager.getWidth();
        this.f6042i = stackLayoutManager.getHeight();
        this.f6043j = i10;
        View childAt = ((ViewGroup) view).getChildAt(0);
        if (childAt != null) {
            childAt.setClickable(true);
            childAt.setFocusable(true);
        }
        int decoratedMeasuredWidth = childAt == null ? stackLayoutManager.getDecoratedMeasuredWidth(view) : childAt.getMeasuredWidth();
        int decoratedMeasuredHeight = childAt == null ? stackLayoutManager.getDecoratedMeasuredHeight(view) : childAt.getMeasuredHeight();
        boolean z10 = this.f6037d;
        float f13 = this.f6036c;
        StackLayoutManager.ScrollOrientation scrollOrientation = this.f6034a;
        if (!z10) {
            this.f6038e = this.f6041h - decoratedMeasuredWidth;
            this.f6039f = this.f6042i - decoratedMeasuredHeight;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "156380704")) {
                iIntValue4 = ((Integer) iSurgeon2.surgeon$dispatch("156380704", new Object[]{this})).intValue();
            } else {
                int i12 = a.f6044a[scrollOrientation.ordinal()];
                int i13 = this.f6035b;
                if (i12 != 1) {
                    if (i12 == 2) {
                        f12 = this.f6038e;
                        iMax2 = Math.max(0, i13 - 1);
                    } else if (i12 != 3) {
                        f12 = this.f6039f;
                        iMax2 = Math.max(0, i13 - 1);
                    } else {
                        f11 = this.f6039f;
                        iMax = Math.max(0, i13 - 1);
                    }
                    iIntValue4 = (int) (((iMax2 * f13) + f12) / 2.0f);
                } else {
                    f11 = this.f6038e;
                    iMax = Math.max(0, i13 - 1);
                }
                iIntValue4 = (int) ((f11 - (iMax * f13)) / 2.0f);
            }
            this.f6040g = iIntValue4;
            this.f6037d = true;
        }
        if (i11 == 0) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-734103036")) {
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("-734103036", new Object[]{this})).intValue();
            } else {
                int i14 = a.f6044a[scrollOrientation.ordinal()];
                if (i14 == 1) {
                    iIntValue = this.f6040g - (this.f6043j % this.f6041h);
                } else if (i14 != 2) {
                    iIntValue = this.f6038e / 2;
                } else {
                    int i15 = this.f6043j;
                    int i16 = this.f6041h;
                    int i17 = i15 % i16;
                    iIntValue = i17 == 0 ? this.f6040g : (i16 - i17) + this.f6040g;
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1447755376")) {
                iIntValue3 = ((Integer) iSurgeon4.surgeon$dispatch("-1447755376", new Object[]{this})).intValue();
            } else {
                int i18 = a.f6044a[scrollOrientation.ordinal()];
                if (i18 == 3) {
                    iIntValue3 = this.f6040g - (this.f6043j % this.f6042i);
                } else if (i18 != 4) {
                    iIntValue3 = this.f6039f / 2;
                } else {
                    int i19 = this.f6043j;
                    int i20 = this.f6042i;
                    int i21 = i19 % i20;
                    iIntValue3 = i21 == 0 ? this.f6040g : (i20 - i21) + this.f6040g;
                }
            }
        } else {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1696662581")) {
                iIntValue = ((Integer) iSurgeon5.surgeon$dispatch("1696662581", new Object[]{this, Integer.valueOf(i11), Float.valueOf(f10)})).intValue();
            } else {
                int i22 = a.f6044a[scrollOrientation.ordinal()];
                if (i22 == 1) {
                    fA = androidx.appcompat.graphics.drawable.a.a(i11, f10, f13, this.f6040g);
                } else if (i22 != 2) {
                    iIntValue = this.f6038e / 2;
                } else {
                    fA = this.f6040g - ((i11 - f10) * f13);
                }
                iIntValue = (int) fA;
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "921760665")) {
                iIntValue2 = ((Integer) iSurgeon6.surgeon$dispatch("921760665", new Object[]{this, Integer.valueOf(i11), Float.valueOf(f10)})).intValue();
            } else {
                int i23 = a.f6044a[scrollOrientation.ordinal()];
                if (i23 == 3) {
                    fA2 = androidx.appcompat.graphics.drawable.a.a(i11, f10, f13, this.f6040g);
                } else if (i23 != 4) {
                    iIntValue2 = this.f6039f / 2;
                } else {
                    fA2 = this.f6040g - ((i11 - f10) * f13);
                }
                iIntValue2 = (int) fA2;
            }
            iIntValue3 = iIntValue2;
        }
        float fB = aVar.b(f10, i11);
        int i24 = a.f6044a[scrollOrientation.ordinal()];
        if (i24 == 1) {
            iIntValue += (int) (((1.0f - fB) * decoratedMeasuredWidth) / 2.0f);
        } else if (i24 == 2) {
            iIntValue -= (int) (((1.0f - fB) * decoratedMeasuredWidth) / 2.0f);
        } else if (i24 == 3) {
            iIntValue3 += (int) (((1.0f - fB) * decoratedMeasuredWidth) / 2.0f);
        } else if (i24 == 4) {
            iIntValue3 -= (int) (((1.0f - fB) * decoratedMeasuredHeight) / 2.0f);
        }
        int i25 = iIntValue3;
        stackLayoutManager.layoutDecorated(view, iIntValue, i25, iIntValue + decoratedMeasuredWidth, decoratedMeasuredHeight + i25);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412663414")) {
            iSurgeon.surgeon$dispatch("-1412663414", new Object[]{this});
        } else {
            this.f6037d = false;
        }
    }
}
