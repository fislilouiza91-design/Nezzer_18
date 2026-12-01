package ta0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.api.pojo.CountryCurrency;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends va0.a<CountryCurrency> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public a() {
        super(xf0.a.e);
    }

    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1770480277")) {
            iSurgeon.surgeon$dispatch("1770480277", new Object[]{this, Boolean.valueOf(z)});
        } else {
            putRequest("hasSetCurrency", z ? "Y" : "N");
        }
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401291027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1401291027", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "700237907")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("700237907", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1867756987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1867756987", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
