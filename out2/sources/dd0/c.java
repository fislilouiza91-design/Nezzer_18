package dd0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.monitor.blockcanary.LooperMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList<e> a = new ArrayList<>();

    @Nullable
    public ed0.d.a.C0109a b;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(@NotNull d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "417788368")) {
                iSurgeon.surgeon$dispatch("417788368", new Object[]{this, dVar});
                return;
            }
            c cVar = c.this;
            ed0.d.a.C0109a c0109a = cVar.b;
            dVar.i(c0109a == null ? null : c0109a.a());
            Iterator<e> it = cVar.a.iterator();
            while (it.hasNext()) {
                it.next().a(dVar);
            }
        }
    }

    public final void a(@NotNull ed0.d.a.C0109a c0109a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1831737993")) {
            iSurgeon.surgeon$dispatch("-1831737993", new Object[]{this, c0109a});
        } else {
            this.b = c0109a;
        }
    }

    public final void b(@NotNull ed0.d.a.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544444649")) {
            iSurgeon.surgeon$dispatch("-544444649", new Object[]{this, bVar});
            return;
        }
        ArrayList<e> arrayList = this.a;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415296527")) {
            iSurgeon.surgeon$dispatch("415296527", new Object[]{this});
            return;
        }
        LooperMonitor looperMonitor = LooperMonitor.a;
        looperMonitor.d();
        looperMonitor.e(new a());
    }
}
