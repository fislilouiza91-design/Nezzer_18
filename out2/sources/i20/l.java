package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class l extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public l() {
        super(e.e);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488683200")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1488683200", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2094898182")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2094898182", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-303677970")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-303677970", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
