package ro1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.m0;
import com.taobao.accs.connection.ConnectionServiceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements qo1.e.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public d(h hVar) {
        this.a = hVar;
    }

    @Override // qo1.e.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838499976")) {
            iSurgeon.surgeon$dispatch("-838499976", new Object[]{this});
        } else {
            m0.l(ConnectionServiceManager.TYPE_NONE);
            h.e(this.a);
        }
    }

    @Override // qo1.e.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-622572122")) {
            iSurgeon.surgeon$dispatch("-622572122", new Object[]{this});
        } else {
            h.c(this.a);
        }
    }

    @Override // qo1.e.c
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877901000")) {
            iSurgeon.surgeon$dispatch("1877901000", new Object[]{this});
        }
    }

    @Override // qo1.e.c
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1977001802")) {
            iSurgeon.surgeon$dispatch("-1977001802", new Object[]{this});
        } else {
            m0.l("1");
            h.d(this.a);
        }
    }
}
