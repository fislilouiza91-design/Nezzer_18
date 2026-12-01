package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(BaseConfigItem baseConfigItem) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034659899")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2034659899", new Object[]{baseConfigItem})).booleanValue();
        }
        return (baseConfigItem == null || (str = baseConfigItem.debugInfo) == null || !str.contains("force_display")) ? false : true;
    }
}
