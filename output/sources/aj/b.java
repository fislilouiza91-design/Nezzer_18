package aj;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f587a;

    public b(com.alibaba.felin.core.progress.b bVar) {
        this.f587a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA = a.a(valueAnimator) * 360.0f;
        com.alibaba.felin.core.progress.b bVar = this.f587a;
        bVar.f11992j = fA;
        CircularProgressDrawable circularProgressDrawable = bVar.f11998p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
    }
}
