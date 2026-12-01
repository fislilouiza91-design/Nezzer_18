package ub0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = false;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: ub0.a$a, reason: collision with other inner class name */
    public static class C0216a {
        public static final a a = new a();
    }

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "448696475") ? (a) iSurgeon.surgeon$dispatch("448696475", new Object[0]) : C0216a.a;
    }

    public final com.ahe.android.hybridengine.b a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1505100321") ? (com.ahe.android.hybridengine.b) iSurgeon.surgeon$dispatch("-1505100321", new Object[]{this, str}) : (com.ahe.android.hybridengine.b) this.b.get(str);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1013249723") ? ((Boolean) iSurgeon.surgeon$dispatch("-1013249723", new Object[]{this})).booleanValue() : this.a;
    }

    public final void d(String str, com.ahe.android.hybridengine.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967121348")) {
            iSurgeon.surgeon$dispatch("-967121348", new Object[]{this, str, bVar});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        if (concurrentHashMap.get(str) == null) {
            concurrentHashMap.put(str, bVar);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553949287")) {
            iSurgeon.surgeon$dispatch("-1553949287", new Object[]{this, Boolean.TRUE});
        } else {
            this.a = true;
        }
    }
}
