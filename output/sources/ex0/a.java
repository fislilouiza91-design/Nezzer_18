package ex0;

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
    public static final a f52455a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033740326")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1033740326", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("placeorder_config", "async_error_reload_data", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        return config != null && Boolean.parseBoolean(config);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126556452")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("126556452", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("placeorder_config", "checkout_end_event", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        return config != null && Boolean.parseBoolean(config);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "722943564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("722943564", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("placeorder_config", "flash_clear_event", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        return config != null && Boolean.parseBoolean(config);
    }
}
