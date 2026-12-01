package xu;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f73418a = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(OrangeConfig.getInstance().getConfig("ae_android_cart_config_2023", "ancPreAHE", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));

    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1370140402") ? ((Boolean) iSurgeon.surgeon$dispatch("-1370140402", new Object[0])).booleanValue() : f73418a;
    }
}
