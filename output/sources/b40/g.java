package b40;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements m30.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // m30.b
    public final void a(String str, String str2, BaseConfigItem baseConfigItem, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-954531378")) {
            iSurgeon.surgeon$dispatch("-954531378", new Object[]{this, str, str2, baseConfigItem, map, Boolean.FALSE});
        }
    }
}
