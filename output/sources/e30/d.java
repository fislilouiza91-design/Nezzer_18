package e30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f51895a = new d();
    }

    public static d e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1502631266") ? (d) iSurgeon.surgeon$dispatch("1502631266", new Object[0]) : a.f51895a;
    }

    @Override // e30.b
    public final Map<String, ?> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-969193658") ? (Map) iSurgeon.surgeon$dispatch("-969193658", new Object[]{this}) : y20.a.X().r();
    }

    @Override // e30.b
    public final void b(int i12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875815782")) {
            iSurgeon.surgeon$dispatch("-875815782", new Object[]{this, Integer.valueOf(i12), str});
        } else {
            y20.a.X().a(str);
        }
    }

    @Override // e30.b
    public final void c(long j12, boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492165756")) {
            iSurgeon.surgeon$dispatch("492165756", new Object[]{this, Boolean.valueOf(z12), Boolean.valueOf(z13), Long.valueOf(j12)});
        } else {
            y20.a.X().C0(j12, z12, z13);
        }
    }

    @Override // e30.b
    public final void clearMockCheckInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055359527")) {
            iSurgeon.surgeon$dispatch("2055359527", new Object[]{this});
        } else {
            y20.a.X().k();
        }
    }

    @Override // e30.b
    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089481554")) {
            iSurgeon.surgeon$dispatch("2089481554", new Object[]{this, str});
        } else {
            y20.a.X().B0(str);
        }
    }

    @Override // e30.b
    public final Set getMockCheckedIndexIDs() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "327659737") ? (Set) iSurgeon.surgeon$dispatch("327659737", new Object[]{this, 2}) : new HashSet(y20.a.X().F());
    }

    @Override // e30.b
    public final String getMockConfig() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-562851874") ? (String) iSurgeon.surgeon$dispatch("-562851874", new Object[]{this}) : y20.a.X().G();
    }

    @Override // e30.b
    public final String getMockParamData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-847011663") ? (String) iSurgeon.surgeon$dispatch("-847011663", new Object[]{this}) : y20.a.X().I();
    }

    @Override // e30.b
    public final String getPersistentMockData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1523437053") ? (String) iSurgeon.surgeon$dispatch("1523437053", new Object[]{this}) : y20.a.X().t();
    }

    @Override // e30.b
    public final long getPersistentTimeTravelSec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-505610371") ? ((Long) iSurgeon.surgeon$dispatch("-505610371", new Object[]{this})).longValue() : y20.a.X().P();
    }

    @Override // e30.b
    public final long getTimeTravelSec() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1909428346") ? ((Long) iSurgeon.surgeon$dispatch("-1909428346", new Object[]{this})).longValue() : y20.a.X().T();
    }

    @Override // e30.b
    public final boolean isConstraintMocking() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "637765463") ? ((Boolean) iSurgeon.surgeon$dispatch("637765463", new Object[]{this})).booleanValue() : y20.a.X().Y();
    }

    @Override // e30.b
    public final boolean isConstraintMockingDone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "563877237") ? ((Boolean) iSurgeon.surgeon$dispatch("563877237", new Object[]{this})).booleanValue() : y20.a.X().Z();
    }

    @Override // e30.b
    public final boolean isConstraintMockingForceCheck() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1283025850") ? ((Boolean) iSurgeon.surgeon$dispatch("1283025850", new Object[]{this})).booleanValue() : y20.a.X().a0();
    }

    @Override // e30.b
    public final boolean isMocking() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-613447462") ? ((Boolean) iSurgeon.surgeon$dispatch("-613447462", new Object[]{this})).booleanValue() : y20.a.X().h0();
    }

    @Override // e30.b
    public final boolean isPersistentMocking() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1529094255") ? ((Boolean) iSurgeon.surgeon$dispatch("-1529094255", new Object[]{this})).booleanValue() : y20.a.X().k0();
    }

    @Override // e30.b
    public final void putConfigMockData(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-465573527")) {
            iSurgeon.surgeon$dispatch("-465573527", new Object[]{this, str});
        } else {
            y20.a.X().o0(str);
        }
    }

    @Override // e30.b
    public final void putPersistentTimeTravelSec(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-187451134")) {
            iSurgeon.surgeon$dispatch("-187451134", new Object[]{this, Long.valueOf(j12)});
        } else {
            y20.a.X().s0(j12);
        }
    }

    @Override // e30.b
    public final void setMock(boolean z12, String str, boolean z13, boolean z14, long j12, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1032518792")) {
            iSurgeon.surgeon$dispatch("1032518792", new Object[]{this, Boolean.valueOf(z12), str, Boolean.valueOf(z13), Boolean.valueOf(z14), Long.valueOf(j12), str2});
        } else {
            y20.a.X().A0(z12, str, z13, z14, j12, str2);
        }
    }
}
