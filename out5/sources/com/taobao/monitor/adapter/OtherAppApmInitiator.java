package com.taobao.monitor.adapter;

import android.app.Application;
import android.taobao.windvane.jsbridge.c;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OtherAppApmInitiator extends AbsAPMInitiator {
    @Override // com.taobao.monitor.adapter.AbsAPMInitiator
    public /* bridge */ /* synthetic */ void init(Application application, HashMap map) {
        super.init(application, map);
    }

    @Override // com.taobao.monitor.adapter.AbsAPMInitiator
    public void initPage(Application application) {
    }

    public void yourFuncation(Application application) {
        HashMap mapA = c.a(Config.KEY_DEVICE_TOKEN, "xxxxx", OConstant.LAUNCH_ONLINEAPPKEY, "xxxxx");
        mapA.put("appVersion", "x.x.x");
        mapA.put("appBuild", "x.x.x");
        mapA.put("process", "com.xxx.xxx");
        mapA.put(MtopJSBridge.MtopJSParam.TTID, "xxxxx");
        mapA.put("channel", "xxxxx");
        mapA.put("appPatch", "xxxxx");
        new OtherAppApmInitiator().init(application, mapA);
    }
}
