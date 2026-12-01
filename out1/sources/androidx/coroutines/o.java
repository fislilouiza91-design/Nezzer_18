package androidx.coroutines;

import android.view.Choreographer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewDataBinding f2256a;

    public o(ViewDataBinding viewDataBinding) {
        this.f2256a = viewDataBinding;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f2256a.f2221a.run();
    }
}
