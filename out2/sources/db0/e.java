package db0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import hc.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String i;
    public String j;
    public int k;
    public int l;
    public boolean m;
    public String n;

    public static e m(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "723034796")) {
            return (e) iSurgeon.surgeon$dispatch("723034796", new Object[]{Integer.valueOf(i)});
        }
        e eVar = new e(i);
        eVar.k = 204800;
        eVar.l = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        eVar.m = true;
        return eVar;
    }

    public final hc.e f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "482320154")) {
            return (d) iSurgeon.surgeon$dispatch("482320154", new Object[]{this});
        }
        d dVar = new d(((b61.a) this).a, ((f) this).h, null, ((b61.a) this).c);
        dVar.x = true;
        dVar.A = 204800;
        dVar.B = SecExceptionCode.SEC_ERROR_ATLAS_ENC;
        dVar.x(this.l).y(this.k).B(this.i).z(this.m).C(this.j);
        dVar.k(((b61.a) this).b);
        dVar.A(this.n);
        if (((b61.a) this).f != null) {
            dVar.m().putAll(((b61.a) this).f);
        }
        dVar.s(((b61.a) this).e);
        return dVar;
    }

    public final e n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749819875")) {
            return (e) iSurgeon.surgeon$dispatch("-1749819875", new Object[]{this, "https://kfupload.alibaba.com/pupload"});
        }
        this.n = "https://kfupload.alibaba.com/pupload";
        return this;
    }

    public final e o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1497232096")) {
            return (e) iSurgeon.surgeon$dispatch("1497232096", new Object[]{this, "iTaoAppImageRule"});
        }
        this.i = "iTaoAppImageRule";
        return this;
    }

    public final e p(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-407703245")) {
            return (e) iSurgeon.surgeon$dispatch("-407703245", new Object[]{this, str});
        }
        this.j = str;
        return this;
    }
}
