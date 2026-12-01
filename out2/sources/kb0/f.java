package kb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class f extends va0.a<g> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public f() {
        super("StoreAndProductTrace", "mtop.aliexpress.traffic.trace.crossTrace", "1.0", NetType.POST);
    }

    public final void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "532337798")) {
            iSurgeon.surgeon$dispatch("532337798", new Object[]{this, null});
        } else {
            putRequest("itemId", (String) null);
        }
    }

    public final void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2072394406")) {
            iSurgeon.surgeon$dispatch("-2072394406", new Object[]{this, str});
        } else {
            putRequest("sellerId", str);
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513779361")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1513779361", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-171527163")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-171527163", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206824339")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-206824339", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void setAffiliateParameter(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-646705032")) {
            iSurgeon.surgeon$dispatch("-646705032", new Object[]{this, str});
        } else {
            putRequest("affiliateParameter", str);
        }
    }
}
