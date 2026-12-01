package b80;

import a9.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "857856220") ? ((Boolean) iSurgeon.surgeon$dispatch("857856220", new Object[]{this})).booleanValue() : f.b("ae_device_anima_control", "preRenderEnable", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1755855334") ? ((Boolean) iSurgeon.surgeon$dispatch("-1755855334", new Object[]{this})).booleanValue() : f.b("ae_device_anima_control", "preRenderEnable", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }
}
