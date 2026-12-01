package qm0;

import com.aliexpress.module.coinsdk.service.account.CoinGrantCallback;
import com.aliexpress.module.coinsdk.service.account.CoinGrantHandle;
import com.aliexpress.module.coinsdk.service.account.CoinGrantResult;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements CoinGrantHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoinGrantCallback f66632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoinGrantResult f66633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f66634c = new AtomicInteger(0);

    public d(CoinGrantCallback coinGrantCallback, CoinGrantResult coinGrantResult) {
        this.f66632a = coinGrantCallback;
        this.f66633b = coinGrantResult;
    }

    @Override // com.aliexpress.module.coinsdk.service.account.CoinGrantHandle
    public final void cancel() {
        this.f66634c.compareAndSet(0, 2);
    }
}
