package com.huawei.hms.framework.network.grs.g.k;

import android.os.SystemClock;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future<com.huawei.hms.framework.network.grs.g.d> f47156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47157b = SystemClock.elapsedRealtime();

    public b(Future<com.huawei.hms.framework.network.grs.g.d> future) {
        this.f47156a = future;
    }

    public Future<com.huawei.hms.framework.network.grs.g.d> a() {
        return this.f47156a;
    }

    public boolean b() {
        return SystemClock.elapsedRealtime() - this.f47157b <= 300000;
    }
}
