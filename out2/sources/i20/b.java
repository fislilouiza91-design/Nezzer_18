package i20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class b extends va0.a<String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public b() {
        super(e.b);
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707167868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-707167868", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean isMtopForce() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484090740")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1484090740", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean isResponseTrackToTLog() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1334292670")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1334292670", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-278467798")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-278467798", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
