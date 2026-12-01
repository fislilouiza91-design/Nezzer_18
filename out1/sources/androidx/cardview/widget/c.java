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
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(JSONToken.SET)
public final class c extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f790e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f795j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f791f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f792g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f796k = PorterDuff.Mode.SRC_IN;

    public c(ColorStateList colorStateList, float f10) {
        this.f786a = f10;
        Paint paint = new Paint(5);
        this.f787b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f793h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f793h.getDefaultColor()));
        this.f788c = new RectF();
        this.f789d = new Rect();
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
        RectF rectF = this.f788c;
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
        Rect rect2 = this.f789d;
        rect2.set(rect);
        if (this.f791f) {
            rect2.inset((int) Math.ceil(d.a(this.f790e, this.f786a, this.f792g)), (int) Math.ceil(d.b(this.f790e, this.f786a, this.f792g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f787b;
        if (this.f794i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f794i);
            z10 = true;
        }
        RectF rectF = this.f788c;
        float f10 = this.f786a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f789d, this.f786a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f795j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f793h;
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
        ColorStateList colorStateList = this.f793h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f787b;
        boolean z10 = colorForState != paint.getColor();
        if (z10) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f795j;
        if (colorStateList2 == null || (mode = this.f796k) == null) {
            return z10;
        }
        this.f794i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.f787b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f787b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f795j = colorStateList;
        this.f794i = a(colorStateList, this.f796k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f796k = mode;
        this.f794i = a(this.f795j, mode);
        invalidateSelf();
    }
}
