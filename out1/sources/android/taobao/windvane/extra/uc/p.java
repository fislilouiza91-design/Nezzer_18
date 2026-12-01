package android.taobao.windvane.extra.uc;

import android.os.Handler;
import android.os.HandlerThread;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p extends HandlerThread {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f400a;

    public final Handler a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415378690") ? (Handler) iSurgeon.surgeon$dispatch("-415378690", new Object[]{this}) : this.f400a;
    }

    @Override // android.os.HandlerThread
    public final boolean quit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211127567")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-211127567", new Object[]{this})).booleanValue();
        }
        Handler handler = this.f400a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        return super.quit();
    }
}
