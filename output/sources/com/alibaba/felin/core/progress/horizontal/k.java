package com.alibaba.felin.core.progress.horizontal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final RectF f12038m = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final RectF f12039n = new RectF(-180.0f, -5.0f, 180.0f, 5.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f12041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f12043l;

    public k(Context context) {
        super(context);
        this.f12042k = true;
        float f12 = context.getResources().getDisplayMetrics().density;
        this.f12040i = Math.round(3.2f * f12);
        this.f12041j = Math.round(f12 * 16.0f);
        this.f12043l = l.a(context);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.i
    public final void a(Canvas canvas, int i12, int i13, Paint paint) {
        boolean z12 = this.f12030a;
        RectF rectF = f12038m;
        if (z12) {
            RectF rectF2 = f12039n;
            canvas.scale(i12 / rectF2.width(), i13 / rectF2.height());
            canvas.translate(rectF2.width() / 2.0f, rectF2.height() / 2.0f);
        } else {
            canvas.scale(i12 / rectF.width(), i13 / rectF.height());
            canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        }
        if (this.f12042k) {
            paint.setAlpha(Math.round(this.f12032c * this.f12043l));
            canvas.drawRect(rectF, paint);
            paint.setAlpha(this.f12032c);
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
        return this.f12030a ? this.f12041j : this.f12040i;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i12) {
        invalidateSelf();
        return true;
    }
}
