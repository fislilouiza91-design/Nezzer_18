package bc0;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.IHomeService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final k a = new k();
    public static final boolean b = Log.isLoggable("HomeExposureOpt", 2);
    public static final boolean c = Log.isLoggable("HomeGifDowngrade", 2);

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320134666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-320134666", new Object[]{this})).booleanValue();
        }
        return com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).enableExposureOpt() || b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056411713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1056411713", new Object[]{this})).booleanValue();
        }
        return com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).enableGifDowngrade() || c;
    }
}
