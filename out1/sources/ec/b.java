package ec;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static b f13111a;

    public static b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1336024911")) {
            return (b) iSurgeon.surgeon$dispatch("1336024911", new Object[0]);
        }
        if (f13111a == null) {
            synchronized (b.class) {
                try {
                    if (f13111a == null) {
                        f13111a = new b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13111a;
    }

    @Override // ec.k
    public final f a(e eVar) {
        f fVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147561044")) {
            return (f) iSurgeon.surgeon$dispatch("1147561044", new Object[]{this, eVar});
        }
        if (d.b().i()) {
            f fVarA = m.c().a(eVar);
            if (fVarA.c()) {
                return fVarA;
            }
            com.aliexpress.service.utils.l.c("DegradableNetEngine", "TNetEngine request error:degrade to Http --" + fVarA, new Object[0]);
            int i10 = fVarA.f13130e;
            if (fVarA.a()) {
                i10 = fVarA.f13129d;
            }
            fVarC = h.e().c(eVar, "error--" + i10);
        } else {
            fVarC = h.e().c(eVar, CodeInputView.EMPTY_TEXT);
        }
        fVarC.f13126a |= 4;
        return fVarC;
    }
}
