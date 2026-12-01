package av;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // av.g
    public final void execute() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1272693947")) {
            iSurgeon.surgeon$dispatch("-1272693947", new Object[]{this});
            return;
        }
        Application applicationD = AESreFlash.f.a().d();
        if (applicationD == null) {
            return;
        }
        kv.f.a.h(applicationD);
    }
}
