package j6;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14215e;

    public c() {
        this.f14209b = "AHE_EVENT_PIPELINE_SCHEDULE";
    }

    @Override // j6.a
    public final boolean a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890703552")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("890703552", new Object[]{this, cVar})).booleanValue();
        }
        if (this.f14213c != cVar.f14213c) {
            return false;
        }
        return super.a(cVar);
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062869035")) {
            return (String) iSurgeon.surgeon$dispatch("-2062869035", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("AHEPipelineScheduleEvent{stage=");
        sb2.append(this.f14213c);
        sb2.append(", sender=");
        sb2.append(this.f14208a);
        sb2.append(", eventName='");
        return a0.b(sb2, this.f14209b, "', args=null}");
    }
}
