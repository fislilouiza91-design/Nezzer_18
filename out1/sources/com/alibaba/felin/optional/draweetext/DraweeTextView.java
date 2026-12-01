package com.alibaba.felin.optional.draweetext;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.AttributeSet;
import android.widget.TextView;
import com.alibaba.fastjson.parser.JSONToken;
import jj.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DraweeTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10564b;

    public DraweeTextView(Context context) {
        super(context);
    }

    private DraweeSpan[] getImages() {
        try {
            if (this.f10563a && length() > 0) {
                return (DraweeSpan[]) ((Spanned) getText()).getSpans(0, length(), DraweeSpan.class);
            }
        } catch (Exception unused) {
        }
        return new DraweeSpan[0];
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (this.f10563a) {
            invalidate();
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public final void onAttach() {
        for (DraweeSpan draweeSpan : getImages()) {
            draweeSpan.a(this);
        }
        this.f10564b = true;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        onAttach();
    }

    public final void onDetach() {
        for (DraweeSpan draweeSpan : getImages()) {
            c cVar = draweeSpan.f10554b;
            if (cVar != null) {
                unscheduleDrawable(cVar);
            }
            draweeSpan.b();
        }
        this.f10564b = false;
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
        boolean z10 = this.f10564b;
        if (this.f10563a && z10) {
            onDetach();
            this.f10563a = false;
        }
        if (charSequence instanceof Spanned) {
            this.f10563a = ((DraweeSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), DraweeSpan.class)).length > 0;
        }
        super.setText(charSequence, bufferType);
        if (this.f10563a && z10) {
            onAttach();
        }
    }

    public DraweeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DraweeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @TargetApi(JSONToken.SET)
    public DraweeTextView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
