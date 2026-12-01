package com.alibaba.aliexpress.res.widget.rounded;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundedTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f10158a;

    public RoundedTextView(Context context) {
        this(context, null);
    }

    public a getDelegate() {
        return this.f10158a;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        a aVar = this.f10158a;
        if (aVar.f10176r) {
            aVar.c(getHeight() / 2.0f);
        } else {
            aVar.b();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i12, int i13) {
        if (!this.f10158a.f10177s || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(i12, i13);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), UCCore.VERIFY_POLICY_QUICK);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i12) {
        this.f10158a.a(i12);
    }

    public void setCornerRadius(int i12) {
        this.f10158a.c(i12);
    }

    public void setDash(int i12, int i13) {
        a aVar = this.f10158a;
        aVar.f10180v = i12;
        aVar.f10181w = i13;
    }

    public void setStrokeColor(int i12) {
        a aVar = this.f10158a;
        aVar.f10173o = i12;
        aVar.b();
    }

    public void setStrokeWidth(int i12) {
        a aVar = this.f10158a;
        aVar.f10172n = (int) ((i12 * aVar.f10160b.getResources().getDisplayMetrics().density) + 0.5f);
        aVar.b();
    }

    public RoundedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f10158a = new a(context, this, attributeSet);
    }
}
