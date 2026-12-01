package com.aliexpress.android.placeorder.usecase.floors;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final long a;

    @NotNull
    public final kv1.a<Long> b;

    @Nullable
    public Long c;

    public j(int i) {
        SemiAddressClickThrottle$1 semiAddressClickThrottle$1 = new kv1.a<Long>() { // from class: com.aliexpress.android.placeorder.usecase.floors.SemiAddressClickThrottle$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Long m925invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1510362009") ? (Long) iSurgeon.surgeon$dispatch("1510362009", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
            }
        };
        kotlin.jvm.internal.i.f(semiAddressClickThrottle$1, "nowProvider");
        this.a = 500L;
        this.b = semiAddressClickThrottle$1;
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263712292")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("263712292", new Object[]{this})).booleanValue();
        }
        long jLongValue = ((Number) this.b.invoke()).longValue();
        Long l = this.c;
        if (l != null && jLongValue - l.longValue() < this.a) {
            return false;
        }
        this.c = Long.valueOf(jLongValue);
        return true;
    }
}
