package com.uc.webview.internal.stats;

import android.text.TextUtils;
import com.uc.webview.base.GlobalSettings;
import com.uc.webview.base.Log;
import com.uc.webview.internal.interfaces.ICoreStatsHandler;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class n {
    public static void a(boolean z, boolean z2, String str, Map map) {
        if (z || z2) {
            if (z2) {
                Objects.toString(map);
                int i = Log.c;
                z zVar = v.a;
                zVar.getClass();
                if (!TextUtils.isEmpty(str)) {
                    map.put("tm", zVar.c.format(new Date(System.currentTimeMillis())));
                    zVar.e.getClass();
                    map.put("u_se", "0");
                    map.put("u_sr", String.valueOf(zVar.e.b()));
                    map.put("u_ct", String.valueOf(com.uc.webview.internal.h.b.get()));
                    map.put("u_cr", String.valueOf(com.uc.webview.internal.h.c.get()));
                    map.put("u_eve", GlobalSettings.getStringValue(205));
                    map.put("u_ebt", GlobalSettings.getStringValue(246));
                    map.put("u_pf", GlobalSettings.getStringValue(237));
                    map.put("u_swv", GlobalSettings.getStringValue(245));
                    map.put("u_arq", GlobalSettings.getStringValue(175));
                    map.put("u_apd", GlobalSettings.getStringValue(244));
                    map.put("u_aet", GlobalSettings.getStringValue(243));
                    z.a(map);
                    zVar.d.add(new m(str, map));
                    int iHashCode = str.hashCode();
                    if ((iHashCode == 109290119 || iHashCode == 109290432) && !zVar.b) {
                        zVar.b = true;
                        com.uc.webview.base.task.l.a("uldsts", new u(zVar));
                    }
                }
            }
            if (z) {
                ICoreStatsHandler iCoreStatsHandler = ICoreStatsHandler.Instance.get();
                if (iCoreStatsHandler == null) {
                    int i2 = Log.c;
                    return;
                }
                Objects.toString(map);
                int i3 = Log.c;
                v.a.getClass();
                z.a(map);
                iCoreStatsHandler.stat(ICoreStatsHandler.CATEGORY, ICoreStatsHandler.EVENT_CATEGORY, str, map);
            }
        }
    }
}
