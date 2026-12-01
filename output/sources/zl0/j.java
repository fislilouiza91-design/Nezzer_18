package zl0;

import android.view.animation.Animation;
import android.widget.ProgressBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class j implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f75497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f75498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f75499c;

    public j(ProgressBar progressBar, int i12, float f12) {
        this.f75497a = progressBar;
        this.f75498b = i12;
        this.f75499c = f12;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(@Nullable Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233704855")) {
            iSurgeon.surgeon$dispatch("-233704855", new Object[]{this, animation});
        } else {
            this.f75497a.setProgress((int) Math.ceil(this.f75499c));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(@Nullable Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-671954837")) {
            iSurgeon.surgeon$dispatch("-671954837", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(@Nullable Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1538101122")) {
            iSurgeon.surgeon$dispatch("1538101122", new Object[]{this, animation});
        } else {
            this.f75497a.setProgress(this.f75498b);
        }
    }
}
