package anet.channel.strategy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4029a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4030b = false;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "165917880")) {
            return (String) iSurgeon.surgeon$dispatch("165917880", new Object[]{this});
        }
        return this.f4029a ? "ConnEvent#Success" : "ConnEvent#Fail";
    }
}
