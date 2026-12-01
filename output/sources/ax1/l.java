package ax1;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nWorkQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n+ 2 Tasks.kt\nkotlinx/coroutines/scheduling/TasksKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueueKt\n*L\n1#1,255:1\n93#2:256\n93#2:257\n93#2:258\n93#2:261\n93#2:262\n1#3:259\n25#4:260\n*S KotlinDebug\n*F\n+ 1 WorkQueue.kt\nkotlinx/coroutines/scheduling/WorkQueue\n*L\n95#1:256\n162#1:257\n185#1:258\n205#1:261\n249#1:262\n205#1:260\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f5324b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f5325c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f5326d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f5327e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicReferenceArray<g> f5328a = new AtomicReferenceArray<>(128);

    @Volatile
    private volatile int blockingTasksInBuffer;

    @Volatile
    private volatile int consumerIndex;

    @Volatile
    @Nullable
    private volatile Object lastScheduledTask;

    @Volatile
    private volatile int producerIndex;

    public final g a(g gVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5325c;
        if (atomicIntegerFieldUpdater.get(this) - f5326d.get(this) == 127) {
            return gVar;
        }
        if (gVar.f5312b.f5313a == 1) {
            f5327e.incrementAndGet(this);
        }
        int i12 = atomicIntegerFieldUpdater.get(this) & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR;
        while (true) {
            AtomicReferenceArray<g> atomicReferenceArray = this.f5328a;
            if (atomicReferenceArray.get(i12) == null) {
                atomicReferenceArray.lazySet(i12, gVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final g b() {
        g andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5326d;
            int i12 = atomicIntegerFieldUpdater.get(this);
            if (i12 - f5325c.get(this) == 0) {
                return null;
            }
            int i13 = i12 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i12, i12 + 1) && (andSet = this.f5328a.getAndSet(i13, null)) != null) {
                if (andSet.f5312b.f5313a == 1) {
                    f5327e.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    public final g c(int i12, boolean z12) {
        int i13 = i12 & SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR;
        AtomicReferenceArray<g> atomicReferenceArray = this.f5328a;
        g gVar = atomicReferenceArray.get(i13);
        if (gVar != null) {
            if ((gVar.f5312b.f5313a == 1) == z12) {
                while (!atomicReferenceArray.compareAndSet(i13, gVar, null)) {
                    if (atomicReferenceArray.get(i13) != gVar) {
                    }
                }
                if (z12) {
                    f5327e.decrementAndGet(this);
                }
                return gVar;
            }
        }
        return null;
    }
}
