package l3;

import anet.channel.util.ALog;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f14509c = new b(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Future<?> f14510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14511b;

    public b(Future<?> future, String str) {
        this.f14510a = future;
        this.f14511b = str;
    }

    @Override // l3.a
    public final void cancel() {
        Future<?> future = this.f14510a;
        if (future != null) {
            ALog.f("awcn.FutureCancelable", "cancel request", this.f14511b, new Object[0]);
            future.cancel(true);
        }
    }
}
