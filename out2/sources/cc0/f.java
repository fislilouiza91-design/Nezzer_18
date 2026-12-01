package cc0;

import android.os.Handler;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements t5.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Handler a;
    public AHEngine b;
    public long c;
    public b.C0010b d;
    public b e;
    public boolean f;
    public boolean g;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1388306344")) {
                iSurgeon.surgeon$dispatch("-1388306344", new Object[]{this});
                return;
            }
            f fVar = f.this;
            fVar.g = false;
            if (fVar.f) {
                fVar.b.i0(fVar);
                long jA = fVar.d.a(fVar.c);
                if (jA == 0) {
                    jA = fVar.c;
                }
                fVar.b.V(fVar, jA);
                fVar.e.onTimerCallback();
            }
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638673754")) {
            iSurgeon.surgeon$dispatch("638673754", new Object[]{this});
        } else if (this.f) {
            this.f = false;
            this.b.i0(this);
            this.d = null;
            this.e = null;
        }
    }

    public final void b(long j, long j2, b.C0010b c0010b, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846658066")) {
            iSurgeon.surgeon$dispatch("-1846658066", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), c0010b, bVar});
            return;
        }
        if (this.f) {
            return;
        }
        this.f = true;
        this.c = j2;
        this.d = c0010b;
        this.e = bVar;
        AHEngine aHEngine = this.b;
        if (j > 0) {
            aHEngine.V(this, j);
        } else {
            bVar.onTimerCallback();
            aHEngine.V(this, j2);
        }
    }

    public final void onTimerCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1817550133")) {
            iSurgeon.surgeon$dispatch("-1817550133", new Object[]{this});
        } else {
            if (this.g) {
                return;
            }
            this.g = true;
            this.a.post(new a());
        }
    }
}
