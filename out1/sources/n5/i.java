package n5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f14865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f14867c;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635129157")) {
            return (String) iSurgeon.surgeon$dispatch("1635129157", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f14867c == 2 ? ">" : " ");
        String str = this.f14866b;
        short s10 = this.f14865a;
        if (s10 == 1) {
            sb2.append(".");
            sb2.append(str);
        } else if (s10 != 2) {
            sb2.append(str);
        } else {
            sb2.append(":");
            sb2.append(str);
        }
        return sb2.toString();
    }
}
