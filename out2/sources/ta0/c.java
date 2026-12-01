package ta0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.TraceRouteReportResult;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class c extends va0.a<TraceRouteReportResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] a = {"trReport", "tr.trReport", "100", NetType.POST};

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475553229")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-475553229", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837382299")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("837382299", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
