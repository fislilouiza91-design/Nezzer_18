package q71;

import com.aliexpress.turtle.base.pojo.MemoryStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {
    public final /* synthetic */ MemoryStrategy a;
    public final /* synthetic */ f b;

    public e(f fVar, MemoryStrategy memoryStrategy) {
        this.b = fVar;
        this.a = memoryStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.h = this.a;
    }
}
