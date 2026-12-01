package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.a
    public final boolean a(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63099376")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("63099376", new Object[]{this, obj, obj2})).booleanValue();
        }
        if ((obj instanceof String) && (obj2 instanceof String)) {
            try {
                return ((String) obj2).contains((String) obj);
            } catch (Throwable th2) {
                ph.e.h("InOperator", th2, new Object[0]);
            }
        }
        return false;
    }

    @Override // au.a
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1643348560") ? (String) iSurgeon.surgeon$dispatch("1643348560", new Object[]{this}) : "$in";
    }
}
