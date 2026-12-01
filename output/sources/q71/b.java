package q71;

import com.aliexpress.turtle.base.pojo.ActivityStackStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityStackStrategy f66288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f66289b;

    public b(f fVar, ActivityStackStrategy activityStackStrategy) {
        this.f66289b = fVar;
        this.f66288a = activityStackStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66289b.f66301e = this.f66288a;
    }
}
