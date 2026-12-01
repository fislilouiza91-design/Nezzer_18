package bv0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f6158a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467516123")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1467516123", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_detail_switches", "descLoadPicOpt", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }
}
