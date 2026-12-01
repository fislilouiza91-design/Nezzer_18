package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.lazada.msg.ui.data.model.CardType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vh1.a f43006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f43007b;

    public a(vh1.a aVar, HashMap map) {
        this.f43006a = aVar;
        this.f43007b = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public final vh1.a a() {
        return this.f43006a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    public final Map<Priority, SchedulerConfig.a> c() {
        return this.f43007b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig)) {
            return false;
        }
        SchedulerConfig schedulerConfig = (SchedulerConfig) obj;
        return this.f43006a.equals(schedulerConfig.a()) && this.f43007b.equals(schedulerConfig.c());
    }

    public final int hashCode() {
        return ((this.f43006a.hashCode() ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f43007b.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.f43006a + ", values=" + this.f43007b + "}";
    }
}
