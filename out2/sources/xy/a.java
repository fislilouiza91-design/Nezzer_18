package xy;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public static Boolean b;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467069707")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1467069707", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("disEnableRcmdCache", 2)) {
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2016329428")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-2016329428", new Object[]{this})).booleanValue();
        }
        if (b == null) {
            b = Boolean.valueOf(!"1".equals(AEGlobalExperimentSDK.a.A("enable_rcmd_data_cache")));
        }
        return i.a(b, Boolean.TRUE);
    }
}
