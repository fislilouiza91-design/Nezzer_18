package android.taobao.windvane.extra.uc;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.U4Engine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f389a;

    public k(Context context) {
        this.f389a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490121106")) {
            iSurgeon.surgeon$dispatch("-1490121106", new Object[]{this});
        } else {
            try {
                U4Engine.getRunningDir(this.f389a, false);
            } catch (Throwable unused) {
            }
        }
    }
}
