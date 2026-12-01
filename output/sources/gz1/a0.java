package gz1;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f54201a = new z(false, new byte[0], 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f54202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference<z>[] f54203c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f54202b = iHighestOneBit;
        AtomicReference<z>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i12 = 0; i12 < iHighestOneBit; i12++) {
            atomicReferenceArr[i12] = new AtomicReference<>();
        }
        f54203c = atomicReferenceArr;
    }

    @JvmStatic
    public static final void a(@NotNull z segment) {
        kotlin.jvm.internal.i.f(segment, "segment");
        if (segment.f54269f != null || segment.f54270g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f54267d) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.i.e(threadCurrentThread, "Thread.currentThread()");
        AtomicReference<z> atomicReference = f54203c[(int) (threadCurrentThread.getId() & (((long) f54202b) - 1))];
        z zVar = atomicReference.get();
        if (zVar == f54201a) {
            return;
        }
        int i12 = zVar != null ? zVar.f54266c : 0;
        if (i12 >= 65536) {
            return;
        }
        segment.f54269f = zVar;
        segment.f54265b = 0;
        segment.f54266c = i12 + 8192;
        while (!atomicReference.compareAndSet(zVar, segment)) {
            if (atomicReference.get() != zVar) {
                segment.f54269f = null;
                return;
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final z b() {
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.jvm.internal.i.e(threadCurrentThread, "Thread.currentThread()");
        AtomicReference<z> atomicReference = f54203c[(int) (threadCurrentThread.getId() & (((long) f54202b) - 1))];
        z zVar = f54201a;
        z andSet = atomicReference.getAndSet(zVar);
        if (andSet == zVar) {
            return new z();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new z();
        }
        atomicReference.set(andSet.f54269f);
        andSet.f54269f = null;
        andSet.f54266c = 0;
        return andSet;
    }
}
