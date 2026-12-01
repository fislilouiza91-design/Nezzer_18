package com.alibaba.felin.core.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import ni.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ContentLoadingFrameLayout extends FrameLayout {
    public ContentLoadingFrameLayout(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        View.inflate(getContext(), 2131558966, this);
        View viewFindViewById = findViewById(2131362943);
        setClickable(true);
        postDelayed(new a(viewFindViewById), 300L);
    }

    public ContentLoadingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
