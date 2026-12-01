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
    public final Context f12065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f12066b;

    public MaterialPin(Context context, int i12, int i13, int i14, int i15) {
        super(context);
        this.f12065a = context;
        init(i12, i13, i14, i15);
    }

    @Override // com.alibaba.felin.core.quickscroll.b
    public TextView getTextView() {
        return this.f12066b;
    }

    public void init(int i12, int i13, int i14, int i15) {
        setVisibility(4);
        TextView textView = new TextView(this.f12065a);
        this.f12066b = textView;
        textView.setGravity(17);
        Drawable drawableB = ContextCompat.c.b(getContext(), 2131233820);
        drawableB.setColorFilter(i13, PorterDuff.Mode.SRC_IN);
        this.f12066b.setBackground(drawableB);
        this.f12066b.setTextColor(i15);
        this.f12066b.setTextSize(0, i14);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i12, i12);
        layoutParams.addRule(11);
        this.f12066b.setLayoutParams(layoutParams);
        addView(this.f12066b);
    }

    public MaterialPin(Context context) {
        super(context);
        this.f12065a = context;
    }

    public MaterialPin(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12065a = context;
    }
}
