package com.alibaba.aliexpresshd.push;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835575078")) {
            iSurgeon.surgeon$dispatch("1835575078", new Object[0]);
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("deviceId", ne.a.c(com.aidc.immortal.a.f6247a));
            boolean zA = new androidx.core.app.z(com.aidc.immortal.a.f6247a).a();
            if (zA) {
                dh.p.a("EVENT_CURR_PUSH_ENABLED", map);
                aj1.j.e("EVENT_CURR_PUSH_ENABLED", map);
                com.aliexpress.service.utils.l.a("NotificationStatusTracker", "EVENT_CURR_PUSH_ENABLED", new Object[0]);
            } else {
                dh.p.a("EVENT_CURR_PUSH_DISABLED", map);
                aj1.j.e("EVENT_CURR_PUSH_DISABLED", map);
                com.aliexpress.service.utils.l.a("NotificationStatusTracker", "EVENT_CURR_PUSH_DISABLED", new Object[0]);
            }
            String strN = ib0.a.c().n("areNotificationsEnabled", CodeInputView.EMPTY_TEXT);
            if (!TextUtils.isEmpty(strN) && Boolean.parseBoolean(strN) != zA) {
                if (zA) {
                    dh.p.a("EVENT_PUSH_DISABLED_TO_ENABLED", map);
                    aj1.j.e("EVENT_PUSH_DISABLED_TO_ENABLED", map);
                } else {
                    dh.p.a("EVENT_PUSH_ENABLED_TO_DISABLED", map);
                    aj1.j.e("EVENT_PUSH_ENABLED_TO_DISABLED", map);
                }
            }
            ib0.a.c().A("areNotificationsEnabled", String.valueOf(zA));
        } catch (Exception e10) {
            eu0.i.a("trackNotificationStatus", e10);
        }
    }
}
