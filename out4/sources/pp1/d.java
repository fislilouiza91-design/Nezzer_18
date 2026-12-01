package pp1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a = 0;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24784859")) {
            iSurgeon.surgeon$dispatch("-24784859", new Object[]{this});
        } else {
            this.a = 0;
        }
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739327604")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1739327604", new Object[]{this})).booleanValue();
        }
        return this.a == 1;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185609026")) {
            iSurgeon.surgeon$dispatch("-1185609026", new Object[]{this});
        } else {
            this.a = 1;
        }
    }

    public abstract void d();

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429333174")) {
            iSurgeon.surgeon$dispatch("-429333174", new Object[]{this});
            return;
        }
        this.a = 2;
        d();
        this.a = 3;
    }
}
