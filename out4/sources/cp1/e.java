package cp1;

import ah.g;
import ah.q;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.core.app.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.ripple.datasource.dataobject.Message;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static NotificationManager a;

    public static void a() {
        StatusBarNotification[] statusBarNotificationArrB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639149662")) {
            iSurgeon.surgeon$dispatch("639149662", new Object[0]);
            return;
        }
        if (a == null || Build.VERSION.SDK_INT < 23 || (statusBarNotificationArrB = androidx.browser.trusted.a.b(a)) == null || statusBarNotificationArrB.length <= 0) {
            return;
        }
        for (StatusBarNotification statusBarNotification : statusBarNotificationArrB) {
            int id = statusBarNotification.getId();
            if (id != 1) {
                a.cancel(id);
            }
        }
    }

    public static b b(Code code, Message message, String str) {
        NotificationManager notificationManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485997266")) {
            return (b) iSurgeon.surgeon$dispatch("-485997266", new Object[]{code, message, str});
        }
        Application application = Env.getApplication();
        synchronized (e.class) {
            try {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1203687259")) {
                    notificationManager = (NotificationManager) iSurgeon2.surgeon$dispatch("-1203687259", new Object[]{application});
                } else {
                    if (a == null) {
                        a = (NotificationManager) application.getSystemService(RemoteMessageConst.NOTIFICATION);
                        try {
                            if (Build.VERSION.SDK_INT >= 26) {
                                tu0.b.a();
                                NotificationChannel notificationChannelA = d.a();
                                notificationChannelA.setImportance(4);
                                g.b(notificationChannelA);
                                ah.c.b(notificationChannelA);
                                q.d(a, notificationChannelA);
                            }
                        } catch (Exception e) {
                            MessageLog.e("MessageNotificationFactory", e, new Object[0]);
                        }
                    }
                    notificationManager = a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        xo1.c cVar = new xo1.c();
        cVar.a = notificationManager;
        cVar.b = str;
        if (Build.VERSION.SDK_INT >= 26) {
            cVar.c = new v(Env.getApplication(), "message channel");
        } else {
            cVar.c = new v(Env.getApplication(), (String) null);
        }
        cVar.f = message;
        cVar.e = code;
        return cVar;
    }
}
