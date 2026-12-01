package q71;

import com.aliexpress.turtle.base.pojo.ActivityManagerFixStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {
    public final /* synthetic */ ActivityManagerFixStrategy a;
    public final /* synthetic */ f b;

    public c(f fVar, ActivityManagerFixStrategy activityManagerFixStrategy) {
        this.b = fVar;
        this.a = activityManagerFixStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f = this.a;
    }
}
