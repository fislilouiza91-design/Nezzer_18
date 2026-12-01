package q71;

import com.aliexpress.turtle.base.pojo.AopStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Runnable {
    public final /* synthetic */ AopStrategy a;
    public final /* synthetic */ f b;

    public a(f fVar, AopStrategy aopStrategy) {
        this.b = fVar;
        this.a = aopStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.d = this.a;
    }
}
