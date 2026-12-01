package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "37334280") ? ((Boolean) iSurgeon.surgeon$dispatch("37334280", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(f0.a().b("im_chat_enable_refresh_by_callback", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "im_chat_config", "enable_refresh_by_callback"));
    }
}
