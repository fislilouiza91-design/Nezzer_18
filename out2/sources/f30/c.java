package f30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements f30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final c a = new c();
    }

    public static c c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-788557982") ? (c) iSurgeon.surgeon$dispatch("-788557982", new Object[0]) : a.a;
    }

    @Override // f30.a
    public final Map<String, ?> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-352411514") ? (Map) iSurgeon.surgeon$dispatch("-352411514", new Object[]{this}) : y20.a.X().s();
    }

    @Override // f30.a
    public final int b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1839684781") ? ((Integer) iSurgeon.surgeon$dispatch("1839684781", new Object[]{this, str})).intValue() : y20.a.X().W(str);
    }

    @Override // f30.a
    public final void clearPopCounts() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905629122")) {
            iSurgeon.surgeon$dispatch("-1905629122", new Object[]{this});
        } else {
            y20.a.X().n();
        }
    }

    @Override // f30.a
    public final void finishPop(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1486313808")) {
            iSurgeon.surgeon$dispatch("-1486313808", new Object[]{this, str});
        } else {
            y20.a.X().p(str);
        }
    }

    @Override // f30.a
    public final int getPopCountsFor(String str, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "229543890") ? ((Integer) iSurgeon.surgeon$dispatch("229543890", new Object[]{this, str, Integer.valueOf(i)})).intValue() : y20.a.X().Q(str, i);
    }

    @Override // f30.a
    public final Map<String, Integer> getPopCountsInfo(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "543212319") ? (Map) iSurgeon.surgeon$dispatch("543212319", new Object[]{this, list}) : y20.a.X().R(list);
    }
}
