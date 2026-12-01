package q71;

import com.aliexpress.turtle.base.pojo.ActivityStackStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {
    public final /* synthetic */ ActivityStackStrategy a;
    public final /* synthetic */ f b;

    public b(f fVar, ActivityStackStrategy activityStackStrategy) {
        this.b = fVar;
        this.a = activityStackStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.e = this.a;
    }
}
