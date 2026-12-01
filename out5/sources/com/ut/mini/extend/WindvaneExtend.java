package com.ut.mini.extend;

import android.taobao.windvane.jsbridge.WVPluginManager;
import com.ut.mini.core.WVUserTrack;
import com.ut.mini.module.process.AbsMultiProcessAdapter;
import com.ut.mini.module.process.MultiProcessManager;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class WindvaneExtend {
    public static void registerWindvane(boolean z) {
        Class subProcessWVApiPluginClass;
        if (!UTExtendSwitch.bWindvaneExtend) {
            e.m("UTAnalytics", new Object[]{"user disable WVTBUserTrack "});
            return;
        }
        if (z) {
            e.m("UTAnalytics", new Object[]{"Has registered WVTBUserTrack plugin,not need to register again! "});
            return;
        }
        try {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            Class cls = WVUserTrack.class;
            if (multiProcessAdapter != null) {
                subProcessWVApiPluginClass = multiProcessAdapter.isUiSubProcess() ? multiProcessAdapter.getSubProcessWVApiPluginClass() : cls;
            } else {
                subProcessWVApiPluginClass = null;
            }
            if (subProcessWVApiPluginClass != null) {
                cls = subProcessWVApiPluginClass;
            }
            WVPluginManager.registerPlugin("WVTBUserTrack", cls, true);
            e.f("UTAnalytics", new Object[]{"register WVTBUserTrack Success"});
        } catch (Throwable th) {
            e.i("UTAnalytics", new Object[]{"Exception", th.toString()});
        }
    }
}
