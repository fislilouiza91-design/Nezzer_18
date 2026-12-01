package aj;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f590a;

    public e(com.alibaba.felin.core.progress.b bVar) {
        this.f590a = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA = a.a(valueAnimator);
        com.alibaba.felin.core.progress.b bVar = this.f590a;
        int i12 = bVar.f11997o;
        bVar.f11990h = i12 - (fA * (i12 - bVar.f11996n));
        CircularProgressDrawable circularProgressDrawable = bVar.f11998p;
        if (circularProgressDrawable.getCallback() == null) {
            circularProgressDrawable.stop();
        }
        circularProgressDrawable.invalidateSelf();
        float currentPlayTime = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
        int[] iArr = bVar.f11995m;
        if (iArr.length <= 1 || currentPlayTime <= 0.7f) {
            return;
        }
        bVar.f11998p.getCurrentPaint().setColor(((Integer) com.alibaba.felin.core.progress.b.f11981q.evaluate((currentPlayTime - 0.7f) / 0.3f, Integer.valueOf(bVar.f11988f), Integer.valueOf(iArr[(bVar.f11989g + 1) % iArr.length]))).intValue());
    }
}
