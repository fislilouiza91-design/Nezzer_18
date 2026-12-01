package n5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;
import com.taobao.ju.track.impl.TrackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f62746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f62748c;

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1635129157")) {
            return (String) iSurgeon.surgeon$dispatch("1635129157", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f62748c == 2 ? ">" : " ");
        String str = this.f62747b;
        short s12 = this.f62746a;
        if (s12 == 1) {
            sb2.append(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
            sb2.append(str);
        } else if (s12 != 2) {
            sb2.append(str);
        } else {
            sb2.append(Constants.Symbol.COLON);
            sb2.append(str);
        }
        return sb2.toString();
    }
}
