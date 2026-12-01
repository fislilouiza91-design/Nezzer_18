package com.aliexpress.module.feedback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.Hashtable;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DetailHorizontalFlowLayout extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30461e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30462f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30463g;
    Hashtable<View, a> map;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30467d;
    }

    public DetailHorizontalFlowLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f30461e = 5;
        this.f30462f = 8;
        this.f30463g = Integer.MAX_VALUE;
        this.map = new Hashtable<>();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.f25087t0);
            this.f30461e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 5);
            this.f30462f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 8);
            this.f30463g = typedArrayObtainStyledAttributes.getInteger(1, Integer.MAX_VALUE);
        }
    }

    public int getPosition(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508584197")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1508584197", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        if (i12 <= 0) {
            return 0;
        }
        int i14 = i13 - 1;
        return getChildAt(i14).getMeasuredWidth() + getPosition(i12 - 1, i14) + this.f30462f;
    }

    public int getPositionRTL(int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671224642")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1671224642", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).intValue();
        }
        if (i12 <= 0) {
            return i14;
        }
        int i15 = i13 - 1;
        return (getPositionRTL(i12 - 1, i15, i14) - getChildAt(i15).getMeasuredWidth()) - this.f30462f;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539763238")) {
            iSurgeon.surgeon$dispatch("-539763238", new Object[]{this, Boolean.valueOf(z12), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            a aVar = this.map.get(childAt);
            if (aVar != null) {
                childAt.layout(aVar.f30464a, aVar.f30465b, aVar.f30466c, aVar.f30467d);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025029544")) {
            iSurgeon.surgeon$dispatch("1025029544", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onMeasure(i12, i13);
        int size = View.MeasureSpec.getSize(i12);
        this.f30457a = 0;
        this.f30458b = 0;
        this.f30459c = 0;
        this.f30460d = 0;
        int childCount = getChildCount();
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "1507165771") ? ((Boolean) iSurgeon2.surgeon$dispatch("1507165771", new Object[]{this})).booleanValue() : TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
            int i14 = this.f30461e;
            if (zBooleanValue) {
                int i15 = 0;
                int i16 = 0;
                for (int i17 = 0; i17 < childCount; i17++) {
                    a aVar = new a();
                    View childAt = getChildAt(i17);
                    int positionRTL = getPositionRTL(i17 - i15, i17, size);
                    this.f30458b = positionRTL;
                    int measuredWidth = positionRTL - childAt.getMeasuredWidth();
                    this.f30457a = measuredWidth;
                    if (measuredWidth <= 0) {
                        i16++;
                        if (i16 < this.f30463g) {
                            int positionRTL2 = getPositionRTL(0, i17, size);
                            this.f30458b = positionRTL2;
                            this.f30457a = positionRTL2 - childAt.getMeasuredWidth();
                            if (i17 > 0) {
                                this.f30459c = getChildAt(i17 - 1).getMeasuredHeight() + i14 + this.f30459c;
                            } else {
                                this.f30459c = i13 / 2;
                            }
                        }
                        i15 = i17;
                    }
                    if (i16 < this.f30463g) {
                        int measuredHeight = this.f30459c + childAt.getMeasuredHeight();
                        this.f30460d = measuredHeight;
                        aVar.f30464a = this.f30457a;
                        aVar.f30465b = this.f30459c;
                        aVar.f30466c = this.f30458b;
                        aVar.f30467d = measuredHeight;
                        this.map.put(childAt, aVar);
                        childAt.setVisibility(0);
                    } else {
                        childAt.setVisibility(8);
                    }
                }
            } else {
                int i18 = 0;
                int i19 = 0;
                for (int i22 = 0; i22 < childCount; i22++) {
                    a aVar2 = new a();
                    View childAt2 = getChildAt(i22);
                    int position = getPosition(i22 - i18, i22);
                    this.f30457a = position;
                    int measuredWidth2 = position + childAt2.getMeasuredWidth();
                    this.f30458b = measuredWidth2;
                    if (measuredWidth2 >= size) {
                        i19++;
                        if (i19 < this.f30463g) {
                            int position2 = getPosition(0, i22);
                            this.f30457a = position2;
                            this.f30458b = position2 + childAt2.getMeasuredWidth();
                            if (i22 > 0) {
                                this.f30459c = getChildAt(i22 - 1).getMeasuredHeight() + i14 + this.f30459c;
                            } else {
                                this.f30459c = i13 / 2;
                            }
                        }
                        i18 = i22;
                    }
                    if (i19 < this.f30463g) {
                        int measuredHeight2 = this.f30459c + childAt2.getMeasuredHeight();
                        this.f30460d = measuredHeight2;
                        aVar2.f30464a = this.f30457a;
                        aVar2.f30465b = this.f30459c;
                        aVar2.f30466c = this.f30458b;
                        aVar2.f30467d = measuredHeight2;
                        this.map.put(childAt2, aVar2);
                        childAt2.setVisibility(0);
                    } else {
                        childAt2.setVisibility(8);
                    }
                }
            }
        } catch (Throwable th2) {
            l.d("DetailHorizontalFlowLayout", th2, new Object[0]);
        }
        setMeasuredDimension(size, this.f30460d);
    }

    public void setMaxLines(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535685689")) {
            iSurgeon.surgeon$dispatch("535685689", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f30463g = i12;
        }
    }

    public DetailHorizontalFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DetailHorizontalFlowLayout(Context context) {
        this(context, null, 0);
    }
}
