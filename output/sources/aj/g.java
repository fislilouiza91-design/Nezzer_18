package aj;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f592a;

    public g(com.alibaba.felin.core.progress.b bVar) {
        this.f592a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA = 1.0f - a.a(valueAnimator);
        com.alibaba.felin.core.progress.b bVar = this.f592a;
        bVar.f11993k = fA;
        CircularProgressDrawable circularProgressDrawable = bVar.f11998p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
    }
}
