package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@AutoValue
public abstract class SchedulerConfig {

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    @AutoValue
    public static abstract class a {
        public abstract long a();

        public abstract Set<Flag> b();

        public abstract long c();
    }

    public abstract vh1.a a();

    public final long b(Priority priority, long j12, int i12) {
        long jC = j12 - a().c();
        a aVar = c().get(priority);
        long jA = aVar.a();
        int i13 = i12 - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i13) * jA * Math.max(1.0d, Math.log(10000.0d) / Math.log((jA > 1 ? jA : 2L) * ((long) i13)))), jC), aVar.c());
    }

    public abstract Map<Priority, a> c();
}
