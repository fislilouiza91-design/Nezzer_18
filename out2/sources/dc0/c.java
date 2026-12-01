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
    public final /* synthetic */ AnimationTabLayout a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ AnimationTabLayout.TabView d;
    public final /* synthetic */ AnimationTabLayout.TabView e;

    public c(AnimationTabLayout animationTabLayout, float f, float f2, AnimationTabLayout.TabView tabView, AnimationTabLayout.TabView tabView2) {
        this.a = animationTabLayout;
        this.b = f;
        this.c = f2;
        this.d = tabView;
        this.e = tabView2;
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
            AnimationTabLayout animationTabLayout = this.a;
            if (animationTabLayout.i) {
                float f = (this.b * fIntValue) + this.c;
                AnimationTabLayout.LinearIndicator linearIndicator = animationTabLayout.e;
                if (linearIndicator != null) {
                    linearIndicator.setMoveOffset(f);
                }
            }
            this.d.switchStyle(false, fIntValue);
            this.e.switchStyle(true, fIntValue);
            LinearLayout linearLayout = animationTabLayout.f;
            if (linearLayout == null) {
                return;
            }
            linearLayout.requestLayout();
        }
    }
}
