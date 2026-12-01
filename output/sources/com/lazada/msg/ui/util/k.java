package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-264231561") ? ((Boolean) iSurgeon.surgeon$dispatch("-264231561", new Object[0])).booleanValue() : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(f0.a().b("im_msg_ui_text_view_handle_hyperlink_last", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, "im_msg_ui_text_view", "handleHyperlinkLast"));
    }
}
