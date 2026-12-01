package com.alibaba.aliexpresshd.push.pojo;

import aj1.j;
import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.appcompat.view.menu.c;
import androidx.appcompat.widget.k;
import androidx.core.app.z;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.pojo.EmptyBody;
import eu0.i;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import tg0.e;
import va0.a;
import wa0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class EventReport extends a<EmptyBody> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final String[] API = {"mtop.alibaba.global.ug.ut.device.app.event.report", "mtop.alibaba.global.ug.ut.device.app.event.report", "1.0", "POST"};

    public EventReport() {
        super(API);
    }

    private int getCurrentNotificationCount() {
        StatusBarNotification[] activeNotifications;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1306281999")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1306281999", new Object[]{this})).intValue();
        }
        try {
            NotificationManager notificationManager = (NotificationManager) com.aidc.immortal.a.f6247a.getSystemService("notification");
            if (Build.VERSION.SDK_INT < 23 || (activeNotifications = notificationManager.getActiveNotifications()) == null) {
                return 0;
            }
            int i10 = 0;
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                if (statusBarNotification.getId() != Integer.MAX_VALUE) {
                    i10++;
                }
            }
            return i10;
        } catch (Throwable th2) {
            i.b("getCurrentNotificationCount", th2);
            return 0;
        }
    }

    public boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295418000")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-295418000", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2090119102")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2090119102", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void setRequests(String str) {
        HashMap<String, String> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1261036127")) {
            iSurgeon.surgeon$dispatch("-1261036127", new Object[]{this, str});
            return;
        }
        try {
            putRequest("type", str);
            putRequest("localDateTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Calendar.getInstance().getTime()));
            putRequest("osVersion", Build.VERSION.RELEASE);
            putRequest("appVersion", b.c());
            putRequest("platform", "Android");
            putRequest("shipTo", e.q().g());
            putRequest("currency", bb0.b.j().getAppCurrencyCode());
            putRequest("_lang", tg0.i.e().getAppLanguage());
            putRequest("noticeBarPushCnt", getCurrentNotificationCount() + CodeInputView.EMPTY_TEXT);
            putRequest("openAppType", android.taobao.windvane.connect.b.f255g);
            try {
                if (j61.a.b().k() && (mapA = eh.b.a()) != null) {
                    HashMap map = new HashMap(mapA);
                    map.remove("allowAEPermissionCount");
                    map.remove("totalAEPermissionCount");
                    HashMap map2 = new HashMap();
                    map2.put("ae_permission", map);
                    putRequest("extra", JSON.toJSONString(map2));
                }
            } catch (Throwable th2) {
                HashMap map3 = new HashMap();
                map3.put("eventName", str);
                map3.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage() + CodeInputView.EMPTY_TEXT);
                j.f("Page_Push", "setExtra_error", map3);
            }
            putRequest("pushPermission", new z(com.aidc.immortal.a.f6247a).a() ? "open" : "closed");
            sf.a.a("EventReport", "eventName:" + str);
        } catch (Throwable th3) {
            HashMap mapB = k.b("eventName", str);
            c.c(th3, new StringBuilder(), CodeInputView.EMPTY_TEXT, mapB, AHESnapshotModel.KEY_ERROR_MSG);
            j.f("Page_Push", "setRequests_error", mapB);
        }
    }
}
