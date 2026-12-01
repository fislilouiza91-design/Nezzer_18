package com.alibaba.felin.motion.flyto;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import com.alibaba.felin.motion.flyto.b.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AddAnimationView<T> extends View implements com.alibaba.felin.motion.flyto.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowManager.LayoutParams f10398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f10401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f10402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10406i;
    b mTween;
    protected WindowManager mWindowManager;

    public interface a<T> {
    }

    public AddAnimationView(Context context, Drawable drawable, int i10, int i11) {
        super(context);
        this.f10403f = false;
        this.f10406i = true;
        this.mWindowManager = ((Activity) context).getWindowManager();
        b bVar = new b();
        bVar.f10414h = bVar.new a();
        bVar.f10408b = 300;
        bVar.f10409c = this;
        bVar.f10407a = new Handler();
        this.mTween = bVar;
        if (drawable.getBounds().isEmpty()) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        this.f10401d = drawable;
        this.f10399b = i10;
        this.f10400c = i11;
        this.f10405h = drawable.getBounds().width();
        this.f10404g = drawable.getBounds().height();
    }

    public void cancelAnimation() {
        this.f10406i = false;
    }

    public void move(int i10, int i11) {
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f10401d.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        Drawable drawable = this.f10401d;
        setMeasuredDimension(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // com.alibaba.felin.motion.flyto.a
    public void onTweenFinished() {
        remove();
        throw null;
    }

    @Override // com.alibaba.felin.motion.flyto.a
    public void onTweenStarted() {
    }

    @Override // com.alibaba.felin.motion.flyto.a
    public void onTweenValueChanged(float f10, float f11, float f12) {
        if (this.f10406i) {
            WindowManager.LayoutParams layoutParams = this.f10398a;
            layoutParams.x = (int) (this.f10399b + f10);
            layoutParams.y = (int) (this.f10400c + f11);
            this.f10401d.setBounds(0, 0, (int) (this.f10405h * f12), (int) (this.f10404g * f12));
            this.mWindowManager.updateViewLayout(this, layoutParams);
            invalidate();
        }
    }

    public void remove() {
        if (this.f10403f) {
            this.mWindowManager.removeView(this);
            this.f10403f = false;
        }
    }

    public void setData(T t7) {
        this.f10402e = t7;
    }

    public void setOnAddAnimationListener(a aVar) {
    }

    public void setPaint(Paint paint) {
        invalidate();
    }

    public void show(IBinder iBinder, int i10, int i11, int i12, int i13, float f10) {
        if (iBinder == null || !iBinder.isBinderAlive()) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i10, i11, 1002, 768, -3);
        layoutParams.gravity = 51;
        layoutParams.token = iBinder;
        layoutParams.flags = 32;
        this.f10398a = layoutParams;
        if (this.f10406i) {
            this.mWindowManager.addView(this, layoutParams);
            this.f10403f = true;
            b bVar = this.mTween;
            bVar.getClass();
            bVar.f10412f = SystemClock.uptimeMillis();
            bVar.f10409c.onTweenStarted();
            bVar.f10407a.postAtTime(bVar.f10414h, SystemClock.uptimeMillis());
            bVar.f10410d = i12;
            bVar.f10411e = i13;
            bVar.f10413g = f10;
        }
    }

    public AddAnimationView(Context context) {
        super(context);
        this.f10403f = false;
    }
}
