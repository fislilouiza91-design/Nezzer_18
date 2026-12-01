package q71;

import com.aliexpress.turtle.base.pojo.ActivityManagerFixStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityManagerFixStrategy f66290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f66291b;

    public c(f fVar, ActivityManagerFixStrategy activityManagerFixStrategy) {
        this.f66291b = fVar;
        this.f66290a = activityManagerFixStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66291b.f66302f = this.f66290a;
    }
}
