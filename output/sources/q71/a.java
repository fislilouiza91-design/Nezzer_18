package q71;

import com.aliexpress.turtle.base.pojo.AopStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AopStrategy f66286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f66287b;

    public a(f fVar, AopStrategy aopStrategy) {
        this.f66287b = fVar;
        this.f66286a = aopStrategy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66287b.f66300d = this.f66286a;
    }
}
