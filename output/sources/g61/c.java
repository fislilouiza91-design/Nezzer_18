package g61;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements za0.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // za0.c
    public final /* synthetic */ Context getApplication() {
        throw null;
    }

    @Override // y51.e
    public final IAppConfig s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481061716")) {
            return (IAppConfig) iSurgeon.surgeon$dispatch("481061716", new Object[]{this});
        }
        IAppConfig iAppConfigA = y51.c.b().a();
        kotlin.jvm.internal.i.e(iAppConfigA, "getAppConfig(...)");
        return iAppConfigA;
    }
}
