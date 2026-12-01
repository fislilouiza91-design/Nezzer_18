package zn0;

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
    public static final a f75576a = new a();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028189350")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2028189350", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269863327")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1269863327", new Object[]{this})).booleanValue();
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "newFeedbackCustomPageExpose_v3", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (config != null) {
            return Boolean.parseBoolean(config);
        }
        return true;
    }
}
