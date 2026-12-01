package aj;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f130a;

    public e(com.alibaba.felin.core.progress.b bVar) {
        this.f130a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA = a.a(valueAnimator);
        com.alibaba.felin.core.progress.b bVar = this.f130a;
        int i10 = bVar.f9888o;
        bVar.f9881h = i10 - (fA * (i10 - bVar.f9887n));
        CircularProgressDrawable circularProgressDrawable = bVar.f9889p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
        float currentPlayTime = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
        int[] iArr = bVar.f9886m;
        if (iArr.length <= 1 || currentPlayTime <= 0.7f) {
            return;
        }
        bVar.f9889p.getCurrentPaint().setColor(((Integer) com.alibaba.felin.core.progress.b.f9872q.evaluate((currentPlayTime - 0.7f) / 0.3f, Integer.valueOf(bVar.f9879f), Integer.valueOf(iArr[(bVar.f9880g + 1) % iArr.length]))).intValue());
    }
}
