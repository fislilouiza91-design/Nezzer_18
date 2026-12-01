package io.reactivex.internal.schedulers;

import io.reactivex.annotations.NonNull;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d extends r {
    public static final RxThreadFactory c = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    public final RxThreadFactory b = c;

    @Override // uu1.r
    @NonNull
    public final r.c a() {
        return new e(this.b);
    }
}
