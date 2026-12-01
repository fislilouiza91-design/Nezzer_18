package com.aliexpress.component.webview;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325178689")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("325178689", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return OrangeConfig.getInstance().getConfig("AEContent", "closeMySelf", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES).equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) && "s.click.aliexpress.com".equals(Uri.parse(str).getHost());
        } catch (Exception unused) {
        }
    }
}
