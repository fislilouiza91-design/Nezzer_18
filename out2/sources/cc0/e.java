package cc0;

import android.os.SystemClock;
import android.view.View;
import androidx.annotation.UiThread;
import com.ahe.android.hybridengine.AHERootView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final WeakHashMap<View, e> e = new WeakHashMap<>();
    public long a;
    public long b;
    public long c;
    public boolean d;

    @UiThread
    public static e a(AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "981559491")) {
            return (e) iSurgeon.surgeon$dispatch("981559491", new Object[]{aHERootView});
        }
        WeakHashMap<View, e> weakHashMap = e;
        e eVar = weakHashMap.get(aHERootView);
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e();
        weakHashMap.put(aHERootView, eVar2);
        return eVar2;
    }

    public final long b(long j, long j2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1667725239")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1667725239", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).longValue();
        }
        long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.a) - this.c;
        if (jElapsedRealtime <= j) {
            return j - jElapsedRealtime;
        }
        long j3 = jElapsedRealtime - j;
        return ((((j3 + j2) - 1) / j2) * j2) - j3;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139133411")) {
            iSurgeon.surgeon$dispatch("139133411", new Object[]{this});
            return;
        }
        this.a = -1L;
        this.b = -1L;
        this.c = 0L;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-491668713")) {
            iSurgeon.surgeon$dispatch("-491668713", new Object[]{this});
            return;
        }
        if (this.a == -1) {
            this.a = SystemClock.elapsedRealtime();
        }
        if (this.d) {
            this.d = false;
            if (this.b != -1) {
                this.c = (SystemClock.elapsedRealtime() - this.b) + this.c;
                this.b = -1L;
            }
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848689053")) {
            iSurgeon.surgeon$dispatch("1848689053", new Object[]{this});
        } else {
            if (this.d) {
                return;
            }
            this.d = true;
            this.b = SystemClock.elapsedRealtime();
        }
    }
}
