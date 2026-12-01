package d30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements d30.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f50808a = new b();
    }

    public static b d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1412553496") ? (b) iSurgeon.surgeon$dispatch("1412553496", new Object[0]) : a.f50808a;
    }

    @Override // d30.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-747982095")) {
            iSurgeon.surgeon$dispatch("-747982095", new Object[]{this});
        }
    }

    @Override // d30.a
    public final synchronized boolean b(int i12, int i13, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1374747154")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1374747154", new Object[]{this, str, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
        }
        return y20.a.X().u(str, i13);
    }

    @Override // d30.a
    public final synchronized void c(int i12, List list, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585325331")) {
            iSurgeon.surgeon$dispatch("-1585325331", new Object[]{this, list, Integer.valueOf(i12), Boolean.valueOf(z12)});
        } else {
            y20.a.X().p0(list, z12);
        }
    }

    @Override // d30.a
    public final synchronized void clearConfigPercentInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "595150697")) {
            iSurgeon.surgeon$dispatch("595150697", new Object[]{this});
        } else {
            y20.a.X().i();
        }
    }

    @Override // d30.a
    public final synchronized Map getPercentEnableInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "497859467")) {
            return (Map) iSurgeon.surgeon$dispatch("497859467", new Object[]{this, 2});
        }
        return y20.a.X().O();
    }
}
