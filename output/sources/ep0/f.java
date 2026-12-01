package ep0;

import android.os.CountDownTimer;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class f extends CountDownTimer {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f52339a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f52340b = true;

    public final void a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-204622484")) {
            iSurgeon.surgeon$dispatch("-204622484", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        if (z12) {
            f52339a = System.currentTimeMillis();
        }
        f52340b = false;
        start();
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614857491")) {
            iSurgeon.surgeon$dispatch("614857491", new Object[]{this});
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419035685")) {
            iSurgeon.surgeon$dispatch("-419035685", new Object[]{this, Long.valueOf(j12)});
        }
    }
}
