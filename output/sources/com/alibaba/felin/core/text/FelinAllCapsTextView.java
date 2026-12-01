package com.alibaba.felin.core.text;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinAllCapsTextView extends AppCompatTextView {
    public FelinAllCapsTextView(Context context) {
        super(context);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence != null ? charSequence.toString().toUpperCase(getContext().getResources().getConfiguration().locale) : null, bufferType);
    }

    public FelinAllCapsTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FelinAllCapsTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
