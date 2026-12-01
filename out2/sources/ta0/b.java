package ta0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.CurrencyListResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends va0.a<CurrencyListResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super(xf0.a.d);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728221385")) {
            iSurgeon.surgeon$dispatch("728221385", new Object[]{this, str});
        } else {
            putRequest("_lang", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848833122")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1848833122", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "654330088")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("654330088", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208724944")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1208724944", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
