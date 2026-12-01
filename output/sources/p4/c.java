package p4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f65486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f65487c;

    public c(long j12) {
        this.f65485a = j12;
    }

    public final Map<String, s4.d> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "363763034") ? (Map) iSurgeon.surgeon$dispatch("363763034", new Object[]{this}) : this.f65487c;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064945561") ? ((Long) iSurgeon.surgeon$dispatch("-1064945561", new Object[]{this})).longValue() : this.f65485a;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "904778562") ? ((Boolean) iSurgeon.surgeon$dispatch("904778562", new Object[]{this})).booleanValue() : this.f65486b;
    }

    public final void d(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903259892")) {
            iSurgeon.surgeon$dispatch("-903259892", new Object[]{this, map});
        } else {
            this.f65487c = map;
        }
    }

    public final void e(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772739268")) {
            iSurgeon.surgeon$dispatch("772739268", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f65486b = z12;
        }
    }
}
