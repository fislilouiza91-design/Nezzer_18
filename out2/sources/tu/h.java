package tu;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ i a;

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-363311129")) {
            iSurgeon.surgeon$dispatch("-363311129", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988957864")) {
            iSurgeon.surgeon$dispatch("988957864", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
            this.a.d.setVisibility(8);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950264486")) {
            iSurgeon.surgeon$dispatch("1950264486", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-243666943")) {
            iSurgeon.surgeon$dispatch("-243666943", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        i iVar = this.a;
        iVar.d.setVisibility(0);
        iVar.e.setVisibility(0);
    }
}
