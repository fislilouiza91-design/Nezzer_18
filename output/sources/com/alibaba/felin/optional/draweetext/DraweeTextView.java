package com.alibaba.felin.optional.draweetext;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.widget.TextView;
import jj.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DraweeTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12673b;

    public DraweeTextView(Context context) {
        super(context);
    }

    private DraweeSpan[] getImages() {
        try {
            if (this.f12672a && length() > 0) {
                return (DraweeSpan[]) ((Spanned) getText()).getSpans(0, length(), DraweeSpan.class);
            }
        } catch (Exception unused) {
        }
        return new DraweeSpan[0];
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f12672a) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void onAttach() {
        for (DraweeSpan draweeSpan : getImages()) {
            draweeSpan.a(this);
        }
        this.f12673b = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        onAttach();
    }

    public final void onDetach() {
        for (DraweeSpan draweeSpan : getImages()) {
            c cVar = draweeSpan.f12663b;
            if (cVar != null) {
                unscheduleDrawable(cVar);
            }
            draweeSpan.b();
        }
        this.f12673b = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        onAttach();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        onDetach();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        boolean z12 = this.f12673b;
        if (this.f12672a && z12) {
            onDetach();
            this.f12672a = false;
        }
        if (charSequence instanceof Spanned) {
            this.f12672a = ((DraweeSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), DraweeSpan.class)).length > 0;
        }
        super.setText(charSequence, bufferType);
        if (this.f12672a && z12) {
            onAttach();
        }
    }

    public DraweeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DraweeTextView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }

    @TargetApi(21)
    public DraweeTextView(Context context, AttributeSet attributeSet, int i12, int i13) {
        super(context, attributeSet, i12, i13);
    }
}
