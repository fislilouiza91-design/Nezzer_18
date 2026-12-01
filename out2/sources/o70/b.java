package o70;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.picview.AISkuNewPicViewFragment;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNewPicViewFragment a;

    public b(AISkuNewPicViewFragment aISkuNewPicViewFragment) {
        this.a = aISkuNewPicViewFragment;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@Nullable Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804680235")) {
            iSurgeon.surgeon$dispatch("1804680235", new Object[]{this, animator});
        } else {
            this.a.J2();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@Nullable Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1457101084")) {
            iSurgeon.surgeon$dispatch("-1457101084", new Object[]{this, animator});
        } else {
            this.a.J2();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@Nullable Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-176711446")) {
            iSurgeon.surgeon$dispatch("-176711446", new Object[]{this, animator});
        } else {
            this.a.J2();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@Nullable Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1559205059")) {
            iSurgeon.surgeon$dispatch("-1559205059", new Object[]{this, animator});
        }
    }
}
