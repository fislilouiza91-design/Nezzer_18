package hc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f13737a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static volatile AtomicBoolean f13738b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final CopyOnWriteArrayList<d> f13739c = new CopyOnWriteArrayList<>();

    public final synchronized void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827178782")) {
            iSurgeon.surgeon$dispatch("1827178782", new Object[]{this});
            return;
        }
        f13738b.set(false);
        CopyOnWriteArrayList<d> copyOnWriteArrayList = f13739c;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((d) it.next()).u();
            }
        }
        f13739c.clear();
    }

    public final synchronized void b(@NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063063612")) {
            iSurgeon.surgeon$dispatch("1063063612", new Object[]{this, dVar});
            return;
        }
        i.f(dVar, "requestTask");
        CopyOnWriteArrayList<d> copyOnWriteArrayList = f13739c;
        if (!copyOnWriteArrayList.contains(dVar)) {
            copyOnWriteArrayList.add(dVar);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499816249")) {
            iSurgeon.surgeon$dispatch("1499816249", new Object[]{this});
        } else {
            f13738b.set(true);
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831608807") ? ((Boolean) iSurgeon.surgeon$dispatch("-831608807", new Object[]{this})).booleanValue() : f13738b.get();
    }
}
