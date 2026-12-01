package com.taobao.orange.launch;

import android.app.Application;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.util.OLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaobaoLaunchOrangeForeground {
    private static final String TAG = "TaobaoLaunchOrangeForeground";

    public void init(Application application, HashMap<String, Object> map) {
        OLog.d(TAG, "TaobaoLaunchOrangeForeground been called", new Object[0]);
        ConfigCenter.getInstance().delayLoadConfigForeground();
    }
}
