package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class i extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public i() {
        super(e.c);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1847855285")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1847855285", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014134043")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2014134043", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1070209155")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1070209155", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
