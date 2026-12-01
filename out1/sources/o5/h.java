package o5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f15034b;

    public final Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398927332")) {
            return (h) iSurgeon.surgeon$dispatch("-1398927332", new Object[]{this});
        }
        h hVar = new h();
        hVar.f15033a = this.f15033a;
        hVar.f15034b = this.f15034b;
        return hVar;
    }
}
