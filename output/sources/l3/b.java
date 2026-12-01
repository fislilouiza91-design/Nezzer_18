package l3;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f60457c = new b(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Future<?> f60458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f60459b;

    public b(Future<?> future, String str) {
        this.f60458a = future;
        this.f60459b = str;
    }

    @Override // l3.a
    public final void cancel() {
        Future<?> future = this.f60458a;
        if (future != null) {
            ALog.f("awcn.FutureCancelable", "cancel request", this.f60459b, new Object[0]);
            future.cancel(true);
        }
    }
}
