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
import com.uc.crashsdk.export.LogType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AddAnimationView<T> extends View implements com.alibaba.felin.motion.flyto.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowManager.LayoutParams f12507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f12510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f12511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12515i;
    b mTween;
    protected WindowManager mWindowManager;

    public interface a<T> {
    }

    public AddAnimationView(Context context, Drawable drawable, int i12, int i13) {
        super(context);
        this.f12512f = false;
        this.f12515i = true;
        this.mWindowManager = ((Activity) context).getWindowManager();
        b bVar = new b();
        bVar.f12523h = bVar.new a();
        bVar.f12517b = 300;
        bVar.f12518c = this;
        bVar.f12516a = new Handler();
        this.mTween = bVar;
        if (drawable.getBounds().isEmpty()) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
        this.f12510d = drawable;
        this.f12508b = i12;
        this.f12509c = i13;
        this.f12514h = drawable.getBounds().width();
        this.f12513g = drawable.getBounds().height();
    }

    public void cancelAnimation() {
        this.f12515i = false;
    }

    public void move(int i12, int i13) {
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f12510d.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        Drawable drawable = this.f12510d;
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
    public void onTweenValueChanged(float f12, float f13, float f14) {
        if (this.f12515i) {
            WindowManager.LayoutParams layoutParams = this.f12507a;
            layoutParams.x = (int) (this.f12508b + f12);
            layoutParams.y = (int) (this.f12509c + f13);
            this.f12510d.setBounds(0, 0, (int) (this.f12514h * f14), (int) (this.f12513g * f14));
            this.mWindowManager.updateViewLayout(this, layoutParams);
            invalidate();
        }
    }

    public void remove() {
        if (this.f12512f) {
            this.mWindowManager.removeView(this);
            this.f12512f = false;
        }
    }

    public void setData(T t7) {
        this.f12511e = t7;
    }

    public void setOnAddAnimationListener(a aVar) {
    }

    public void setPaint(Paint paint) {
        invalidate();
    }

    public void show(IBinder iBinder, int i12, int i13, int i14, int i15, float f12) {
        if (iBinder == null || !iBinder.isBinderAlive()) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i12, i13, 1002, LogType.UNEXP_OTHER, -3);
        layoutParams.gravity = 51;
        layoutParams.token = iBinder;
        layoutParams.flags = 32;
        this.f12507a = layoutParams;
        if (this.f12515i) {
            this.mWindowManager.addView(this, layoutParams);
            this.f12512f = true;
            b bVar = this.mTween;
            bVar.getClass();
            bVar.f12521f = SystemClock.uptimeMillis();
            bVar.f12518c.onTweenStarted();
            bVar.f12516a.postAtTime(bVar.f12523h, SystemClock.uptimeMillis());
            bVar.f12519d = i14;
            bVar.f12520e = i15;
            bVar.f12522g = f12;
        }
    }

    public AddAnimationView(Context context) {
        super(context);
        this.f12512f = false;
    }
}
