package y51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f73900c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f73901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IAppConfig f73902b;

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-916320766") ? (c) iSurgeon.surgeon$dispatch("-916320766", new Object[0]) : f73900c;
    }

    public final IAppConfig a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-277319708") ? (IAppConfig) iSurgeon.surgeon$dispatch("-277319708", new Object[]{this}) : this.f73902b;
    }

    public final d c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1852494233") ? (d) iSurgeon.surgeon$dispatch("1852494233", new Object[]{this}) : this.f73901a;
    }

    public final synchronized void d(d dVar, IAppConfig iAppConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960259967")) {
            iSurgeon.surgeon$dispatch("1960259967", new Object[]{this, dVar, iAppConfig});
        } else {
            this.f73901a = dVar;
            this.f73902b = iAppConfig;
        }
    }
}
