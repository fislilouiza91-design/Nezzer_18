package com.aliexpress.module.aiqa;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "985591357")) {
            return (String) iSurgeon.surgeon$dispatch("985591357", new Object[0]);
        }
        String config = OrangeConfig.getInstance().getConfig("ae_feedback", "report_url", "https://m.aliexpress.com/p/complaint-center/index.html#/complaint/reportContent?");
        return (config == null || config.isEmpty()) ? "https://m.aliexpress.com/p/complaint-center/index.html#/complaint/reportContent?" : config;
    }
}
