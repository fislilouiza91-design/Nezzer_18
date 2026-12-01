package ya0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import sn0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static a b;
    public b a;

    public static a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075714069")) {
            return (a) iSurgeon.surgeon$dispatch("-2075714069", new Object[0]);
        }
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581127397")) {
            iSurgeon.surgeon$dispatch("1581127397", new Object[]{this, str});
            return;
        }
        b bVar = this.a;
        if (bVar != null) {
            bVar.b(str);
        }
    }

    public final void c(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579583865")) {
            iSurgeon.surgeon$dispatch("1579583865", new Object[]{this, bVar});
        } else {
            this.a = bVar;
        }
    }
}
