package vn0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-933117395") ? ((Boolean) iSurgeon.surgeon$dispatch("-933117395", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("ae_feedback", "addParentOrderId", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1335868665") ? ((Boolean) iSurgeon.surgeon$dispatch("-1335868665", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("ae_feedback", "feedBackActivityCloseBtn", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES));
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105974302")) {
            return (String) iSurgeon.surgeon$dispatch("2105974302", new Object[0]);
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "report_url", "https://m.aliexpress.com/p/complaint-center/index.html#/complaint/reportContent?");
        return (config == null || config.isEmpty()) ? "https://m.aliexpress.com/p/complaint-center/index.html#/complaint/reportContent?" : config;
    }

    public static int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-931526781")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-931526781", new Object[0])).intValue();
        }
        try {
            return Integer.parseInt(OrangeConfig.getInstance().getConfig("ae_feedback", "reviewBehaviorMaxReviewCount", "3"));
        } catch (NumberFormatException unused) {
            return 3;
        }
    }
}
