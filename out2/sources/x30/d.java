package x30;

import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.collections.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;

    public d(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684205699")) {
            iSurgeon.surgeon$dispatch("1684205699", new Object[]{this});
            return;
        }
        if (e.k) {
            Handler handler = e.g;
            if (handler == null) {
                return;
            }
            handler.postDelayed(this, 1000L);
            return;
        }
        boolean zContains = e.i.contains(Integer.valueOf(e.l));
        String str = this.a;
        if (zContains) {
            e.c(e.a, String.valueOf(e.l), e.d, System.currentTimeMillis(), e.e, str);
        }
        e.l++;
        Integer num = (Integer) y.R(e.i);
        if (e.l > (num == null ? 0 : num.intValue())) {
            e.j = false;
            e.a.k("timerEndByReportFinish", str, "0");
        } else {
            Handler handler2 = e.g;
            if (handler2 == null) {
                return;
            }
            handler2.postDelayed(this, 1000L);
        }
    }
}
