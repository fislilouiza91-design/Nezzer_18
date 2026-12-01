package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.a
    public final boolean a(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022430119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2022430119", new Object[]{this, obj, obj2})).booleanValue();
        }
        if (obj == null || obj2 == null || !(obj instanceof String)) {
            return false;
        }
        return d.f(obj).matches(d.f(obj2));
    }

    @Override // au.a
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "755817991") ? (String) iSurgeon.surgeon$dispatch("755817991", new Object[]{this}) : "$re";
    }
}
