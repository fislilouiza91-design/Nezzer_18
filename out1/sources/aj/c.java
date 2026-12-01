package aj;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f128a;

    public c(com.alibaba.felin.core.progress.b bVar) {
        this.f128a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f10;
        float fA = a.a(valueAnimator);
        com.alibaba.felin.core.progress.b bVar = this.f128a;
        if (bVar.f9885l) {
            f10 = fA * bVar.f9888o;
        } else {
            int i10 = bVar.f9887n;
            f10 = (fA * (bVar.f9888o - i10)) + i10;
        }
        bVar.f9881h = f10;
        CircularProgressDrawable circularProgressDrawable = bVar.f9889p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
    }
}
