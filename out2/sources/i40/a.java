package i40;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.lifecycle.e;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Handler a;
    public HandlerThread b;
    public e c;
    public long d;
    public boolean e;
    public long f;
    public String g;
    public BaseConfigItem h;
    public b i;

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049074117") ? (String) iSurgeon.surgeon$dispatch("-2049074117", new Object[]{this}) : this.g;
    }

    public final BaseConfigItem b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1788904086") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("1788904086", new Object[]{this}) : this.h;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1410753369") ? ((Long) iSurgeon.surgeon$dispatch("-1410753369", new Object[]{this})).longValue() : this.f;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "454861248") ? ((Long) iSurgeon.surgeon$dispatch("454861248", new Object[]{this})).longValue() : this.d;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431486359")) {
            iSurgeon.surgeon$dispatch("-431486359", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f;
        b bVar = this.i;
        if (jCurrentTimeMillis >= j) {
            h();
            if (bVar != null) {
                bVar.c(this);
                return;
            }
            return;
        }
        if (jCurrentTimeMillis > this.d) {
            if (bVar != null) {
                bVar.d(this);
            }
            f();
        } else {
            if (bVar != null) {
                bVar.e(this);
            }
            f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040  */
    public final void f() {
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-306816066")) {
            iSurgeon.surgeon$dispatch("-306816066", new Object[]{this});
            return;
        }
        if (this.e) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "632825019")) {
                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("632825019", new Object[]{this})).longValue();
            } else {
                long jCurrentTimeMillis = this.d - System.currentTimeMillis();
                if (jCurrentTimeMillis < 0) {
                    jLongValue = 1000;
                } else if (jCurrentTimeMillis > 3600000) {
                    jLongValue = 300000;
                } else if (jCurrentTimeMillis > 1800000) {
                    jLongValue = 120000;
                } else if (jCurrentTimeMillis > 300000) {
                    jLongValue = 60000;
                } else if (jCurrentTimeMillis > 60000) {
                    jLongValue = 30000;
                } else {
                    jLongValue = 1000;
                }
            }
            Runnable eVar = new e(this, 6);
            this.c = eVar;
            this.a.postDelayed(eVar, jLongValue);
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745645245")) {
            iSurgeon.surgeon$dispatch("-1745645245", new Object[]{this});
        } else {
            if (this.e) {
                return;
            }
            this.e = true;
            f();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428987709")) {
            iSurgeon.surgeon$dispatch("-1428987709", new Object[]{this});
            return;
        }
        this.e = false;
        this.a.removeCallbacks(this.c);
        System.currentTimeMillis();
        this.b.quitSafely();
    }
}
