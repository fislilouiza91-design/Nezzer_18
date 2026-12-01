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

    @NotNull
    public final CopyOnWriteArrayList<c> a = new CopyOnWriteArrayList<>();
    public volatile int b;
    public volatile int c;

    @Override // vv.d
    public final void a(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "555653390")) {
            iSurgeon.surgeon$dispatch("555653390", new Object[]{this, cVar});
        } else if (this.a.addIfAbsent(cVar)) {
            cVar.a(this.b, this.c);
        }
    }

    @Override // vv.d
    public final void b(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1064861269")) {
            iSurgeon.surgeon$dispatch("1064861269", new Object[]{this, cVar});
        } else {
            i.f(cVar, "listener");
            this.a.remove(cVar);
        }
    }

    public final void c(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316686570")) {
            iSurgeon.surgeon$dispatch("-316686570", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (i < 0) {
            i = 0;
        }
        if (i == this.b && i2 == this.c) {
            return;
        }
        this.b = i;
        this.c = i2;
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(i, i2);
        }
    }
}
