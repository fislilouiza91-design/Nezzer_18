package com.alibaba.felin.core.horizon;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.ActivityChooserView;
import com.aliexpress.app.d;
import java.util.Hashtable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SimpleHorizontalFlowLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9668g;
    Hashtable<View, a> map;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9672d;
    }

    public SimpleHorizontalFlowLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f9666e = 5;
        this.f9667f = 8;
        this.f9668g = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.map = new Hashtable<>();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.q3);
            this.f9666e = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 5);
            this.f9667f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 8);
            this.f9668g = typedArrayObtainStyledAttributes.getInteger(1, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
        }
    }

    public int getPosition(int i10, int i11) {
        if (i10 <= 0) {
            return 0;
        }
        int i12 = i11 - 1;
        return getChildAt(i12).getMeasuredWidth() + getPosition(i10 - 1, i12) + this.f9667f;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            a aVar = this.map.get(childAt);
            if (aVar != null) {
                childAt.layout(aVar.f9669a, aVar.f9670b, aVar.f9671c, aVar.f9672d);
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        this.f9662a = 0;
        this.f9663b = 0;
        this.f9664c = 0;
        this.f9665d = 0;
        int childCount = getChildCount();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            a aVar = new a();
            View childAt = getChildAt(i14);
            int position = getPosition(i14 - i12, i14);
            this.f9662a = position;
            int measuredWidth = childAt.getMeasuredWidth() + position;
            this.f9663b = measuredWidth;
            if (measuredWidth >= size) {
                i13++;
                if (i13 < this.f9668g) {
                    int position2 = getPosition(0, i14);
                    this.f9662a = position2;
                    this.f9663b = childAt.getMeasuredWidth() + position2;
                    if (i14 > 0) {
                        this.f9664c = getChildAt(i14 - 1).getMeasuredHeight() + this.f9666e + this.f9664c;
                    } else {
                        this.f9664c = i11 / 2;
                    }
                }
                i12 = i14;
            }
            if (i13 < this.f9668g) {
                int measuredHeight = childAt.getMeasuredHeight() + this.f9664c;
                this.f9665d = measuredHeight;
                aVar.f9669a = this.f9662a;
                aVar.f9670b = this.f9664c;
                aVar.f9671c = this.f9663b;
                aVar.f9672d = measuredHeight;
                this.map.put(childAt, aVar);
                childAt.setVisibility(0);
            } else {
                childAt.setVisibility(8);
            }
        }
        setMeasuredDimension(size, this.f9665d);
    }

    public void setMaxLines(int i10) {
        this.f9668g = i10;
    }

    public SimpleHorizontalFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleHorizontalFlowLayout(Context context) {
        this(context, null, 0);
    }
}
