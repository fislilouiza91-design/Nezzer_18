package ha0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f54515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f54516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f54517c;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384796244")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1384796244", new Object[]{this})).booleanValue();
        }
        return this.f54515a == null;
    }
}
