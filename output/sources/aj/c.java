package aj;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f588a;

    public c(com.alibaba.felin.core.progress.b bVar) {
        this.f588a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f12;
        float fA = a.a(valueAnimator);
        com.alibaba.felin.core.progress.b bVar = this.f588a;
        if (bVar.f11994l) {
            f12 = fA * bVar.f11997o;
        } else {
            int i12 = bVar.f11996n;
            f12 = (fA * (bVar.f11997o - i12)) + i12;
        }
        bVar.f11990h = f12;
        CircularProgressDrawable circularProgressDrawable = bVar.f11998p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
    }
}
