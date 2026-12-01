package dc0;

import android.animation.ValueAnimator;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.tablayout.AnimationTabLayout;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimationTabLayout f51184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f51185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f51186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnimationTabLayout.TabView f51187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimationTabLayout.TabView f51188e;

    public c(AnimationTabLayout animationTabLayout, float f12, float f13, AnimationTabLayout.TabView tabView, AnimationTabLayout.TabView tabView2) {
        this.f51184a = animationTabLayout;
        this.f51185b = f12;
        this.f51186c = f13;
        this.f51187d = tabView;
        this.f51188e = tabView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@Nullable ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992811862")) {
            iSurgeon.surgeon$dispatch("1992811862", new Object[]{this, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator == null ? null : valueAnimator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num != null) {
            float fIntValue = (num.intValue() * 1.0f) / 350;
            AnimationTabLayout animationTabLayout = this.f51184a;
            if (animationTabLayout.f25662i) {
                float f12 = (this.f51185b * fIntValue) + this.f51186c;
                AnimationTabLayout.LinearIndicator linearIndicator = animationTabLayout.f25658e;
                if (linearIndicator != null) {
                    linearIndicator.setMoveOffset(f12);
                }
            }
            this.f51187d.switchStyle(false, fIntValue);
            this.f51188e.switchStyle(true, fIntValue);
            LinearLayout linearLayout = animationTabLayout.f25659f;
            if (linearLayout == null) {
                return;
            }
            linearLayout.requestLayout();
        }
    }
}
