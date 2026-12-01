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
    public final /* synthetic */ int a;
    public final /* synthetic */ AnimationTabLayout b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ AnimationTabLayout.TabView e;
    public final /* synthetic */ int f;
    public final /* synthetic */ AnimationTabLayout.TabView g;
    public final /* synthetic */ int h;

    public b(int i, AnimationTabLayout animationTabLayout, float f, float f2, AnimationTabLayout.TabView tabView, int i2, AnimationTabLayout.TabView tabView2, int i3) {
        this.a = i;
        this.b = animationTabLayout;
        this.c = f;
        this.d = f2;
        this.e = tabView;
        this.f = i2;
        this.g = tabView2;
        this.h = i3;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@Nullable ValueAnimator valueAnimator) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156758220")) {
            iSurgeon.surgeon$dispatch("1156758220", new Object[]{this, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator == null ? null : valueAnimator.getAnimatedValue();
        Integer num = animatedValue instanceof Integer ? (Integer) animatedValue : null;
        if (num == null || (i = this.a) == 0) {
            return;
        }
        float fIntValue = (num.intValue() * 1.0f) / i;
        AnimationTabLayout animationTabLayout = this.b;
        if (animationTabLayout.i) {
            float f = (this.c * fIntValue) + this.d;
            AnimationTabLayout.LinearIndicator linearIndicator = animationTabLayout.e;
            if (linearIndicator != null) {
                linearIndicator.setMoveOffset(f);
            }
        }
        AnimationTabLayout.TabView tabView = this.e;
        ViewGroup.LayoutParams layoutParams = tabView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.f - num.intValue();
        }
        tabView.switchStyle(false, fIntValue);
        AnimationTabLayout.TabView tabView2 = this.g;
        ViewGroup.LayoutParams layoutParams2 = tabView2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = num.intValue() + this.h;
        }
        tabView2.switchStyle(true, fIntValue);
        LinearLayout linearLayout = animationTabLayout.f;
        if (linearLayout == null) {
            return;
        }
        linearLayout.requestLayout();
    }
}
