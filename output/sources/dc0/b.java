package dc0;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.tablayout.AnimationTabLayout;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AnimationTabLayout f51177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f51178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f51179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimationTabLayout.TabView f51180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f51181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AnimationTabLayout.TabView f51182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f51183h;

    public b(int i12, AnimationTabLayout animationTabLayout, float f12, float f13, AnimationTabLayout.TabView tabView, int i13, AnimationTabLayout.TabView tabView2, int i14) {
        this.f51176a = i12;
        this.f51177b = animationTabLayout;
        this.f51178c = f12;
        this.f51179d = f13;
        this.f51180e = tabView;
        this.f51181f = i13;
        this.f51182g = tabView2;
        this.f51183h = i14;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@Nullable ValueAnimator valueAnimator) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156758220")) {
            iSurgeon.surgeon$dispatch("1156758220", new Object[]{this, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator == null ? null : valueAnimator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num == null || (i12 = this.f51176a) == 0) {
            return;
        }
        float fIntValue = (num.intValue() * 1.0f) / i12;
        AnimationTabLayout animationTabLayout = this.f51177b;
        if (animationTabLayout.f25662i) {
            float f12 = (this.f51178c * fIntValue) + this.f51179d;
            AnimationTabLayout.LinearIndicator linearIndicator = animationTabLayout.f25658e;
            if (linearIndicator != null) {
                linearIndicator.setMoveOffset(f12);
            }
        }
        AnimationTabLayout.TabView tabView = this.f51180e;
        ViewGroup.LayoutParams layoutParams = tabView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.f51181f - num.intValue();
        }
        tabView.switchStyle(false, fIntValue);
        AnimationTabLayout.TabView tabView2 = this.f51182g;
        ViewGroup.LayoutParams layoutParams2 = tabView2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = num.intValue() + this.f51183h;
        }
        tabView2.switchStyle(true, fIntValue);
        LinearLayout linearLayout = animationTabLayout.f25659f;
        if (linearLayout == null) {
            return;
        }
        linearLayout.requestLayout();
    }
}
