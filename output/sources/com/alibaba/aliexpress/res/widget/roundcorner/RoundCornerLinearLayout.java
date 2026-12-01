package com.alibaba.aliexpress.res.widget.roundcorner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import qf.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundCornerLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f10152a;

    public RoundCornerLinearLayout(Context context) {
        super(context);
        a();
    }

    public final void a() {
        if (this.f10152a == null) {
            getContext();
            this.f10152a = new a(this);
        }
        a aVar = this.f10152a;
        aVar.f66429e = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
        ViewGroup viewGroup = aVar.f66428d;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        a aVar = this.f10152a;
        RectF rectF = aVar.f66425a;
        Paint paint = aVar.f66427c;
        canvas.saveLayer(rectF, paint, 31);
        float f12 = aVar.f66429e;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        canvas.saveLayer(rectF, aVar.f66426b, 31);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z12, int i12, int i13, int i14, int i15) {
        super.onLayout(z12, i12, i13, i14, i15);
        int width = getWidth();
        int height = getHeight();
        this.f10152a.f66425a.set(getPaddingLeft(), getPaddingTop(), width - getPaddingRight(), height - getPaddingBottom());
    }

    public void setRadius(float f12) {
        a aVar = this.f10152a;
        if (aVar != null) {
            aVar.f66429e = com.aliexpress.service.utils.a.a(getContext(), f12);
            ViewGroup viewGroup = aVar.f66428d;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
            invalidate();
        }
    }

    public RoundCornerLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public RoundCornerLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        a();
    }
}
