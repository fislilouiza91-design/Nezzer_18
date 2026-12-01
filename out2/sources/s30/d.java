package s30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements s30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final d a = new d();
    }

    public static d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1316244855") ? (d) iSurgeon.surgeon$dispatch("1316244855", new Object[0]) : a.a;
    }

    @Override // s30.a
    public final Map<String, List<BaseConfigItem>> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "514413421") ? (Map) iSurgeon.surgeon$dispatch("514413421", new Object[]{this}) : y20.a.X().q();
    }

    @Override // s30.a
    public final void b(CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-869168187")) {
            iSurgeon.surgeon$dispatch("-869168187", new Object[]{this, copyOnWriteArrayList});
        }
    }

    @Override // s30.a
    public final List<String> getDirectlyBlackList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "17016475") ? (List) iSurgeon.surgeon$dispatch("17016475", new Object[]{this}) : y20.a.X().A();
    }
}
