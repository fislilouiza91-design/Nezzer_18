package i40;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.p004lifecycle.e;
import androidx.work.WorkRequest;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f55648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HandlerThread f55649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f55650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f55651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f55652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f55653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f55654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BaseConfigItem f55655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f55656i;

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2049074117") ? (String) iSurgeon.surgeon$dispatch("-2049074117", new Object[]{this}) : this.f55654g;
    }

    public final BaseConfigItem b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1788904086") ? (BaseConfigItem) iSurgeon.surgeon$dispatch("1788904086", new Object[]{this}) : this.f55655h;
    }

    public final long c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1410753369") ? ((Long) iSurgeon.surgeon$dispatch("-1410753369", new Object[]{this})).longValue() : this.f55653f;
    }

    public final long d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "454861248") ? ((Long) iSurgeon.surgeon$dispatch("454861248", new Object[]{this})).longValue() : this.f55651d;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431486359")) {
            iSurgeon.surgeon$dispatch("-431486359", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = this.f55653f;
        b bVar = this.f55656i;
        if (jCurrentTimeMillis >= j12) {
            h();
            if (bVar != null) {
                bVar.c(this);
                return;
            }
            return;
        }
        if (jCurrentTimeMillis > this.f55651d) {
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
        if (this.f55652e) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "632825019")) {
                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("632825019", new Object[]{this})).longValue();
            } else {
                long jCurrentTimeMillis = this.f55651d - System.currentTimeMillis();
                if (jCurrentTimeMillis < 0) {
                    jLongValue = 1000;
                } else if (jCurrentTimeMillis > 3600000) {
                    jLongValue = 300000;
                } else if (jCurrentTimeMillis > 1800000) {
                    jLongValue = 120000;
                } else if (jCurrentTimeMillis > 300000) {
                    jLongValue = 60000;
                } else if (jCurrentTimeMillis > 60000) {
                    jLongValue = WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
                } else {
                    jLongValue = 1000;
                }
            }
            e eVar = new e(this, 6);
            this.f55650c = eVar;
            this.f55648a.postDelayed(eVar, jLongValue);
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745645245")) {
            iSurgeon.surgeon$dispatch("-1745645245", new Object[]{this});
        } else {
            if (this.f55652e) {
                return;
            }
            this.f55652e = true;
            f();
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428987709")) {
            iSurgeon.surgeon$dispatch("-1428987709", new Object[]{this});
            return;
        }
        this.f55652e = false;
        this.f55648a.removeCallbacks(this.f55650c);
        System.currentTimeMillis();
        this.f55649b.quitSafely();
    }
}
