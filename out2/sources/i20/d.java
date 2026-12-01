package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class d extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public d() {
        super(e.a);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952016211")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-952016211", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817689479")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1817689479", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "406370529")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("406370529", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
