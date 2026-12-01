package s30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements s30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ConcurrentHashMap a;
    public CopyOnWriteArrayList b;

    public static class a {
        public static final c a;

        static {
            c cVar = new c();
            cVar.a = new ConcurrentHashMap();
            cVar.b = new CopyOnWriteArrayList();
            a = cVar;
        }
    }

    public static s30.a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1001129289")) {
            return (s30.a) iSurgeon.surgeon$dispatch("-1001129289", new Object[0]);
        }
        return !PopLayer.m().x() ? d.c() : a.a;
    }

    @Override // s30.a
    public final Map<String, List<BaseConfigItem>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1708266003") ? (Map) iSurgeon.surgeon$dispatch("-1708266003", new Object[]{this}) : this.a;
    }

    @Override // s30.a
    public final void b(CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21388987")) {
            iSurgeon.surgeon$dispatch("-21388987", new Object[]{this, copyOnWriteArrayList});
        } else {
            this.b = copyOnWriteArrayList;
        }
    }

    @Override // s30.a
    public final List<String> getDirectlyBlackList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-314901477") ? (List) iSurgeon.surgeon$dispatch("-314901477", new Object[]{this}) : this.b;
    }
}
