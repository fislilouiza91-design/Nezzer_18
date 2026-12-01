package com.alibaba.felin.core.button;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinProgressBarButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f11529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ProgressBar f11530b;

    @TargetApi(21)
    public FelinProgressBarButton(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
        a(context, attributeSet, i12, i13);
    }

    public final void a(Context context, AttributeSet attributeSet, int i12, int i13) {
        View.inflate(getContext(), 2131559220, this);
        this.f11529a = (TextView) findViewById(2131368044);
        this.f11530b = (ProgressBar) findViewById(2131365547);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.S0, i12, i13);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) ((14.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
        CharSequence text = typedArrayObtainStyledAttributes.getText(0);
        typedArrayObtainStyledAttributes.recycle();
        if (text != null) {
            this.f11529a.setText(text);
        }
        this.f11529a.setTextSize(0, dimensionPixelSize);
        this.f11529a.setTextColor(colorStateList);
    }

    @Override // android.view.View
    public void setEnabled(boolean z12) {
        if (z12) {
            this.f11530b.setVisibility(8);
            this.f11529a.setVisibility(0);
        } else {
            this.f11530b.setVisibility(0);
            this.f11529a.setVisibility(4);
        }
        super.setEnabled(z12);
    }

    public void setText(int i12) {
        this.f11529a.setText(i12);
    }

    public void setText(String str) {
        this.f11529a.setText(str);
    }

    public FelinProgressBarButton(Context context) {
        super(context);
        a(context, null, 0, 0);
    }

    public FelinProgressBarButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0, 0);
    }

    public FelinProgressBarButton(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a(context, attributeSet, 0, 0);
    }
}
