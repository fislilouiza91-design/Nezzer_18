package ql;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ a a;

    public c(a aVar) {
        this.a = aVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914869592")) {
            iSurgeon.surgeon$dispatch("1914869592", new Object[]{this, str, map});
        } else if ("ae_sky_gundam_config".equals(str)) {
            a.c(this.a, OrangeConfig.getInstance().getConfig("ae_sky_gundam_config", "isUseGundamNewApi", "true"));
        }
    }
}
