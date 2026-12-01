package com.aliexpress.common.util;

import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class h implements OConfigListener {
    @Override // com.taobao.orange.OConfigListener
    public final void onConfigUpdate(String str, Map map) {
        String config = OrangeConfig.getInstance().getConfig("JVCountryOfShipto", "show_jv_country", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        com.aliexpress.service.utils.l.e("CountryManager", android.taobao.windvane.embed.a.c("save hide JV switch:", config), new Object[0]);
        ib0.a.c().A("show_jv_country", config);
    }
}
