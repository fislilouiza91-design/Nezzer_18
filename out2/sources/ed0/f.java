package ed0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.taobao.monitor.impl.extension.LaunchProcessExtension;
import com.taobao.monitor.impl.processor.custom.Page;
import dh0.v;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends LaunchProcessExtension {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final Map<String, String> onProcessLaunchPageInteractive(@Nullable Page page, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-576968236")) {
            return (Map) iSurgeon.surgeon$dispatch("-576968236", new Object[]{this, page, Long.valueOf(j)});
        }
        HashMap map = new HashMap();
        v.a aVar = v.a;
        map.put("deviceLevel", String.valueOf(aVar.a()));
        map.put("deviceScore", String.valueOf(aVar.b()));
        map.putAll(g.a.a());
        String strN = AEGlobalExperimentSDK.a.n();
        if (strN == null) {
            return map;
        }
        map.put("global-utparam", strN);
        return map;
    }
}
