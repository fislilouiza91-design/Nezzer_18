package com.alibaba.felin.core.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AutoFitTextView extends CustomTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10200c;

    public AutoFitTextView(Context context) {
        super(context);
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            this.f10198a = 14.0f;
            this.f10199b = 16.0f;
            this.f10200c = 1;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.B);
        if (typedArrayObtainStyledAttributes != null) {
            this.f10198a = typedArrayObtainStyledAttributes.getDimension(2, 42.0f) / context.getResources().getDisplayMetrics().scaledDensity;
            this.f10199b = typedArrayObtainStyledAttributes.getDimension(1, 48.0f) / context.getResources().getDisplayMetrics().scaledDensity;
            this.f10200c = typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void changeTextSize() {
        if (this.f10200c > 0) {
            if (getLineCount() > this.f10200c) {
                setTextSize(this.f10198a);
            } else {
                setTextSize(this.f10199b);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        changeTextSize();
        super.onMeasure(i10, i11);
    }

    public AutoFitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public AutoFitTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet);
    }
}
