package xu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final boolean a = "true".equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "ancPreAHE", "true"));

    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1370140402") ? ((Boolean) iSurgeon.surgeon$dispatch("-1370140402", new Object[0])).booleanValue() : a;
    }
}
