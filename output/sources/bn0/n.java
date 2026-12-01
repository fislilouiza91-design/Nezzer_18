package bn0;

import android.graphics.drawable.AnimationDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f6023a;

    public n(o oVar) {
        this.f6023a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f6023a;
        oVar.f6033j = (AnimationDrawable) oVar.f6025b.getDrawable();
        oVar.f6033j.stop();
        oVar.f6033j.start();
    }
}
