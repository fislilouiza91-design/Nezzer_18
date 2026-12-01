package s30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.Event;
import com.aliexpress.android.globalhouyi.trigger.FutureEvent;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final f a = new f();
    }

    public static f g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "94104375") ? (f) iSurgeon.surgeon$dispatch("94104375", new Object[0]) : a.a;
    }

    @Override // s30.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944317374")) {
            iSurgeon.surgeon$dispatch("944317374", new Object[]{this});
        } else {
            y20.a.X().o();
        }
    }

    @Override // s30.b
    public final List<Event> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-322509536") ? (List) iSurgeon.surgeon$dispatch("-322509536", new Object[]{this}) : y20.a.X().U();
    }

    @Override // s30.b
    public final List<FutureEvent> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552142094") ? (List) iSurgeon.surgeon$dispatch("-1552142094", new Object[]{this}) : y20.a.X().V();
    }

    @Override // s30.b
    public final void d(FutureEvent futureEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "716464319")) {
            iSurgeon.surgeon$dispatch("716464319", new Object[]{this, futureEvent});
        } else {
            y20.a.X().e(futureEvent);
        }
    }

    @Override // s30.b
    public final void e(FutureEvent futureEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501699194")) {
            iSurgeon.surgeon$dispatch("-1501699194", new Object[]{this, futureEvent});
        } else {
            y20.a.X().v0(futureEvent);
        }
    }

    @Override // s30.b
    public final void f(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1441195052")) {
            iSurgeon.surgeon$dispatch("-1441195052", new Object[]{this, event});
        } else {
            y20.a.X().d(event);
        }
    }
}
