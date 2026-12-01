package com.alibaba.felin.core.horizon;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.aliexpress.app.d;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SimpleHorizontalFlowLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11777g;
    Hashtable<View, a> map;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11781d;
    }

    public SimpleHorizontalFlowLayout(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f11775e = 5;
        this.f11776f = 8;
        this.f11777g = Integer.MAX_VALUE;
        this.map = new Hashtable<>();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25076q3);
            this.f11775e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 5);
            this.f11776f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 8);
            this.f11777g = typedArrayObtainStyledAttributes.getInteger(1, Integer.MAX_VALUE);
        }
    }

    public int getPosition(int i12, int i13) {
        if (i12 <= 0) {
            return 0;
        }
        int i14 = i13 - 1;
        return getChildAt(i14).getMeasuredWidth() + getPosition(i12 - 1, i14) + this.f11776f;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        int childCount = getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            a aVar = this.map.get(childAt);
            if (aVar != null) {
                childAt.layout(aVar.f11778a, aVar.f11779b, aVar.f11780c, aVar.f11781d);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        super.onMeasure(i12, i13);
        int size = View.MeasureSpec.getSize(i12);
        this.f11771a = 0;
        this.f11772b = 0;
        this.f11773c = 0;
        this.f11774d = 0;
        int childCount = getChildCount();
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            a aVar = new a();
            View childAt = getChildAt(i16);
            int position = getPosition(i16 - i14, i16);
            this.f11771a = position;
            int measuredWidth = childAt.getMeasuredWidth() + position;
            this.f11772b = measuredWidth;
            if (measuredWidth >= size) {
                i15++;
                if (i15 < this.f11777g) {
                    int position2 = getPosition(0, i16);
                    this.f11771a = position2;
                    this.f11772b = childAt.getMeasuredWidth() + position2;
                    if (i16 > 0) {
                        this.f11773c = getChildAt(i16 - 1).getMeasuredHeight() + this.f11775e + this.f11773c;
                    } else {
                        this.f11773c = i13 / 2;
                    }
                }
                i14 = i16;
            }
            if (i15 < this.f11777g) {
                int measuredHeight = childAt.getMeasuredHeight() + this.f11773c;
                this.f11774d = measuredHeight;
                aVar.f11778a = this.f11771a;
                aVar.f11779b = this.f11773c;
                aVar.f11780c = this.f11772b;
                aVar.f11781d = measuredHeight;
                this.map.put(childAt, aVar);
                childAt.setVisibility(0);
            } else {
                childAt.setVisibility(8);
            }
        }
        setMeasuredDimension(size, this.f11774d);
    }

    public void setMaxLines(int i12) {
        this.f11777g = i12;
    }

    public SimpleHorizontalFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleHorizontalFlowLayout(Context context) {
        this(context, null, 0);
    }
}
