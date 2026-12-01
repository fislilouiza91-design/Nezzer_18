package d7;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends c implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f12829e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12831g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public com.airbnb.lottie.d f12834j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @VisibleForTesting
    public boolean f12835k;

    @FloatRange(from = 0.0d, to = 1.0d)
    public final float c() {
        com.airbnb.lottie.d dVar = this.f12834j;
        if (dVar == null) {
            return 0.0f;
        }
        float f10 = this.f12830f;
        float f11 = dVar.f6468k;
        return (f10 - f11) / (dVar.f6469l - f11);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public final void cancel() {
        Iterator it = this.f12824b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        g(true);
    }

    public final float d() {
        com.airbnb.lottie.d dVar = this.f12834j;
        if (dVar == null) {
            return 0.0f;
        }
        float f10 = this.f12833i;
        return f10 == 2.1474836E9f ? dVar.f6469l : f10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        if (this.f12835k) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        com.airbnb.lottie.d dVar = this.f12834j;
        if (dVar == null || !this.f12835k) {
            return;
        }
        long j11 = this.f12829e;
        float fAbs = (j11 != 0 ? j10 - j11 : 0L) / ((1.0E9f / dVar.f6470m) / Math.abs(this.f12827c));
        float f10 = this.f12830f;
        if (f()) {
            fAbs = -fAbs;
        }
        float f11 = f10 + fAbs;
        this.f12830f = f11;
        float fE = e();
        float fD = d();
        PointF pointF = h.f12837a;
        boolean z10 = f11 >= fE && f11 <= fD;
        this.f12830f = h.b(this.f12830f, e(), d());
        this.f12829e = j10;
        b();
        if (!z10) {
            if (getRepeatCount() == -1 || this.f12831g < getRepeatCount()) {
                Iterator it = this.f12824b.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                }
                this.f12831g++;
                if (getRepeatMode() == 2) {
                    this.f12828d = !this.f12828d;
                    this.f12827c = -this.f12827c;
                } else {
                    this.f12830f = f() ? d() : e();
                }
                this.f12829e = j10;
            } else {
                this.f12830f = this.f12827c < 0.0f ? e() : d();
                g(true);
                a(f());
            }
        }
        if (this.f12834j != null) {
            float f12 = this.f12830f;
            if (f12 < this.f12832h || f12 > this.f12833i) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f12832h), Float.valueOf(this.f12833i), Float.valueOf(this.f12830f)));
            }
        }
        com.airbnb.lottie.c.a();
    }

    public final float e() {
        com.airbnb.lottie.d dVar = this.f12834j;
        if (dVar == null) {
            return 0.0f;
        }
        float f10 = this.f12832h;
        return f10 == -2.1474836E9f ? dVar.f6468k : f10;
    }

    public final boolean f() {
        return this.f12827c < 0.0f;
    }

    @MainThread
    public final void g(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f12835k = false;
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getAnimatedFraction() {
        float fE;
        float fD;
        float fE2;
        if (this.f12834j == null) {
            return 0.0f;
        }
        if (f()) {
            fE = d() - this.f12830f;
            fD = d();
            fE2 = e();
        } else {
            fE = this.f12830f - e();
            fD = d();
            fE2 = e();
        }
        return fE / (fD - fE2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(c());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        com.airbnb.lottie.d dVar = this.f12834j;
        if (dVar == null) {
            return 0L;
        }
        return (long) dVar.b();
    }

    public final void i(float f10) {
        if (this.f12830f == f10) {
            return;
        }
        this.f12830f = h.b(f10, e(), d());
        this.f12829e = 0L;
        b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f12835k;
    }

    public final void j(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException("minFrame (" + f10 + ") must be <= maxFrame (" + f11 + ")");
        }
        com.airbnb.lottie.d dVar = this.f12834j;
        float f12 = dVar == null ? -3.4028235E38f : dVar.f6468k;
        float f13 = dVar == null ? Float.MAX_VALUE : dVar.f6469l;
        this.f12832h = h.b(f10, f12, f13);
        this.f12833i = h.b(f11, f12, f13);
        i((int) h.b(this.f12830f, f10, f11));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f12828d) {
            return;
        }
        this.f12828d = false;
        this.f12827c = -this.f12827c;
    }
}
