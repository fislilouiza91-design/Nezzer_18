package com.alibaba.aliexpress.res.widget.rounded;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundedTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8051a;

    public RoundedTextView(Context context) {
        this(context, null);
    }

    public a getDelegate() {
        return this.f8051a;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        a aVar = this.f8051a;
        if (aVar.f8069r) {
            aVar.c(getHeight() / 2.0f);
        } else {
            aVar.b();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (!this.f8051a.f8070s || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i10, i11);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f8051a.a(i10);
    }

    public void setCornerRadius(int i10) {
        this.f8051a.c(i10);
    }

    public void setDash(int i10, int i11) {
        a aVar = this.f8051a;
        aVar.f8073v = i10;
        aVar.f8074w = i11;
    }

    public void setStrokeColor(int i10) {
        a aVar = this.f8051a;
        aVar.f8066o = i10;
        aVar.b();
    }

    public void setStrokeWidth(int i10) {
        a aVar = this.f8051a;
        aVar.f8065n = (int) ((i10 * aVar.f8053b.getResources().getDisplayMetrics().density) + 0.5f);
        aVar.b();
    }

    public RoundedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8051a = new a(context, this, attributeSet);
    }
}
