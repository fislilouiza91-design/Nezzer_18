package dc;

import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p implements zg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216151697")) {
            iSurgeon.surgeon$dispatch("216151697", new Object[]{this, str, map});
            return;
        }
        com.aliexpress.service.utils.l.e("NetworkRemoteConfigMgr", "ping rule " + map, new Object[0]);
        if (map != null) {
            String str2 = map.get(AHEScrollableLayout.MSG_PROPERTY_data);
            com.aliexpress.service.utils.l.e("NetworkRemoteConfigMgr", android.taobao.windvane.embed.a.c("ping rule ", str2), new Object[0]);
            com.aliexpress.common.util.m.b(str2);
            OrangeConfig.getInstance().unregisterListener(new String[]{"network_ping"});
        }
    }
}
