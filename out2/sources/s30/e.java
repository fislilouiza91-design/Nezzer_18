package s30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.FutureEvent;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public CopyOnWriteArrayList a;
    public CopyOnWriteArrayList b;

    public static class a {
        public static final e a;

        static {
            e eVar = new e();
            eVar.a = new CopyOnWriteArrayList();
            eVar.b = new CopyOnWriteArrayList();
            a = eVar;
        }
    }

    public static b g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1885994171")) {
            return (b) iSurgeon.surgeon$dispatch("-1885994171", new Object[0]);
        }
        return (PopLayer.m() == null || PopLayer.m().x()) ? a.a : f.g();
    }

    @Override // s30.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945422372")) {
            iSurgeon.surgeon$dispatch("1945422372", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    @Override // s30.b
    public final List<Event> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "236409978") ? (List) iSurgeon.surgeon$dispatch("236409978", new Object[]{this}) : this.a;
    }

    @Override // s30.b
    public final List<FutureEvent> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1257017768") ? (List) iSurgeon.surgeon$dispatch("-1257017768", new Object[]{this}) : this.b;
    }

    @Override // s30.b
    public final void d(FutureEvent futureEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883179483")) {
            iSurgeon.surgeon$dispatch("-883179483", new Object[]{this, futureEvent});
        } else {
            this.b.add(futureEvent);
        }
    }

    @Override // s30.b
    public final void e(FutureEvent futureEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466911840")) {
            iSurgeon.surgeon$dispatch("466911840", new Object[]{this, futureEvent});
        } else {
            this.b.remove(futureEvent);
        }
    }

    @Override // s30.b
    public final void f(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1698614098")) {
            iSurgeon.surgeon$dispatch("-1698614098", new Object[]{this, event});
        } else {
            this.a.add(event);
        }
    }
}
