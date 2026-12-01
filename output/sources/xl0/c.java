package xl0;

import com.aliexpress.module.cart.engine.utils.PdpPreloadManager;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f73225a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return PdpPreloadManager.a(this.f73225a);
    }
}
