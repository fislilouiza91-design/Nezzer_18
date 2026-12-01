package dh0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final q f51348b = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<String, Object> f51347a = new ConcurrentHashMap<>();

    @NotNull
    public final Map<String, Object> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1006402035") ? (Map) iSurgeon.surgeon$dispatch("-1006402035", new Object[]{this}) : f51347a;
    }

    public final void b(@NotNull Object obj, @NotNull String taskName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499867560")) {
            iSurgeon.surgeon$dispatch("1499867560", new Object[]{this, taskName, obj});
        } else {
            kotlin.jvm.internal.i.f(taskName, "taskName");
            f51347a.put(taskName, obj);
        }
    }

    public final void c(long j12, long j13, @NotNull String taskName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735376392")) {
            iSurgeon.surgeon$dispatch("1735376392", new Object[]{this, taskName, Long.valueOf(j12), Long.valueOf(j13)});
            return;
        }
        kotlin.jvm.internal.i.f(taskName, "taskName");
        String strConcat = taskName.concat("Cost");
        ConcurrentHashMap<String, Object> concurrentHashMap = f51347a;
        if (!concurrentHashMap.contains(strConcat) && j13 >= j12) {
            concurrentHashMap.put(strConcat, Long.valueOf(j13 - j12));
        }
        String strConcat2 = taskName.concat("Start");
        if (!concurrentHashMap.contains(strConcat2)) {
            concurrentHashMap.put(strConcat2, Long.valueOf(j12));
        }
        String strConcat3 = taskName.concat("End");
        if (concurrentHashMap.contains(strConcat3)) {
            return;
        }
        concurrentHashMap.put(strConcat3, Long.valueOf(j13));
    }

    public final void d(@NotNull String taskName, long j12, long j13, long j14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1509992154")) {
            iSurgeon.surgeon$dispatch("1509992154", new Object[]{this, taskName, Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14)});
            return;
        }
        kotlin.jvm.internal.i.f(taskName, "taskName");
        String strConcat = taskName.concat("ThreadCost");
        ConcurrentHashMap<String, Object> concurrentHashMap = f51347a;
        if (!concurrentHashMap.contains(strConcat)) {
            concurrentHashMap.put(strConcat, Long.valueOf(j14));
        }
        c(j12, j13, taskName);
    }
}
