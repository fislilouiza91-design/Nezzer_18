package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.a
    public final boolean a(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967627990")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1967627990", new Object[]{this, obj, obj2})).booleanValue();
        }
        if (obj == null || obj2 == null || !(obj instanceof String)) {
            return false;
        }
        return d.f(obj).contains(d.f(obj2));
    }

    @Override // au.a
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1531756458") ? (String) iSurgeon.surgeon$dispatch("-1531756458", new Object[]{this}) : "$ct";
    }
}
