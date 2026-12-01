package eu0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799880109") ? ((Boolean) iSurgeon.surgeon$dispatch("-1799880109", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("nav_optimize_config", "enable_detail_nav_optimize", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    public static String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1190887382") ? (String) iSurgeon.surgeon$dispatch("-1190887382", new Object[0]) : OrangeConfig.getInstance().getConfig("nav_optimize_config", "enableNoRewrite", "false");
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "984813419") ? ((Boolean) iSurgeon.surgeon$dispatch("984813419", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("nav_optimize_config", "enable_weex_downgrade_webview", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1942102709") ? ((Boolean) iSurgeon.surgeon$dispatch("-1942102709", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("ae_android_bring_down_price", "is_bring_down_price_code_enabled", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }
}
