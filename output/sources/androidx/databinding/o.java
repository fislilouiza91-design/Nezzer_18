package androidx.databinding;

import android.view.Choreographer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewDataBinding f2784a;

    public o(ViewDataBinding viewDataBinding) {
        this.f2784a = viewDataBinding;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j12) {
        this.f2784a.f2749a.run();
    }
}
