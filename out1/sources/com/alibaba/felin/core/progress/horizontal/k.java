package com.alibaba.felin.core.progress.horizontal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final RectF f9929m = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final RectF f9930n = new RectF(-180.0f, -5.0f, 180.0f, 5.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9931i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9932j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9933k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f9934l;

    public k(Context context) {
        super(context);
        this.f9933k = true;
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f9931i = Math.round(3.2f * f10);
        this.f9932j = Math.round(f10 * 16.0f);
        this.f9934l = l.a(context);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i
    public final void a(Canvas canvas, int i10, int i11, Paint paint) {
        boolean z10 = this.f9921a;
        RectF rectF = f9929m;
        if (z10) {
            RectF rectF2 = f9930n;
            canvas.scale(i10 / rectF2.width(), i11 / rectF2.height());
            canvas.translate(rectF2.width() / 2.0f, rectF2.height() / 2.0f);
        } else {
            canvas.scale(i10 / rectF.width(), i11 / rectF.height());
            canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        }
        if (this.f9933k) {
            paint.setAlpha(Math.round(this.f9923c * this.f9934l));
            canvas.drawRect(rectF, paint);
            paint.setAlpha(this.f9923c);
        }
        int level = getLevel();
        if (level == 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.scale(level / 10000.0f, 1.0f, rectF.left, 0.0f);
        canvas.drawRect(rectF, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i
    public final void c(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f9921a ? this.f9932j : this.f9931i;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i10) {
        invalidateSelf();
        return true;
    }
}
