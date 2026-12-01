package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.lazada.msg.ui.data.model.CardType;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends SchedulerConfig.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f43009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<SchedulerConfig.Flag> f43010c;

    public b(long j12, long j13, Set set) {
        this.f43008a = j12;
        this.f43009b = j13;
        this.f43010c = set;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.a
    public final long a() {
        return this.f43008a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.a
    public final Set<SchedulerConfig.Flag> b() {
        return this.f43010c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.a
    public final long c() {
        return this.f43009b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.a)) {
            return false;
        }
        SchedulerConfig.a aVar = (SchedulerConfig.a) obj;
        return this.f43008a == aVar.a() && this.f43009b == aVar.c() && this.f43010c.equals(aVar.b());
    }

    public final int hashCode() {
        long j12 = this.f43008a;
        int i12 = (((int) (j12 ^ (j12 >>> 32))) ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j13 = this.f43009b;
        return this.f43010c.hashCode() ^ ((i12 ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM);
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f43008a + ", maxAllowedDelay=" + this.f43009b + ", flags=" + this.f43010c + "}";
    }
}
