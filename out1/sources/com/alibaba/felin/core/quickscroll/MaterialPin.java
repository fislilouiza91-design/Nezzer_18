package com.alibaba.felin.core.quickscroll;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class MaterialPin extends RelativeLayout implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f9957b;

    public MaterialPin(Context context, int i10, int i11, int i12, int i13) {
        super(context);
        this.f9956a = context;
        init(i10, i11, i12, i13);
    }

    @Override // com.alibaba.felin.core.quickscroll.b
    public TextView getTextView() {
        return this.f9957b;
    }

    public void init(int i10, int i11, int i12, int i13) {
        setVisibility(4);
        TextView textView = new TextView(this.f9956a);
        this.f9957b = textView;
        textView.setGravity(17);
        Drawable drawableB = ContextCompat.c.b(getContext(), 2131233820);
        drawableB.setColorFilter(i11, PorterDuff.Mode.SRC_IN);
        this.f9957b.setBackground(drawableB);
        this.f9957b.setTextColor(i13);
        this.f9957b.setTextSize(0, i12);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams.addRule(11);
        this.f9957b.setLayoutParams(layoutParams);
        addView(this.f9957b);
    }

    public MaterialPin(Context context) {
        super(context);
        this.f9956a = context;
    }

    public MaterialPin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9956a = context;
    }
}
