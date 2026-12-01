package anet.channel.strategy;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f4157a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f4158b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f4159c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f4160d = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final s f4161a = new s();
    }

    public static s c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1561514315") ? (s) iSurgeon.surgeon$dispatch("-1561514315", new Object[0]) : a.f4161a;
    }

    public final ConnProtocol a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-313568509") ? (ConnProtocol) iSurgeon.surgeon$dispatch("-313568509", new Object[]{this, str}) : (ConnProtocol) this.f4157a.get(str);
    }

    public final String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1022254608") ? (String) iSurgeon.surgeon$dispatch("-1022254608", new Object[]{this, str}) : (String) this.f4159c.get(str);
    }

    public final String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1964123421") ? (String) iSurgeon.surgeon$dispatch("1964123421", new Object[]{this, str}) : (String) this.f4158b.get(str);
    }

    public final Set<String> e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-501827687")) {
            return (Set) iSurgeon.surgeon$dispatch("-501827687", new Object[]{this, str});
        }
        if (str == null) {
            return null;
        }
        return (Set) this.f4160d.get(str);
    }

    public final void f(String str, ConnProtocol connProtocol) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124478762")) {
            iSurgeon.surgeon$dispatch("1124478762", new Object[]{this, str, connProtocol});
            return;
        }
        if (connProtocol != null) {
            this.f4157a.put(str, connProtocol);
            try {
                f fVarA = n.a();
                if (fVarA instanceof p) {
                    ((p) fVarA).f4061b.f4001c.i(str, connProtocol);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void g(String str, String str2, ConnProtocol connProtocol) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-127478540")) {
            iSurgeon.surgeon$dispatch("-127478540", new Object[]{this, str, str2, connProtocol});
        } else if (connProtocol != null) {
            this.f4158b.put(str, str2);
            f(str, connProtocol);
        }
    }

    public final void h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203374649")) {
            iSurgeon.surgeon$dispatch("203374649", new Object[]{this, str, str2});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f4160d;
        Set copyOnWriteArraySet = (Set) concurrentHashMap.get(str);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet();
            concurrentHashMap.put(str, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(str2);
        ALog.f("awcn.StrategyTemplate", "registerUnionHostPathStrategy", null, "host", str, "path", str2);
    }
}
