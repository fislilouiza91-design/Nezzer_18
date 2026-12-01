package q71;

import com.aliexpress.turtle.base.pojo.WindowCallbackFixStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WindowCallbackFixStrategy f66292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f66293b;

    public d(f fVar, WindowCallbackFixStrategy windowCallbackFixStrategy) {
        this.f66293b = fVar;
        this.f66292a = windowCallbackFixStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66293b.f66303g = this.f66292a;
    }
}
