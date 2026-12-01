package com.alibaba.felin.core.viewgroup;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaxWidthLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12426a;

    public MaxWidthLinearLayout(Context context) {
        super(context);
        this.f12426a = -1;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        int size = View.MeasureSpec.getSize(i12);
        int i14 = this.f12426a;
        if (i14 > 0 && i14 < size) {
            i12 = View.MeasureSpec.makeMeasureSpec(this.f12426a, View.MeasureSpec.getMode(i12));
        }
        super.onMeasure(i12, i13);
    }

    public void setMaxWidth(int i12) {
        this.f12426a = i12;
    }

    public MaxWidthLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12426a = -1;
    }

    public MaxWidthLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12426a = -1;
    }

    @RequiresApi(api = 21)
    public MaxWidthLinearLayout(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        this.f12426a = -1;
    }
}
