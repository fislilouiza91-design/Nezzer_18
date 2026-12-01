package ti;

import android.animation.ValueAnimator;
import com.alibaba.felin.core.expand.ExpandableView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f69327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExpandableView f69328c;

    public c(ExpandableView expandableView, int i12, int i13) {
        this.f69328c = expandableView;
        this.f69326a = i12;
        this.f69327b = i13;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i12 = this.f69326a;
        int i13 = this.f69327b;
        if (i12 <= i13) {
            i12 = i13;
        }
        this.f69328c.f11678d.setTranslationY(iIntValue - i12);
    }
}
