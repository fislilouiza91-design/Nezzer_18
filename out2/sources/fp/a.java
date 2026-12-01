package fp;

import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.update.service.IUpdateService;
import kotlin.Result;
import kotlin.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements kr.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // kr.a
    public final int getDeviceLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330830177")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-330830177", new Object[]{this})).intValue();
        }
        try {
            return c.getServiceInstance(IUpdateService.class).getDeviceLevel();
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return 0;
        }
    }

    @Override // kr.a
    public final int getDeviceScore() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315293393")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1315293393", new Object[]{this})).intValue();
        }
        try {
            return c.getServiceInstance(IUpdateService.class).getDeviceScore();
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return 0;
        }
    }
}
