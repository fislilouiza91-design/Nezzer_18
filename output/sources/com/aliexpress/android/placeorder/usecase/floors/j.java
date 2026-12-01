package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kv1.a<Long> f24808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Long f24809c;

    public j(int i12) {
        SemiAddressClickThrottle$1 nowProvider = new kv1.a<Long>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SemiAddressClickThrottle$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Long invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1510362009") ? (Long) iSurgeon.surgeon$dispatch("1510362009", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
            }
        };
        kotlin.jvm.internal.i.f(nowProvider, "nowProvider");
        this.f24807a = 500L;
        this.f24808b = nowProvider;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263712292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("263712292", new Object[]{this})).booleanValue();
        }
        long jLongValue = this.f24808b.invoke().longValue();
        Long l12 = this.f24809c;
        if (l12 != null && jLongValue - l12.longValue() < this.f24807a) {
            return false;
        }
        this.f24809c = Long.valueOf(jLongValue);
        return true;
    }
}
