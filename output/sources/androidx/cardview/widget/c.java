package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(21)
public final class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f1316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1318e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f1321h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f1322i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f1323j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1319f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1320g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f1324k = PorterDuff.Mode.SRC_IN;

    public c(ColorStateList colorStateList, float f12) {
        this.f1314a = f12;
        Paint paint = new Paint(5);
        this.f1315b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f1321h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f1321h.getDefaultColor()));
        this.f1316c = new RectF();
        this.f1317d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f1316c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f1317d;
        rect2.set(rect);
        if (this.f1319f) {
            rect2.inset((int) Math.ceil(d.a(this.f1318e, this.f1314a, this.f1320g)), (int) Math.ceil(d.b(this.f1318e, this.f1314a, this.f1320g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z12;
        Paint paint = this.f1315b;
        if (this.f1322i == null || paint.getColorFilter() != null) {
            z12 = false;
        } else {
            paint.setColorFilter(this.f1322i);
            z12 = true;
        }
        RectF rectF = this.f1316c;
        float f12 = this.f1314a;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        if (z12) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f1317d, this.f1314a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f1323j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f1321h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f1321h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f1315b;
        boolean z12 = colorForState != paint.getColor();
        if (z12) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f1323j;
        if (colorStateList2 == null || (mode = this.f1324k) == null) {
            return z12;
        }
        this.f1322i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i12) {
        this.f1315b.setAlpha(i12);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1315b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f1323j = colorStateList;
        this.f1322i = a(colorStateList, this.f1324k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f1324k = mode;
        this.f1322i = a(this.f1323j, mode);
        invalidateSelf();
    }
}
