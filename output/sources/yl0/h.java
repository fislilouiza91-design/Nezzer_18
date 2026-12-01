package yl0;

import android.view.animation.Animation;
import android.widget.ProgressBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f74566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f74567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f74568c;

    public h(ProgressBar progressBar, int i12, float f12) {
        this.f74566a = progressBar;
        this.f74567b = i12;
        this.f74568c = f12;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(@Nullable Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284310698")) {
            iSurgeon.surgeon$dispatch("1284310698", new Object[]{this, animation});
        } else {
            this.f74566a.setProgress((int) Math.ceil(this.f74568c));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(@Nullable Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "818725002")) {
            iSurgeon.surgeon$dispatch("818725002", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(@Nullable Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62166915")) {
            iSurgeon.surgeon$dispatch("62166915", new Object[]{this, animation});
        } else {
            this.f74566a.setProgress(this.f74567b);
        }
    }
}
