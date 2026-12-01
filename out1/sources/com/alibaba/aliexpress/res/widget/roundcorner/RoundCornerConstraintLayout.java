package com.alibaba.aliexpress.res.widget.roundcorner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import qf.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RoundCornerConstraintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f8044m;

    public RoundCornerConstraintLayout(Context context) {
        super(context);
        c();
    }

    public final void c() {
        if (this.f8044m == null) {
            getContext();
            this.f8044m = new a(this);
        }
        a aVar = this.f8044m;
        aVar.f15458e = com.aliexpress.service.utils.a.a(getContext(), 8.0f);
        ViewGroup viewGroup = aVar.f15457d;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        a aVar = this.f8044m;
        RectF rectF = aVar.f15454a;
        Paint paint = aVar.f15456c;
        canvas.saveLayer(rectF, paint, 31);
        float f10 = aVar.f15458e;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        canvas.saveLayer(rectF, aVar.f15455b, 31);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        int width = getWidth();
        int height = getHeight();
        this.f8044m.f15454a.set(getPaddingLeft(), getPaddingTop(), width - getPaddingRight(), height - getPaddingBottom());
    }

    public void setRadius(float f10) {
        a aVar = this.f8044m;
        if (aVar != null) {
            aVar.f15458e = com.aliexpress.service.utils.a.a(getContext(), f10);
            ViewGroup viewGroup = aVar.f15457d;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
            invalidate();
        }
    }

    public RoundCornerConstraintLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    public RoundCornerConstraintLayout(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c();
    }
}
