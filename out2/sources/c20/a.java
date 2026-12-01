package c20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import com.aliexpress.android.aesearch.srp.util.pool.TaskState;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Comparable<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AtomicInteger g = new AtomicInteger(0);
    public final int a;

    @NotNull
    public final TaskPriority b;

    @Nullable
    public final String c;

    @NotNull
    public final Runnable d;

    @NotNull
    public final AtomicReference<TaskState> e;
    public final int f;

    public a(int i, @NotNull TaskPriority taskPriority, @Nullable String str, @NotNull Runnable runnable) {
        i.f(taskPriority, "priority");
        this.a = i;
        this.b = taskPriority;
        this.c = str;
        this.d = runnable;
        this.e = new AtomicReference<>(TaskState.QUEUED);
        this.f = g.getAndIncrement();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225431225")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-225431225", new Object[]{this, aVar})).intValue();
        }
        i.f(aVar, CyPrCtPickerV2ResultParams.TYPE_OTHER);
        int value = this.b.getValue() - aVar.b.getValue();
        return value != 0 ? value : this.f - aVar.f;
    }

    @NotNull
    public final Runnable b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1752366822") ? (Runnable) iSurgeon.surgeon$dispatch("-1752366822", new Object[]{this}) : this.d;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "882300584") ? ((Integer) iSurgeon.surgeon$dispatch("882300584", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final TaskPriority h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1031328760") ? (TaskPriority) iSurgeon.surgeon$dispatch("1031328760", new Object[]{this}) : this.b;
    }

    @NotNull
    public final AtomicReference<TaskState> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1290077926") ? (AtomicReference) iSurgeon.surgeon$dispatch("1290077926", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1277176288") ? (String) iSurgeon.surgeon$dispatch("1277176288", new Object[]{this}) : this.c;
    }
}
