package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RxThreadFactory f56393c = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RxThreadFactory f56394b = f56393c;

    @Override // uu1.r
    @NonNull
    public final r.c a() {
        return new e(this.f56394b);
    }
}
