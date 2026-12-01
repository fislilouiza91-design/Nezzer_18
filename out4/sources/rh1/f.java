package rh1;

import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import com.google.android.play.core.splitinstall.internal.x;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements com.google.android.datatransport.runtime.dagger.internal.b<SchedulerConfig> {
    public final Object get() {
        x xVar = new x();
        HashMap map = new HashMap();
        Priority priority = Priority.DEFAULT;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(priority, new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(30000L, 86400000L, set));
        Priority priority2 = Priority.HIGHEST;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(priority2, new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(1000L, 86400000L, set));
        Priority priority3 = Priority.VERY_LOW;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig.Flag.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(priority3, new com.google.android.datatransport.runtime.scheduling.jobscheduling.b(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < Priority.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(xVar, map);
    }
}
