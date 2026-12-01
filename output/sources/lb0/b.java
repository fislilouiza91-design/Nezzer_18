package lb0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f60646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60647c;

    public b(String str, String str2, String str3) {
        this.f60645a = str;
        this.f60646b = str2;
        this.f60647c = str3;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "771288929")) {
            return (String) iSurgeon.surgeon$dispatch("771288929", new Object[]{this});
        }
        return this.f60645a + "," + this.f60646b + "," + this.f60647c;
    }
}
