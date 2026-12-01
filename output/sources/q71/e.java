package q71;

import com.aliexpress.turtle.base.pojo.MemoryStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MemoryStrategy f66294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f66295b;

    public e(f fVar, MemoryStrategy memoryStrategy) {
        this.f66295b = fVar;
        this.f66294a = memoryStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66295b.f66304h = this.f66294a;
    }
}
