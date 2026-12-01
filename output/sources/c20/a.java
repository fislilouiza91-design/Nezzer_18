package c20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import com.aliexpress.android.aesearch.srp.util.pool.TaskState;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Comparable<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final AtomicInteger f6329g = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TaskPriority f6331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f6332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Runnable f6333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final AtomicReference<TaskState> f6334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f6335f;

    public a(int i12, @NotNull TaskPriority priority, @Nullable String str, @NotNull Runnable runnable) {
        i.f(priority, "priority");
        this.f6330a = i12;
        this.f6331b = priority;
        this.f6332c = str;
        this.f6333d = runnable;
        this.f6334e = new AtomicReference<>(TaskState.QUEUED);
        this.f6335f = f6329g.getAndIncrement();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NotNull a other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225431225")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-225431225", new Object[]{this, other})).intValue();
        }
        i.f(other, "other");
        int value = this.f6331b.getValue() - other.f6331b.getValue();
        return value != 0 ? value : this.f6335f - other.f6335f;
    }

    @NotNull
    public final Runnable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752366822") ? (Runnable) iSurgeon.surgeon$dispatch("-1752366822", new Object[]{this}) : this.f6333d;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "882300584") ? ((Integer) iSurgeon.surgeon$dispatch("882300584", new Object[]{this})).intValue() : this.f6330a;
    }

    @NotNull
    public final TaskPriority h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1031328760") ? (TaskPriority) iSurgeon.surgeon$dispatch("1031328760", new Object[]{this}) : this.f6331b;
    }

    @NotNull
    public final AtomicReference<TaskState> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1290077926") ? (AtomicReference) iSurgeon.surgeon$dispatch("1290077926", new Object[]{this}) : this.f6334e;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1277176288") ? (String) iSurgeon.surgeon$dispatch("1277176288", new Object[]{this}) : this.f6332c;
    }
}
