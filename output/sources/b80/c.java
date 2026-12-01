package b80;

import a9.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f5681a = new c();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1228121294") ? ((Boolean) iSurgeon.surgeon$dispatch("-1228121294", new Object[]{this})).booleanValue() : f.b("placeorder_config", "checkout_end_event", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "614194755") ? ((Boolean) iSurgeon.surgeon$dispatch("614194755", new Object[]{this})).booleanValue() : f.b("ae_android_placeOrder_prefetch", "enableSemiDisplay", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-326738672") ? ((Boolean) iSurgeon.surgeon$dispatch("-326738672", new Object[]{this})).booleanValue() : f.b("placeorder_config", "flash_clear_event", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "520752085") ? ((Boolean) iSurgeon.surgeon$dispatch("520752085", new Object[]{this})).booleanValue() : f.b("ae_device_anima_control", "syncParseEnable", "false", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
    }
}
