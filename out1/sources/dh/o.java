package dh;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.ActivityChooserView;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.NotificationDispatcherActivity;
import com.alibaba.aliexpresshd.TaobaoIntentService;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.notification.Seid;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final class a implements ug.a.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PushMessageExt f12939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.core.app.v f12940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12941c;

        public a(int i10, androidx.core.app.v vVar, PushMessageExt pushMessageExt) {
            this.f12939a = pushMessageExt;
            this.f12940b = vVar;
            this.f12941c = i10;
        }

        @Override // ug.a.e
        public final void onFailure() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1988230056")) {
                iSurgeon.surgeon$dispatch("-1988230056", new Object[]{this});
                return;
            }
            PushMessageExt pushMessageExt = this.f12939a;
            boolean zIsEmpty = TextUtils.isEmpty(pushMessageExt.getImg());
            androidx.core.app.v vVar = this.f12940b;
            if (zIsEmpty) {
                new qg.e(vVar, pushMessageExt.getIcon(), this.f12941c).c();
            } else {
                new qg.b(vVar, this.f12941c, pushMessageExt.getIcon(), pushMessageExt.getImg(), ((PushMessage) pushMessageExt).detail).d();
            }
        }

        @Override // ug.a.e
        public final void onSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "536426303")) {
                iSurgeon.surgeon$dispatch("536426303", new Object[]{this});
            }
        }
    }

    public static Intent a(Context context, PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "604616526")) {
            return (Intent) iSurgeon.surgeon$dispatch("604616526", new Object[]{context, pushMessageExt, Integer.valueOf(i10)});
        }
        Intent intentB = android.taobao.windvane.jsbridge.api.c.b("com.alibaba.aliexpresshd.notification.delete.action");
        intentB.setPackage(context.getPackageName());
        try {
            intentB.putExtra("task_uuid", pushMessageExt.getTask_uuid());
            intentB.putExtra("url", pushMessageExt.getUrl());
            intentB.putExtra("title", pushMessageExt.getSubject());
            intentB.putExtra("seid", pushMessageExt.getSeid());
            intentB.putExtra("AliAgooMsgID", pushMessageExt.messageId);
            intentB.putExtra("agoo_notify_id", i10);
            return intentB;
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
            aj1.j.f("Page_Push", "buildDeleteIntent_Error", map);
            return intentB;
        }
    }

    public static void b(Context context, PushMessageExt pushMessageExt, zi.b bVar, PendingIntent pendingIntent, int i10, long j10, boolean z10) {
        Context context2;
        androidx.core.app.v vVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568624592")) {
            iSurgeon.surgeon$dispatch("568624592", new Object[]{context, pushMessageExt, bVar, pendingIntent, Integer.valueOf(i10), Long.valueOf(j10), Boolean.valueOf(z10)});
            return;
        }
        try {
            com.aliexpress.service.utils.l.a("PushMessageHelper", "buildNotification,requestCode:" + i10 + ",receivedTimeMillis:" + j10 + ",isScreenOffWhenReceived:" + z10, new Object[0]);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, vg.f.f16674b.incrementAndGet(), a(context, pushMessageExt, i10), 201326592);
            androidx.core.app.v vVar2 = new androidx.core.app.v(zi.d.f17477b.f17478a, null);
            Notification notification = vVar2.f1759z;
            notification.icon = 2131232394;
            if (!ug.a.g().m(pushMessageExt) || !ug.a.g().l()) {
                vVar2.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            sf.a.a("PushMessageHelper", "requestCode:" + i10 + ",currentTimeMillis:" + jCurrentTimeMillis);
            vVar2.f1738e = androidx.core.app.v.b(pushMessageExt.getSubject());
            vVar2.f1739f = androidx.core.app.v.b(pushMessageExt.getDetail());
            vVar2.f1740g = pendingIntent;
            notification.deleteIntent = broadcast;
            vVar2.f1744k = 2;
            notification.when = jCurrentTimeMillis;
            vVar2.c(true);
            e.g(vVar2, pushMessageExt);
            Bundle bundle = new Bundle();
            try {
                bundle.putString("pushMessage", JSON.toJSONString(pushMessageExt));
                bundle.putInt("notifyId", i10);
                bundle.putLong("msg_received_time_millis", j10);
                sf.a.a("PushMessageHelper", "bundle put push,currentTimeMillis:" + jCurrentTimeMillis);
                bundle.putBoolean("is_update_msg_type", j(pushMessageExt));
            } catch (Throwable th2) {
                HashMap map = new HashMap();
                map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage() + CodeInputView.EMPTY_TEXT);
                aj1.j.f("Page_Push", "PushMessageToJSONError", map);
            }
            vVar2.f1750q = bundle;
            if (v.a()) {
                vVar2.f1752s = 1;
            }
            f(vVar2, pushMessageExt.exts);
            if (q.a()) {
                context2 = context;
                q.e(context2, vVar2, null);
            } else {
                context2 = context;
                if (Build.VERSION.SDK_INT < 26) {
                    if (TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(pushMessageExt.sound)) {
                        vVar2.i(e(context2));
                    } else if (q.c(pushMessageExt.sound)) {
                        q.e(context2, vVar2, null);
                    }
                }
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 26) {
                vVar = vVar2;
                ah.l.a(context2, q.d(pushMessageExt.sound) ? "ae.channel.id.sound" : "ae.channel.id", context2.getString(2131889284), 4, context2.getString(2131889281), pushMessageExt, vVar);
            } else {
                vVar = vVar2;
                if (i11 < 24) {
                    bVar.a(pushMessageExt.getSubject(), pushMessageExt.getDetail());
                }
            }
            if (h()) {
                vVar.A = true;
                c(i10, vVar, pushMessageExt);
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-808783972") ? ((Boolean) iSurgeon2.surgeon$dispatch("-808783972", new Object[0])).booleanValue() : b.b().contains("doubleExposure")) {
                if (z10) {
                    c(i10, vVar, pushMessageExt);
                }
            } else {
                sf.a.b("PushMessageHelper", "AppGlobalPushManager.unSupport bucketId:" + b.b());
            }
        } catch (Throwable th3) {
            HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c("PushMessageHelper", d8.b.a("BuildNotification_Error:", th3), new Object[0]);
            mapC.put(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage());
            aj1.j.f("Page_Push", "BuildNotification_Error", mapC);
        }
    }

    public static void c(int i10, androidx.core.app.v vVar, PushMessageExt pushMessageExt) {
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-230060542")) {
            iSurgeon.surgeon$dispatch("-230060542", new Object[]{vVar, pushMessageExt, Integer.valueOf(i10)});
            return;
        }
        try {
            if (ug.a.g().m(pushMessageExt)) {
                ug.a.g().c(pushMessageExt, vVar, i10, new a(i10, vVar, pushMessageExt));
                i11 = i10;
            } else if (TextUtils.isEmpty(pushMessageExt.getImg())) {
                i11 = i10;
                new qg.e(vVar, pushMessageExt.getIcon(), i11).c();
            } else {
                i11 = i10;
                new qg.b(vVar, i11, pushMessageExt.getIcon(), pushMessageExt.getImg(), ((PushMessage) pushMessageExt).detail).d();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "998206770")) {
                iSurgeon2.surgeon$dispatch("998206770", new Object[]{pushMessageExt, Integer.valueOf(i11)});
            } else if (pushMessageExt.enableHeadsup) {
                rg.c.e(i11, pushMessageExt.messageId);
            }
        } catch (Throwable th2) {
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage());
            aj1.j.f("Page_Push", "buildNotificationInner_Error", map);
        }
    }

    public static Intent d(Context context, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949206348")) {
            return (Intent) iSurgeon.surgeon$dispatch("-1949206348", new Object[]{context, Integer.valueOf(i10)});
        }
        Intent intent = new Intent(context, (Class<?>) NotificationDispatcherActivity.class);
        intent.putExtra("NotificationDispatcherActivity_intent_key_data_type", "TaobaoIntentService");
        intent.putExtra("agoo_notify_id", i10);
        intent.putExtra("command", "message_readed");
        return intent;
    }

    public static Uri e(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076297148")) {
            return (Uri) iSurgeon.surgeon$dispatch("2076297148", new Object[]{context});
        }
        return Uri.parse("android.resource://" + context.getPackageName() + "/2131820551");
    }

    public static void f(androidx.core.app.v vVar, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-146023742")) {
            iSurgeon.surgeon$dispatch("-146023742", new Object[]{vVar, map});
            return;
        }
        if (map != null) {
            String str = map.get(TaobaoIntentService.THREAD_ID);
            sf.a.a("push_flow_", "setGroup(threadId);threadId: " + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            vVar.f1747n = str;
        }
    }

    public static boolean g(Context context) {
        StatusBarNotification[] activeNotifications;
        String string;
        String message = CodeInputView.EMPTY_TEXT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450064150")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1450064150", new Object[]{context})).booleanValue();
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        try {
            if (Build.VERSION.SDK_INT >= 23 && (activeNotifications = notificationManager.getActiveNotifications()) != null && activeNotifications.length != 0) {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (statusBarNotification.getId() != Integer.MAX_VALUE && (string = statusBarNotification.getNotification().extras.getString("pushMessage")) != null) {
                        try {
                            if (xg.g.n((PushMessageExt) JSON.parseObject(string, PushMessageExt.class))) {
                                return true;
                            }
                        } catch (Throwable th2) {
                            HashMap map = new HashMap();
                            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage() != null ? th2.getMessage() : CodeInputView.EMPTY_TEXT);
                            aj1.j.f("Page_Push", "parse_message_error", map);
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th3) {
            HashMap map2 = new HashMap();
            if (th3.getMessage() != null) {
                message = th3.getMessage();
            }
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, message);
            aj1.j.f("Page_Push", "getActiveNotifications_error", map2);
            return false;
        }
    }

    public static boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2041728605") ? ((Boolean) iSurgeon.surgeon$dispatch("2041728605", new Object[0])).booleanValue() : b.b().contains("renew");
    }

    public static boolean i(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204150159")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1204150159", new Object[]{context})).booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            sf.a.a("PushMessageHelper", "isInteractive start:" + jCurrentTimeMillis);
            boolean zIsInteractive = ((PowerManager) context.getSystemService("power")).isInteractive();
            sf.a.a("PushMessageHelper", "isInteractive end,cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return !zIsInteractive;
        } catch (Throwable th2) {
            sf.a.b("PushMessageHelper", "isInteractive error:" + th2.getMessage());
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage() != null ? th2.getMessage() : CodeInputView.EMPTY_TEXT);
            aj1.j.f("Page_Push", "isInteractive_Error", map);
            sf.a.a("PushMessageHelper", "isInteractive error,end,cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return false;
        }
    }

    public static boolean j(PushMessageExt pushMessageExt) {
        Seid seidA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286273321")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1286273321", new Object[]{pushMessageExt})).booleanValue();
        }
        if (pushMessageExt != null && (seidA = l.a(pushMessageExt)) != null) {
            String bizType = seidA.getBizType();
            String bizCode = seidA.getBizCode();
            if ("2000".equals(bizType) && ("00".equals(bizCode) || "01".equals(bizCode) || "02".equals(bizCode) || "03".equals(bizCode) || "04".equals(bizCode))) {
                return true;
            }
            if ("2001".equals(bizType) && "03".equals(bizCode)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @RequiresApi(api = 23)
    public static void k(Context context) {
        String str;
        String str2;
        Bundle bundle;
        StatusBarNotification[] statusBarNotificationArr;
        int i10;
        int i11;
        String str3;
        xg.h hVar;
        float fH;
        xg.h hVar2;
        String str4;
        Context context2 = context;
        String str5 = AHESnapshotModel.KEY_ERROR_MSG;
        String str6 = "Page_Push";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335918023")) {
            iSurgeon.surgeon$dispatch("-1335918023", new Object[]{context2});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        xg.h hVar3 = xg.h.f16915a;
        long jA = hVar3.a();
        long j10 = jCurrentTimeMillis - jA;
        float fI = k.i() * 60.0f * 60.0f * 1000.0f;
        StringBuilder sbA = androidx.concurrent.futures.a.a(jCurrentTimeMillis, "renewPush start,currentTimeMillis:", ",lastShowTimeMillis:");
        sbA.append(jA);
        sbA.append(",duration:");
        sbA.append(j10);
        sbA.append(",unlockTriggerUpdateNotifyFatigueMs:");
        sbA.append(fI);
        sf.a.a("PushMessageHelper", sbA.toString());
        if (j10 < fI) {
            sf.a.b("PushMessageHelper", "renewPush timeMillis not allowed,duration:" + j10);
            return;
        }
        if (!b.a()) {
            sf.a.b("PushMessageHelper", "renewPush switch off ");
            return;
        }
        if (!k.k(tg0.e.q().g())) {
            sf.a.b("PushMessageHelper", "renewPush country switch off");
            return;
        }
        try {
            StatusBarNotification[] activeNotifications = ((NotificationManager) context2.getSystemService("notification")).getActiveNotifications();
            if (activeNotifications == null || activeNotifications.length == 0) {
                sf.a.b("PushMessageHelper", "renewPush 0 activeNotifications");
                return;
            }
            Arrays.sort(activeNotifications, new n());
            try {
                int length = activeNotifications.length;
                int i12 = 0;
                while (i12 < length) {
                    StatusBarNotification statusBarNotification = activeNotifications[i12];
                    if (statusBarNotification.getId() == Integer.MAX_VALUE || (bundle = statusBarNotification.getNotification().extras) == null) {
                        statusBarNotificationArr = activeNotifications;
                        i10 = length;
                        i11 = i12;
                        str = str5;
                        str4 = str6;
                        hVar2 = hVar3;
                    } else {
                        String string = bundle.getString("pushMessage");
                        int i13 = bundle.getInt("notifyId");
                        if (bundle.getBoolean("is_update_msg_type")) {
                            ?? sb2 = new StringBuilder();
                            sb2.append("renewPush,notifyId:");
                            sb2.append(i13);
                            sf.a.a("PushMessageHelper", sb2.toString());
                            long j11 = bundle.getLong("msg_received_time_millis");
                            if (string != null) {
                                statusBarNotificationArr = activeNotifications;
                                i10 = length;
                                long j12 = jCurrentTimeMillis - j11;
                                i11 = i12;
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                str = str5;
                                try {
                                    if (InstrumentAPI.support(iSurgeon2, "28269118")) {
                                        str3 = str6;
                                        hVar = hVar3;
                                        try {
                                            fH = ((Float) iSurgeon2.surgeon$dispatch("28269118", new Object[0])).floatValue();
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str2 = str3;
                                            HashMap map = new HashMap();
                                            map.put(str, th.getMessage());
                                            aj1.j.f(str2, "renewPush_error", map);
                                            sf.a.b("PushMessageHelper", "renewPush error:" + th.getMessage());
                                            return;
                                        }
                                    } else {
                                        str3 = str6;
                                        hVar = hVar3;
                                        fH = h() ? k.h() : k.g();
                                    }
                                    float f10 = fH * 60.0f * 60.0f * 1000.0f;
                                    sf.a.a("PushMessageHelper", "msg receivedTimeMillis:" + j11 + ",currentTimeMillis:" + jCurrentTimeMillis + ",delta:" + j12 + ",unlockTriggerUpdateNotifyDurationMs:" + f10);
                                    if (j12 >= f10) {
                                        sf.a.b("PushMessageHelper", "msg receivedTimeMillis not allowed");
                                    } else {
                                        try {
                                            try {
                                                PushMessageExt pushMessageExt = (PushMessageExt) JSON.parseObject(string, PushMessageExt.class);
                                                if (!xg.g.n(pushMessageExt) && j(pushMessageExt)) {
                                                    zi.d.b(context2).getClass();
                                                    zi.b bVarA = zi.d.a();
                                                    androidx.core.app.v vVar = bVarA.f17476a;
                                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                                    bVarA.f17476a.f1759z.icon = InstrumentAPI.support(iSurgeon3, "-497329649") ? ((Integer) iSurgeon3.surgeon$dispatch("-497329649", new Object[0])).intValue() : 2131232394;
                                                    vVar.c(true);
                                                    bVarA.f17476a.f1744k = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                                                    vVar.h(BitmapFactory.decodeResource(context2.getResources(), 2131232401));
                                                    bVarA.c(pushMessageExt.getSubject());
                                                    String detail = pushMessageExt.getDetail();
                                                    if (TextUtils.isEmpty(detail)) {
                                                        detail = zi.b.b();
                                                    }
                                                    bVarA.f17476a.d(detail);
                                                    vVar.f(-1);
                                                    if (pushMessageExt.isWeb()) {
                                                        Intent intentA = rg.c.a(context2, d(context2, i13), i13);
                                                        intentA.setFlags(335544320);
                                                        intentA.putExtra("url", pushMessageExt.getUrl());
                                                        intentA.putExtra("title", pushMessageExt.getSubject());
                                                        intentA.putExtra("from", "push");
                                                        intentA.putExtra("type", "icbu_ae_web");
                                                        intentA.putExtra("seid", pushMessageExt.getSeid());
                                                        intentA.putExtra("task_uuid", pushMessageExt.getTask_uuid());
                                                        intentA.putExtra("AliAgooMsgID", pushMessageExt.messageId);
                                                        intentA.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt));
                                                        intentA.putExtra("customUIType", ug.a.g().f(pushMessageExt));
                                                        b(context2, pushMessageExt, bVarA, PendingIntent.getActivity(context2, i13, intentA, com.aliexpress.common.util.k.a(134217728)), i13, j11, bundle.getBoolean("is_screen_off_when_received"));
                                                        HashMap map2 = new HashMap();
                                                        map2.put("url", pushMessageExt.getUrl());
                                                        sb2 = str3;
                                                        aj1.j.d((String) sb2, "renewPush", map2);
                                                        hVar.c(System.currentTimeMillis());
                                                        sf.a.a("PushMessageHelper", "renewPush success");
                                                        return;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str2 = sb2;
                                                HashMap map3 = new HashMap();
                                                map3.put(str, th.getMessage());
                                                aj1.j.f(str2, "renewPush_error", map3);
                                                sf.a.b("PushMessageHelper", "renewPush error:" + th.getMessage());
                                                return;
                                            }
                                        } catch (Throwable unused) {
                                            hVar2 = hVar;
                                            str4 = str3;
                                            aj1.j.f(str4, "parse_message_error", (Map) null);
                                        }
                                    }
                                    hVar2 = hVar;
                                    str4 = str3;
                                } catch (Throwable th4) {
                                    th = th4;
                                    str2 = str6;
                                    HashMap map4 = new HashMap();
                                    map4.put(str, th.getMessage());
                                    aj1.j.f(str2, "renewPush_error", map4);
                                    sf.a.b("PushMessageHelper", "renewPush error:" + th.getMessage());
                                    return;
                                }
                            }
                        }
                        statusBarNotificationArr = activeNotifications;
                        i10 = length;
                        i11 = i12;
                        str = str5;
                        str4 = str6;
                        hVar2 = hVar3;
                    }
                    i12 = i11 + 1;
                    context2 = context;
                    str6 = str4;
                    hVar3 = hVar2;
                    activeNotifications = statusBarNotificationArr;
                    length = i10;
                    str5 = str;
                }
            } catch (Throwable th5) {
                th = th5;
                str = str5;
            }
        } catch (Throwable th6) {
            HashMap map5 = new HashMap();
            map5.put(AHESnapshotModel.KEY_ERROR_MSG, th6.getMessage() != null ? th6.getMessage() : CodeInputView.EMPTY_TEXT);
            aj1.j.f("Page_Push", "getActiveNotifications_error", map5);
        }
    }
}
