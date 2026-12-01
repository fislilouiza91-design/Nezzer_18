package dp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ConcurrentHashMap<Class<? extends k>, k> a = new ConcurrentHashMap<>();

    public static class a {
        public static final m a = new m();
    }

    public static m a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-289603413") ? (m) iSurgeon.surgeon$dispatch("-289603413", new Object[0]) : a.a;
    }

    public final <T extends k> T b(Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289151728")) {
            return (T) iSurgeon.surgeon$dispatch("-1289151728", new Object[]{this, cls});
        }
        ConcurrentHashMap<Class<? extends k>, k> concurrentHashMap = this.a;
        e eVar = (T) concurrentHashMap.get(cls);
        if (eVar != null) {
            return eVar;
        }
        if (cls == j.class) {
            eVar = new d();
        } else if (cls == g.class) {
            eVar = new dp1.a();
        } else if (cls == l.class) {
            eVar = new f();
        } else if (cls == i.class) {
            eVar = new c();
        } else if (cls == h.class) {
            eVar = new b();
        } else if (cls == gn1.f.class) {
            eVar = new e();
        }
        concurrentHashMap.put((Class<? extends k>) cls, eVar);
        return eVar;
    }

    public final void c(Class cls, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1459359418")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1459359418", new Object[]{this, cls, kVar})).getClass();
        } else {
            this.a.put(cls, kVar);
        }
    }
}
