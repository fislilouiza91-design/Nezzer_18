package q71;

import com.aliexpress.turtle.base.pojo.WindowCallbackFixStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Runnable {
    public final /* synthetic */ WindowCallbackFixStrategy a;
    public final /* synthetic */ f b;

    public d(f fVar, WindowCallbackFixStrategy windowCallbackFixStrategy) {
        this.b = fVar;
        this.a = windowCallbackFixStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.g = this.a;
    }
}
