package vi;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.alibaba.fastjson.parser.JSONToken;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f16692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f16693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16697f = false;

    public a(View view, Drawable drawable) {
        view.getContext();
        this.f16692a = view;
        c(drawable);
    }

    public final void a(Canvas canvas) {
        Drawable drawable = this.f16693b;
        if (drawable != null) {
            if (this.f16697f) {
                this.f16697f = false;
                View view = this.f16692a;
                int width = view.getWidth();
                int height = view.getHeight();
                int i10 = this.f16694c;
                if (width > i10) {
                    width -= i10;
                }
                if (height > i10) {
                    height -= i10;
                }
                drawable.setBounds(i10, i10, width, height);
            }
            drawable.draw(canvas);
        }
    }

    public final void b() {
        Drawable drawable = this.f16693b;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f16693b.setState(this.f16692a.getDrawableState());
    }

    public final void c(Drawable drawable) {
        Drawable drawable2 = this.f16693b;
        if (drawable2 != drawable) {
            int i10 = this.f16695d;
            int i11 = this.f16696e;
            View view = this.f16692a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                view.unscheduleDrawable(this.f16693b);
            }
            this.f16693b = drawable;
            if (drawable != null) {
                drawable.setCallback(view);
                if (drawable.isStateful()) {
                    drawable.setState(view.getDrawableState());
                }
                this.f16695d = drawable.getIntrinsicWidth();
                this.f16696e = drawable.getIntrinsicHeight();
            } else {
                this.f16696e = -1;
                this.f16695d = -1;
            }
            if (i10 != this.f16695d || i11 != this.f16696e) {
                view.requestLayout();
            }
            view.invalidate();
        }
    }

    @SuppressLint({"NewApi"})
    @TargetApi(JSONToken.SET)
    public final void d(float f10, float f11) {
        Drawable drawable = this.f16693b;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f16693b.setHotspot(f10, f11);
    }
}
