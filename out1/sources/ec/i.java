package ec;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gz1.o;
import gz1.s;
import gz1.x;
import java.io.IOException;
import okhttp3.c0;
import okhttp3.v;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends c0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f13145b;

    public i(c0 c0Var) {
        this.f13145b = c0Var;
    }

    public final long a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392646978")) {
            return ((Long) iSurgeon.surgeon$dispatch("1392646978", new Object[]{this})).longValue();
        }
        return -1L;
    }

    public final v b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1181587149") ? (v) iSurgeon.surgeon$dispatch("1181587149", new Object[]{this}) : this.f13145b.b();
    }

    public final void d(gz1.i iVar) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768209489")) {
            iSurgeon.surgeon$dispatch("-768209489", new Object[]{this, iVar});
            return;
        }
        x xVarA = s.a(new o(iVar));
        this.f13145b.d(xVarA);
        xVarA.close();
    }
}
