package bc0;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.service.IHomeService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f5794a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f5795b = Log.isLoggable("HomeExposureOpt", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f5796c = Log.isLoggable("HomeGifDowngrade", 2);

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320134666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-320134666", new Object[]{this})).booleanValue();
        }
        return ((IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class)).enableExposureOpt() || f5795b;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056411713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1056411713", new Object[]{this})).booleanValue();
        }
        return ((IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class)).enableGifDowngrade() || f5796c;
    }
}
