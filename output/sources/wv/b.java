package wv;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import vv.c;
import vv.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<c> f72518a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f72519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f72520c;

    @Override // vv.d
    public final void a(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555653390")) {
            iSurgeon.surgeon$dispatch("555653390", new Object[]{this, cVar});
        } else if (this.f72518a.addIfAbsent(cVar)) {
            cVar.a(this.f72519b, this.f72520c);
        }
    }

    @Override // vv.d
    public final void b(@NotNull c listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064861269")) {
            iSurgeon.surgeon$dispatch("1064861269", new Object[]{this, listener});
        } else {
            i.f(listener, "listener");
            this.f72518a.remove(listener);
        }
    }

    public final void c(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316686570")) {
            iSurgeon.surgeon$dispatch("-316686570", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i12 == this.f72519b && i13 == this.f72520c) {
            return;
        }
        this.f72519b = i12;
        this.f72520c = i13;
        Iterator<c> it = this.f72518a.iterator();
        while (it.hasNext()) {
            it.next().a(i12, i13);
        }
    }
}
