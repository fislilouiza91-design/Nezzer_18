package ro1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.util.m0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements qo1.e.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ h a;

    public e(h hVar) {
        this.a = hVar;
    }

    @Override // qo1.e.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1761183559")) {
            iSurgeon.surgeon$dispatch("-1761183559", new Object[]{this});
        }
    }

    @Override // qo1.e.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-591552315")) {
            iSurgeon.surgeon$dispatch("-591552315", new Object[]{this});
        } else {
            h.c(this.a);
        }
    }

    @Override // qo1.e.c
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810894247")) {
            iSurgeon.surgeon$dispatch("1810894247", new Object[]{this});
        } else {
            m0.l("1");
            h.d(this.a);
        }
    }

    @Override // qo1.e.c
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344197803")) {
            iSurgeon.surgeon$dispatch("-344197803", new Object[]{this});
        }
    }
}
