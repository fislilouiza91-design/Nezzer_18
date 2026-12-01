package com.alibaba.felin.core.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AutoFitTextView extends CustomTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12309c;

    public AutoFitTextView(Context context) {
        super(context);
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            this.f12307a = 14.0f;
            this.f12308b = 16.0f;
            this.f12309c = 1;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.B);
        if (typedArrayObtainStyledAttributes != null) {
            this.f12307a = typedArrayObtainStyledAttributes.getDimension(2, 42.0f) / context.getResources().getDisplayMetrics().scaledDensity;
            this.f12308b = typedArrayObtainStyledAttributes.getDimension(1, 48.0f) / context.getResources().getDisplayMetrics().scaledDensity;
            this.f12309c = typedArrayObtainStyledAttributes.getInt(0, 1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void changeTextSize() {
        if (this.f12309c > 0) {
            if (getLineCount() > this.f12309c) {
                setTextSize(this.f12307a);
            } else {
                setTextSize(this.f12308b);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i12, int i13) {
        changeTextSize();
        super.onMeasure(i12, i13);
    }

    public AutoFitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public AutoFitTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a(context, attributeSet);
    }
}
