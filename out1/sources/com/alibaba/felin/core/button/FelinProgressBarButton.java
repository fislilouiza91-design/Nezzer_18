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
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinProgressBarButton extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f9420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ProgressBar f9421b;

    @TargetApi(JSONToken.SET)
    public FelinProgressBarButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    public final void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        View.inflate(getContext(), 2131559220, this);
        this.f9420a = (TextView) findViewById(2131368044);
        this.f9421b = (ProgressBar) findViewById(2131365547);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.S0, i10, i11);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, (int) ((14.0f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f));
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
        CharSequence text = typedArrayObtainStyledAttributes.getText(0);
        typedArrayObtainStyledAttributes.recycle();
        if (text != null) {
            this.f9420a.setText(text);
        }
        this.f9420a.setTextSize(0, dimensionPixelSize);
        this.f9420a.setTextColor(colorStateList);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        if (z10) {
            this.f9421b.setVisibility(8);
            this.f9420a.setVisibility(0);
        } else {
            this.f9421b.setVisibility(0);
            this.f9420a.setVisibility(4);
        }
        super.setEnabled(z10);
    }

    public void setText(int i10) {
        this.f9420a.setText(i10);
    }

    public void setText(String str) {
        this.f9420a.setText(str);
    }

    public FelinProgressBarButton(Context context) {
        super(context);
        a(context, null, 0, 0);
    }

    public FelinProgressBarButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0, 0);
    }

    public FelinProgressBarButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a(context, attributeSet, 0, 0);
    }
}
