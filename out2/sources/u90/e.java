package u90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements OConfigListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ f a;

    public e(f fVar) {
        this.a = fVar;
    }

    public final void onConfigUpdate(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907312982")) {
            iSurgeon.surgeon$dispatch("1907312982", new Object[]{this, str, map});
        } else if ("ru_domain".equals(str)) {
            this.a.b = "true".equals(OrangeConfig.getInstance().getConfig("ru_domain", "enable_replace_ru_domain", "false"));
        }
    }
}
