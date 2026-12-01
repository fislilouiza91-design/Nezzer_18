package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class j extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public j() {
        super(e.d);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1905147857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1905147857", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540950601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-540950601", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "514171679")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("514171679", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
