package wf0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.ut.abtest.VariationSet;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "981366485") ? (a) iSurgeon.surgeon$dispatch("981366485", new Object[0]) : d.f72022c.a();
    }

    public abstract VariationSet a(String str);

    public abstract VariationSet b(String str, String str2, Map map);

    public abstract VariationSet d();
}
