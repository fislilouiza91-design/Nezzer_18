package vi;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f71533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable f71534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f71536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f71537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f71538f = false;

    public a(View view, Drawable drawable) {
        view.getContext();
        this.f71533a = view;
        c(drawable);
    }

    public final void a(Canvas canvas) {
        Drawable drawable = this.f71534b;
        if (drawable != null) {
            if (this.f71538f) {
                this.f71538f = false;
                View view = this.f71533a;
                int width = view.getWidth();
                int height = view.getHeight();
                int i12 = this.f71535c;
                if (width > i12) {
                    width -= i12;
                }
                if (height > i12) {
                    height -= i12;
                }
                drawable.setBounds(i12, i12, width, height);
            }
            drawable.draw(canvas);
        }
    }

    public final void b() {
        Drawable drawable = this.f71534b;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f71534b.setState(this.f71533a.getDrawableState());
    }

    public final void c(Drawable drawable) {
        Drawable drawable2 = this.f71534b;
        if (drawable2 != drawable) {
            int i12 = this.f71536d;
            int i13 = this.f71537e;
            View view = this.f71533a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
                view.unscheduleDrawable(this.f71534b);
            }
            this.f71534b = drawable;
            if (drawable != null) {
                drawable.setCallback(view);
                if (drawable.isStateful()) {
                    drawable.setState(view.getDrawableState());
                }
                this.f71536d = drawable.getIntrinsicWidth();
                this.f71537e = drawable.getIntrinsicHeight();
            } else {
                this.f71537e = -1;
                this.f71536d = -1;
            }
            if (i12 != this.f71536d || i13 != this.f71537e) {
                view.requestLayout();
            }
            view.invalidate();
        }
    }

    @SuppressLint({"NewApi"})
    @TargetApi(21)
    public final void d(float f12, float f13) {
        Drawable drawable = this.f71534b;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f71534b.setHotspot(f12, f13);
    }
}
