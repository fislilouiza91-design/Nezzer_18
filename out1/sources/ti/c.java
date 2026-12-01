package ti;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.expand.ExpandableView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExpandableView f16186c;

    public c(ExpandableView expandableView, int i10, int i11) {
        this.f16186c = expandableView;
        this.f16184a = i10;
        this.f16185b = i11;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i10 = this.f16184a;
        int i11 = this.f16185b;
        if (i10 <= i11) {
            i10 = i11;
        }
        this.f16186c.f9569d.setTranslationY(iIntValue - i10);
    }
}
