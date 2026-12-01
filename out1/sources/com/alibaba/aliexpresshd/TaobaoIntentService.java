package com.alibaba.aliexpresshd;

import aj1.j;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.api.c;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.app.q;
import androidx.core.app.v;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.aliexpresshd.notification.Seid;
import com.alibaba.aliexpresshd.push.automaticallyopen.AutomaticallyOpenManager;
import com.alibaba.aliexpresshd.push.n;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.aliexpress.module.message.service.IMessageService;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import dh.k;
import dh.o;
import dh.p;
import eu0.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import kotlin.NoWhenBranchMatchedException;
import org.android.agoo.control.BaseIntentService;
import qg.b;
import qg.e;
import vg.f;
import xg.g;
import zi.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TaobaoIntentService extends BaseIntentService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ACTION = "com.alibaba.aliexpresshd.action";
    public static final String ALIEXPRESS_LOGISTICS_REMINDER_CHANNEL_ID = "ae_ls_id";
    public static final String ALIEXPRESS_TRANSACTION_REMINDER_CHANNEL_ID = "ae_ts_id";
    public static final String CHANNEL_ID = "channel_id";
    public static final String FROM = "push";
    public static final String INTERRUPTION_LEVEL = "interruption-level";
    public static final String PUSH_CUSTOM_AUDIO = "notification_sound_shake.mp3";
    public static final String PUSH_CUSTOM_AUDIO2 = "push_smile_sound.mp3";
    public static final String THREAD_ID = "thread-id";
    public static final String TIME_SENSITIVE = "time-sensitive";
    public static final String UPDATE_MSG = "com.alibaba.aliexpresshd.updateMsg";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Random f8130a = new Random(System.currentTimeMillis());

    public class a implements ug.a.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PushMessageExt f8131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f8132b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ v f8133c;

        public a(int i10, v vVar, PushMessageExt pushMessageExt) {
            this.f8131a = pushMessageExt;
            this.f8132b = i10;
            this.f8133c = vVar;
        }

        @Override // ug.a.e
        public final void onFailure() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "414326130")) {
                iSurgeon.surgeon$dispatch("414326130", new Object[]{this});
                return;
            }
            PushMessageExt pushMessageExt = this.f8131a;
            boolean zIsEmpty = TextUtils.isEmpty(pushMessageExt.getImg());
            v vVar = this.f8133c;
            if (zIsEmpty) {
                new e(vVar, pushMessageExt.getIcon(), this.f8132b).c();
            } else {
                new b(vVar, this.f8132b, pushMessageExt.getIcon(), pushMessageExt.getImg(), ((PushMessage) pushMessageExt).detail).d();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // ug.a.e
        public final void onSuccess() throws NoWhenBranchMatchedException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1355984807")) {
                iSurgeon.surgeon$dispatch("-1355984807", new Object[]{this});
            } else {
                AutomaticallyOpenManager.g(this.f8131a, this.f8132b, AutomaticallyOpenManager.OpenType.RECEIVE_PUSH);
            }
        }
    }

    public static int getNotificationIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151747799")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1151747799", new Object[0])).intValue();
        }
        return 2131232394;
    }

    public static void sendImplicitBroadcast(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2113702153")) {
            iSurgeon.surgeon$dispatch("2113702153", new Object[]{context, intent});
            return;
        }
        for (ResolveInfo resolveInfo : context.getPackageManager().queryBroadcastReceivers(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            context.sendBroadcast(intent2);
            resolveInfo.toString();
        }
    }

    public final void a(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048441372")) {
            iSurgeon.surgeon$dispatch("-2048441372", new Object[]{this, map});
            return;
        }
        try {
            if (f()) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    map2.put(entry.getKey(), entry.getValue().toString());
                }
                p.a("TaobaoIntentService_onMessage_PushContent", map2);
                j.e("TaobaoIntentService_onMessage_PushContent", map2);
            }
        } catch (Exception e10) {
            i.a("TaobaoIntentService_addMonitor", e10);
            l.a("TaobaoIntentService", e10.getMessage(), new Object[0]);
        }
    }

    public final Intent b(Context context, PushMessageExt pushMessageExt, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353210252")) {
            return (Intent) iSurgeon.surgeon$dispatch("-353210252", new Object[]{this, context, pushMessageExt, Integer.valueOf(i10)});
        }
        Intent intentB = c.b("com.alibaba.aliexpresshd.notification.delete.action");
        intentB.setPackage(context.getPackageName());
        try {
            intentB.putExtra("task_uuid", pushMessageExt.getTask_uuid());
            intentB.putExtra("url", pushMessageExt.getUrl());
            intentB.putExtra("title", pushMessageExt.getSubject());
            intentB.putExtra("seid", pushMessageExt.getSeid());
            intentB.putExtra("AliAgooMsgID", pushMessageExt.messageId);
            intentB.putExtra("agoo_notify_id", i10);
            return intentB;
        } catch (Exception e10) {
            HashMap map = new HashMap();
            q.d(e10, new StringBuilder(), CodeInputView.EMPTY_TEXT, map, AHESnapshotModel.KEY_ERROR_MSG);
            j.f("Page_Push", "buildDeleteIntent_Error", map);
            return intentB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0259 A[PHI: r0 r2 r4 r6
      0x0259: PHI (r0v35 int) = (r0v34 int), (r0v38 int) binds: [B:39:0x01e8, B:50:0x024e] A[DONT_GENERATE, DONT_INLINE]
      0x0259: PHI (r2v15 java.lang.String) = (r2v14 java.lang.String), (r2v21 java.lang.String) binds: [B:39:0x01e8, B:50:0x024e] A[DONT_GENERATE, DONT_INLINE]
      0x0259: PHI (r4v13 java.lang.String) = (r4v12 java.lang.String), (r4v17 java.lang.String) binds: [B:39:0x01e8, B:50:0x024e] A[DONT_GENERATE, DONT_INLINE]
      0x0259: PHI (r6v15 java.lang.String) = (r6v14 java.lang.String), (r6v17 java.lang.String) binds: [B:39:0x01e8, B:50:0x024e] A[DONT_GENERATE, DONT_INLINE]] */
    @SuppressLint({"RemoteViewLayout"})
    public final void c(Context context, PushMessageExt pushMessageExt, zi.b bVar, PendingIntent pendingIntent, int i10) {
        Context context2;
        PushMessageExt pushMessageExt2;
        v vVar;
        int i11;
        int i12;
        String str;
        String str2 = "bundle put push,currentTimeMillis:";
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2052102170")) {
            iSurgeon.surgeon$dispatch("-2052102170", new Object[]{this, context, pushMessageExt, bVar, pendingIntent, Integer.valueOf(i10)});
            return;
        }
        try {
            l.a("TaobaoIntentService", "buildNotification,msgType:" + pushMessageExt.getMsgType() + ",msgId:" + pushMessageExt.messageId + ",enableHeadsup:" + pushMessageExt.enableHeadsup + ",requestCode:" + i10, new Object[0]);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, f.f16674b.incrementAndGet(), b(context, pushMessageExt, i10), 201326592);
            v vVar2 = new v(d.f17477b.f17478a, null);
            Notification notification = vVar2.f1759z;
            notification.icon = 2131232394;
            if (!ug.a.g().m(pushMessageExt) || !ug.a.g().l()) {
                vVar2.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                xg.a.a("TaobaoIntentService", "requestCode:" + i10 + ",currentTimeMillis:" + jCurrentTimeMillis);
                vVar2.f1738e = v.b(pushMessageExt.getSubject());
                vVar2.f1739f = v.b(pushMessageExt.getDetail());
                vVar2.f1740g = pendingIntent;
                notification.deleteIntent = broadcast;
                vVar2.f1744k = 2;
                notification.when = jCurrentTimeMillis;
                vVar2.c(true);
                dh.e.g(vVar2, pushMessageExt);
                Bundle bundle = new Bundle();
                try {
                    bundle.putString("pushMessage", JSON.toJSONString(pushMessageExt));
                    bundle.putInt("notifyId", i10);
                    bundle.putLong("msg_received_time_millis", jCurrentTimeMillis);
                    sf.a.a("TaobaoIntentService", "bundle put push,currentTimeMillis:" + jCurrentTimeMillis);
                    bundle.putBoolean("is_update_msg_type", o.j(pushMessageExt));
                    boolean zI = o.i(context);
                    sf.a.a("TaobaoIntentService", "isScreenOff:" + zI);
                    bundle.putBoolean("is_screen_off_when_received", zI);
                    sf.a.a("TaobaoIntentService", "bundle put notifyId:" + i10);
                } catch (Throwable th2) {
                    HashMap map = new HashMap();
                    map.put(AHESnapshotModel.KEY_ERROR_MSG, th2.getMessage() + CodeInputView.EMPTY_TEXT);
                    j.f("Page_Push", "PushMessageToJSONError", map);
                }
                vVar2.f1750q = bundle;
                if (dh.v.a()) {
                    vVar2.f1752s = 1;
                }
                e(vVar2, pushMessageExt.exts);
                if (dh.q.a()) {
                    context2 = context;
                    dh.q.e(context2, vVar2, null);
                } else {
                    context2 = context;
                    if (Build.VERSION.SDK_INT < 26) {
                        if (PUSH_CUSTOM_AUDIO.equals(pushMessageExt.sound)) {
                            vVar2.i(d());
                        } else if (dh.q.c(pushMessageExt.sound)) {
                            dh.q.e(context2, vVar2, null);
                        }
                    }
                }
                int i13 = Build.VERSION.SDK_INT;
                try {
                    if (i13 >= 26) {
                        int iJ = j(pushMessageExt);
                        String str3 = "ae.channel.id";
                        String string = getString(2131889284);
                        String string2 = getString(2131889281);
                        Map<String, String> map2 = pushMessageExt.exts;
                        if (map2 == null) {
                            String str4 = string;
                            i12 = iJ;
                            str = str4;
                        } else {
                            if (x.a(map2.get(INTERRUPTION_LEVEL), TIME_SENSITIVE)) {
                                String str5 = map2.get(CHANNEL_ID);
                                if (x.a(str5, ALIEXPRESS_TRANSACTION_REMINDER_CHANNEL_ID)) {
                                    string = getString(2131889286);
                                    string2 = getString(2131889285);
                                } else if (x.a(str5, ALIEXPRESS_LOGISTICS_REMINDER_CHANNEL_ID)) {
                                    string = getString(2131889283);
                                    string2 = getString(2131889282);
                                }
                                str3 = str5;
                                iJ = 4;
                            }
                            String strD = dh.e.d(pushMessageExt);
                            sf.a.a("TaobaoIntentService", "serverCategory:" + strD);
                            if ("bigAlarm".equals(strD)) {
                                j.f("Page_Push", "BigAlarm_From", (Map) null);
                                str = string;
                                i12 = 4;
                            } else {
                                String str6 = string;
                                i12 = iJ;
                                str = str6;
                            }
                        }
                        if (dh.q.d(pushMessageExt.sound)) {
                            str3 = str3 + ".sound";
                        }
                        ah.l.a(context2, str3, str, i12, string2, pushMessageExt, vVar2);
                        vVar = vVar2;
                        pushMessageExt2 = pushMessageExt;
                    } else {
                        pushMessageExt2 = pushMessageExt;
                        vVar = vVar2;
                        if (i13 < 24) {
                            bVar.a(pushMessageExt2.getSubject(), pushMessageExt2.getDetail());
                        }
                    }
                    if (ug.a.g().m(pushMessageExt2)) {
                        ug.a.g().c(pushMessageExt2, vVar, i10, new a(i10, vVar, pushMessageExt2));
                        i11 = i10;
                    } else {
                        if (TextUtils.isEmpty(pushMessageExt2.getImg())) {
                            i11 = i10;
                            new e(vVar, pushMessageExt2.getIcon(), i11).c();
                        } else {
                            i11 = i10;
                            new b(vVar, i11, pushMessageExt2.getIcon(), pushMessageExt2.getImg(), ((PushMessage) pushMessageExt2).detail).d();
                        }
                        AutomaticallyOpenManager.g(pushMessageExt2, i11, AutomaticallyOpenManager.OpenType.RECEIVE_PUSH);
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-536262056")) {
                        iSurgeon2.surgeon$dispatch("-536262056", new Object[]{this, pushMessageExt2, Integer.valueOf(i11)});
                    } else if (pushMessageExt2.enableHeadsup) {
                        rg.c.e(i11, pushMessageExt2.messageId);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    HashMap mapC = com.alibaba.sky.auth.user.pojo.a.c(str2, d8.b.a("BuildNotification_Error:", th), new Object[0]);
                    mapC.put(AHESnapshotModel.KEY_ERROR_MSG, th.getMessage());
                    j.f("Page_Push", "BuildNotification_Error", mapC);
                }
            } catch (Throwable th4) {
                th = th4;
                str2 = "TaobaoIntentService";
                HashMap mapC2 = com.alibaba.sky.auth.user.pojo.a.c(str2, d8.b.a("BuildNotification_Error:", th), new Object[0]);
                mapC2.put(AHESnapshotModel.KEY_ERROR_MSG, th.getMessage());
                j.f("Page_Push", "BuildNotification_Error", mapC2);
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final Uri d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358272756")) {
            return (Uri) iSurgeon.surgeon$dispatch("1358272756", new Object[]{this});
        }
        return Uri.parse("android.resource://" + getPackageName() + "/2131820551");
    }

    public final void e(v vVar, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328678552")) {
            iSurgeon.surgeon$dispatch("-328678552", new Object[]{this, vVar, map});
            return;
        }
        if (map != null) {
            String str = map.get(THREAD_ID);
            sf.a.a("push_flow_", "setGroup(threadId);threadId: " + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            vVar.f1747n = str;
        }
    }

    public final boolean f() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499414257")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1499414257", new Object[]{this})).booleanValue();
        }
        Map configs = OrangeConfig.getInstance().getConfigs("push_analytics");
        if (configs == null || (str = (String) configs.get("pushSentEnabled")) == null) {
            return false;
        }
        return TextUtils.equals(str, "true");
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1544483218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1544483218", new Object[]{this})).booleanValue();
        }
        try {
            return getApplicationInfo().targetSdkVersion >= 26 && Build.VERSION.SDK_INT >= 26;
        } catch (Exception e10) {
            i.a("TaobaoIntentService_needCompatOreoNotification", e10);
            l.d("TaobaoIntentService", e10, new Object[0]);
            return false;
        }
    }

    public final void h(Context context, boolean z10, boolean z11, boolean z12, boolean z13, PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912837188")) {
            iSurgeon.surgeon$dispatch("-1912837188", new Object[]{this, context, Boolean.valueOf(z10), Boolean.valueOf(z11), Boolean.valueOf(z12), Boolean.valueOf(z13), pushMessageExt});
            return;
        }
        if (pushMessageExt.isMsg() && z10 && !z12) {
            Intent intent = new Intent(UPDATE_MSG);
            intent.putExtra("push", (Serializable) pushMessageExt);
            if (g()) {
                sendImplicitBroadcast(context, intent);
            } else {
                context.sendBroadcast(intent);
            }
        }
        if (pushMessageExt.isOrderMsg() && z11 && !z13) {
            Intent intent2 = new Intent(UPDATE_MSG);
            intent2.putExtra("push", (Serializable) pushMessageExt);
            if (g()) {
                sendImplicitBroadcast(context, intent2);
            } else {
                context.sendBroadcast(intent2);
            }
        }
    }

    public final void i(PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2010606202")) {
            iSurgeon.surgeon$dispatch("2010606202", new Object[]{this, pushMessageExt});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("pushmsgid", pushMessageExt.getSeid());
            sf.a.a("push_flow_", "pushmsgid:" + pushMessageExt.getSeid());
            Seid seidA = dh.l.a(pushMessageExt);
            if (seidA != null) {
                sf.a.a("push_flow_", "trackMsgReceive bizType: " + seidA.getBizType() + ",bizCode:" + seidA.getBizCode());
            }
            map.put("pushmsgtype", pushMessageExt.getMsgType());
            AEApp aEApp = com.aidc.immortal.a.f6247a;
            if (g0.b(aEApp)) {
                if (aEApp.isApplicationForground()) {
                    map.put("appStatus", "active");
                } else {
                    map.put("appStatus", "inactive");
                }
            }
            if (g.n(pushMessageExt)) {
                map.put("fullScreenUi", "1");
                map.put("fullScreenUiType", g.i(pushMessageExt));
            }
            if (ug.a.g().m(pushMessageExt)) {
                map.put("customUi", "1");
                map.put("customUiType", ug.a.g().f(pushMessageExt));
            }
            if (AutomaticallyOpenManager.f(pushMessageExt)) {
                map.put("automaticallyOpen", "1");
            }
            map.put("jumpUrl", pushMessageExt.getUrl());
            map.putAll(dh.g.a());
            p.a("Event_Push_Receive", map);
            j.e("Event_Push_Receive", map);
        } catch (Exception e10) {
            l.d("TaobaoIntentService", e10, new Object[0]);
            HashMap map2 = new HashMap();
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, e10.getMessage());
            j.f("Page_Push", "trackMsgReceive_Error", map2);
        }
    }

    @RequiresApi(api = 24)
    public final int j(PushMessageExt pushMessageExt) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780910980")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1780910980", new Object[]{this, pushMessageExt})).intValue();
        }
        if (dh.v.a()) {
            return 4;
        }
        try {
            Map<String, String> map = pushMessageExt.exts;
            if (map == null) {
                return 4;
            }
            String str = map.get(Log.FIELD_NAME_PRIORITY);
            if (x.a(str, "HIGH")) {
                return 4;
            }
            if (x.a(str, "NORMAL")) {
                return 3;
            }
            return x.a(str, "LOW") ? 2 : 4;
        } catch (Exception e10) {
            i.a("TaobaoIntentService_tryGetPriorityConfig", e10);
            return 4;
        }
    }

    public void onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694340801")) {
            iSurgeon.surgeon$dispatch("-1694340801", new Object[]{this});
            return;
        }
        try {
            super.onCreate();
        } catch (Throwable th2) {
            i.b("TaobaoIntentService_onCreate", th2);
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-892769867")) {
            iSurgeon.surgeon$dispatch("-892769867", new Object[]{this});
        } else {
            super/*android.app.Service*/.onDestroy();
        }
    }

    public void onError(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2011714101")) {
            iSurgeon.surgeon$dispatch("-2011714101", new Object[]{this, context, str});
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:123:0x04e5 A[Catch: all -> 0x0357, TryCatch #6 {all -> 0x0357, blocks: (B:93:0x02f9, B:97:0x035d, B:101:0x0367, B:102:0x03b0, B:106:0x03ba, B:107:0x0408, B:111:0x0412, B:112:0x0472, B:116:0x047c, B:117:0x04d7, B:121:0x04df, B:123:0x04e5, B:124:0x0537, B:126:0x053b, B:128:0x0543, B:89:0x02ef), top: B:146:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:126:0x053b A[Catch: all -> 0x0357, TryCatch #6 {all -> 0x0357, blocks: (B:93:0x02f9, B:97:0x035d, B:101:0x0367, B:102:0x03b0, B:106:0x03ba, B:107:0x0408, B:111:0x0412, B:112:0x0472, B:116:0x047c, B:117:0x04d7, B:121:0x04df, B:123:0x04e5, B:124:0x0537, B:126:0x053b, B:128:0x0543, B:89:0x02ef), top: B:146:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0543 A[Catch: all -> 0x0357, TRY_LEAVE, TryCatch #6 {all -> 0x0357, blocks: (B:93:0x02f9, B:97:0x035d, B:101:0x0367, B:102:0x03b0, B:106:0x03ba, B:107:0x0408, B:111:0x0412, B:112:0x0472, B:116:0x047c, B:117:0x04d7, B:121:0x04df, B:123:0x04e5, B:124:0x0537, B:126:0x053b, B:128:0x0543, B:89:0x02ef), top: B:146:0x02ef }] */
    /* JADX WARN: Code duplicated, block: B:146:0x02ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0109 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:42:0x00ff, B:44:0x0109, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x012f, B:52:0x0133, B:36:0x00f0), top: B:141:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0110 A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:42:0x00ff, B:44:0x0109, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x012f, B:52:0x0133, B:36:0x00f0), top: B:141:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x012f A[Catch: all -> 0x00f6, TryCatch #3 {all -> 0x00f6, blocks: (B:42:0x00ff, B:44:0x0109, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x012f, B:52:0x0133, B:36:0x00f0), top: B:141:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0133 A[Catch: all -> 0x00f6, TRY_LEAVE, TryCatch #3 {all -> 0x00f6, blocks: (B:42:0x00ff, B:44:0x0109, B:46:0x0110, B:48:0x0114, B:49:0x011b, B:51:0x012f, B:52:0x0133, B:36:0x00f0), top: B:141:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0238 A[Catch: all -> 0x0221, TryCatch #1 {all -> 0x0221, blocks: (B:59:0x01a9, B:61:0x01fd, B:64:0x0210, B:66:0x0216, B:68:0x021c, B:71:0x0228, B:73:0x0238, B:77:0x0256, B:74:0x0249, B:76:0x024d), top: B:138:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0249 A[Catch: all -> 0x0221, TryCatch #1 {all -> 0x0221, blocks: (B:59:0x01a9, B:61:0x01fd, B:64:0x0210, B:66:0x0216, B:68:0x021c, B:71:0x0228, B:73:0x0238, B:77:0x0256, B:74:0x0249, B:76:0x024d), top: B:138:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x024d A[Catch: all -> 0x0221, TryCatch #1 {all -> 0x0221, blocks: (B:59:0x01a9, B:61:0x01fd, B:64:0x0210, B:66:0x0216, B:68:0x021c, B:71:0x0228, B:73:0x0238, B:77:0x0256, B:74:0x0249, B:76:0x024d), top: B:138:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x02b1 A[Catch: all -> 0x0593, TryCatch #2 {all -> 0x0593, blocks: (B:79:0x0263, B:81:0x027d, B:83:0x02b1, B:84:0x02b5), top: B:139:0x0263 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x02f9 A[Catch: all -> 0x0357, TryCatch #6 {all -> 0x0357, blocks: (B:93:0x02f9, B:97:0x035d, B:101:0x0367, B:102:0x03b0, B:106:0x03ba, B:107:0x0408, B:111:0x0412, B:112:0x0472, B:116:0x047c, B:117:0x04d7, B:121:0x04df, B:123:0x04e5, B:124:0x0537, B:126:0x053b, B:128:0x0543, B:89:0x02ef), top: B:146:0x02ef }] */
    public void onMessage(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        Pair pairCheckIMAgooPush;
        Intent intent2;
        Object obj;
        String str4;
        Map<String, Object> map;
        boolean zK;
        boolean zK2;
        boolean zK3;
        boolean zK4;
        PushMessageExt pushMessageExt;
        ISurgeon iSurgeon;
        PushMessageExt pushMessageExt2;
        int iNextInt;
        zi.b bVarA;
        String detail;
        String str5;
        String str6;
        String str7;
        String str8;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-297547267")) {
            iSurgeon2.surgeon$dispatch("-297547267", new Object[]{this, context, intent});
            return;
        }
        String stringExtra = intent.getStringExtra("body");
        sf.a.a("push_flow_", "onUserMessage: " + stringExtra);
        if (TextUtils.isEmpty(stringExtra) || context == null || context.getResources() == null || context.getPackageManager() == null) {
            return;
        }
        String strA = ah.b.a(stringExtra);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1797708939")) {
            iSurgeon3.surgeon$dispatch("-1797708939", new Object[]{strA});
        } else {
            try {
                HashMap map2 = new HashMap();
                map2.put("dataType", strA);
                p.a("TaobaoIntentServiceProcessMessageStarted", map2);
                j.e("TaobaoIntentServiceProcessMessageStarted", map2);
            } catch (Throwable th2) {
                i.b("TaobaoIntentService_monitorProcessMessageStarted", th2);
                l.d("TaobaoIntentService", th2, new Object[0]);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1397466728")) {
            iSurgeon4.surgeon$dispatch("-1397466728", new Object[]{this, context, intent});
            str = "icbu_ae_gdpr_ge";
            str2 = "icbu_ae_gdpr";
            str3 = "orderId";
        } else {
            try {
                IMessageService iMessageService = (IMessageService) li.a.f14610b.a(IMessageService.class);
                String stringExtra2 = intent.getStringExtra("id");
                String stringExtra3 = intent.getStringExtra("body");
                str = "icbu_ae_gdpr_ge";
                try {
                    String stringExtra4 = intent.getStringExtra("task_id");
                    if (iMessageService != null) {
                        try {
                            pairCheckIMAgooPush = iMessageService.checkIMAgooPush(stringExtra2, stringExtra3, stringExtra4);
                            str2 = "icbu_ae_gdpr";
                            str3 = "orderId";
                        } catch (NoSuchMethodError e10) {
                            i.b("TaobaoIntentService_notifyIM", e10);
                            str2 = "icbu_ae_gdpr";
                            str3 = "orderId";
                            try {
                                l.d("TaobaoIntentService", e10, new Object[0]);
                                pairCheckIMAgooPush = null;
                            } catch (Throwable th3) {
                                th = th3;
                                i.b("TaobaoIntentService_notifyIM", th);
                                l.d("TaobaoIntentService", th, new Object[0]);
                            }
                        }
                        if (pairCheckIMAgooPush != null || ((Boolean) pairCheckIMAgooPush.first).booleanValue()) {
                            intent2 = new Intent();
                            if (pairCheckIMAgooPush != null && (obj = pairCheckIMAgooPush.second) != null) {
                                intent2.putExtra("extra_agoo_push_message", (Serializable) obj);
                            }
                            intent2.putExtra("id", stringExtra2);
                            intent2.putExtra("body", stringExtra3);
                            intent2.putExtra("task_id", stringExtra4);
                            intent2.setAction("com.aliexpress.module.imsdk.agoo.ImAgooReceiver.receive_agoo_msg");
                            if (g()) {
                                sendImplicitBroadcast(context, intent2);
                            } else {
                                context.sendBroadcast(intent2);
                            }
                        }
                    } else {
                        str2 = "icbu_ae_gdpr";
                        str3 = "orderId";
                    }
                    pairCheckIMAgooPush = null;
                    if (pairCheckIMAgooPush != null) {
                        intent2 = new Intent();
                        if (pairCheckIMAgooPush != null) {
                            intent2.putExtra("extra_agoo_push_message", (Serializable) obj);
                        }
                        intent2.putExtra("id", stringExtra2);
                        intent2.putExtra("body", stringExtra3);
                        intent2.putExtra("task_id", stringExtra4);
                        intent2.setAction("com.aliexpress.module.imsdk.agoo.ImAgooReceiver.receive_agoo_msg");
                        if (g()) {
                            sendImplicitBroadcast(context, intent2);
                        } else {
                            context.sendBroadcast(intent2);
                        }
                    } else {
                        intent2 = new Intent();
                        if (pairCheckIMAgooPush != null) {
                            intent2.putExtra("extra_agoo_push_message", (Serializable) obj);
                        }
                        intent2.putExtra("id", stringExtra2);
                        intent2.putExtra("body", stringExtra3);
                        intent2.putExtra("task_id", stringExtra4);
                        intent2.setAction("com.aliexpress.module.imsdk.agoo.ImAgooReceiver.receive_agoo_msg");
                        if (g()) {
                            sendImplicitBroadcast(context, intent2);
                        } else {
                            context.sendBroadcast(intent2);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str2 = "icbu_ae_gdpr";
                    str3 = "orderId";
                    i.b("TaobaoIntentService_notifyIM", th);
                    l.d("TaobaoIntentService", th, new Object[0]);
                    int i10 = ie.a.f14040a;
                    map = (Map) JSON.parseObject(stringExtra, Map.class);
                    a(map);
                    boolean zK5 = ib0.a.c().k("isPromotion", true);
                    boolean zK6 = ib0.a.c().k("isPromotionRbm", false);
                    zK = ib0.a.c().k("isMsg", true);
                    zK2 = ib0.a.c().k("notificationOrderMessageFlag", true);
                    zK3 = ib0.a.c().k("isMsgRbm", false);
                    zK4 = ib0.a.c().k("notificationOrderMessageRbmFlag", false);
                    boolean zK7 = ib0.a.c().k("notificationPriceReduction", true);
                    try {
                        boolean zK8 = ib0.a.c().k("notificationPriceReductionRbm", false);
                        boolean zK9 = ib0.a.c().k("notificationOrderStatusFlag", true);
                        boolean zK10 = ib0.a.c().k("notificationOrderStatusRbmFlag", false);
                        boolean zK11 = ib0.a.c().k("notificationTrendAlertFlag", true);
                        boolean zK12 = ib0.a.c().k("notificationTrendAlertRbmFlag", false);
                        boolean zK13 = ib0.a.c().k("notificationUGCFlag", true);
                        boolean zK14 = ib0.a.c().k("notificationUGCRbmFlag", false);
                        if (map.get("title") == null) {
                            return;
                        }
                        if (!k.s()) {
                        }
                        pushMessageExt.messageId = intent.getStringExtra("id");
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1186872011")) {
                            iSurgeon.surgeon$dispatch("1186872011", new Object[]{this, intent, pushMessageExt});
                        } else if (pushMessageExt.enableHeadsup) {
                            uf.a.a(new com.alibaba.aliexpress.android.search.core.ahe.holder.l(intent, pushMessageExt, 2));
                        }
                        i(pushMessageExt);
                        try {
                            h(context, zK, zK2, zK3, zK4, pushMessageExt);
                            pushMessageExt2 = pushMessageExt;
                            iNextInt = this.f8130a.nextInt(1000000);
                            d.b(context).getClass();
                            bVarA = d.a();
                            v vVar = bVarA.f17476a;
                            bVarA.f17476a.f1759z.icon = getNotificationIcon();
                            vVar.c(true);
                            bVarA.f17476a.f1744k = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                            vVar.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                            bVarA.c(pushMessageExt2.getSubject());
                            detail = pushMessageExt2.getDetail();
                            if (TextUtils.isEmpty(detail)) {
                                detail = zi.b.b();
                            }
                            bVarA.f17476a.d(detail);
                            vVar.f(-1);
                            str4 = "TaobaoIntentService";
                            if (!pushMessageExt2.isWeb()) {
                                try {
                                    if (!pushMessageExt2.isUGC()) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    sf.a.b(str4, "onMessage error:" + th.getMessage());
                                    HashMap map3 = new HashMap();
                                    map3.put("message", stringExtra + CodeInputView.EMPTY_TEXT);
                                    map3.put(AHESnapshotModel.KEY_ERROR_MSG, th.getMessage());
                                    j.f("Page_Push", "onMessage_Error", map3);
                                    return;
                                }
                            } else if (!pushMessageExt2.isUGC()) {
                            }
                            if (pushMessageExt2.isStart()) {
                                Intent intentA = rg.c.a(context, intent, iNextInt);
                                intentA.putExtra("type", pushMessageExt2.getMsgType());
                                intentA.putExtra("seid", pushMessageExt2.getSeid());
                                intentA.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                                intentA.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                                intentA.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                                intentA.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                                pushMessageExt2 = pushMessageExt2;
                                c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                            }
                            if (pushMessageExt2.isWishListMsg()) {
                                Intent intentA2 = rg.c.a(context, intent, iNextInt);
                                intentA2.setFlags(335544320);
                                intentA2.putExtra("type", pushMessageExt2.getMsgType());
                                intentA2.putExtra("seid", pushMessageExt2.getSeid());
                                intentA2.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                                intentA2.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                                intentA2.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                                intentA2.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                                pushMessageExt2 = pushMessageExt2;
                                c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA2, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                            }
                            if (pushMessageExt2.isOrderStatusMsg()) {
                                Intent intentA3 = rg.c.a(context, intent, iNextInt);
                                intentA3.setFlags(335544320);
                                zi.b bVar = bVarA;
                                String str9 = str3;
                                intentA3.putExtra(str9, (String) pushMessageExt2.getArgs().get(str9));
                                intentA3.putExtra("from", "push");
                                intentA3.putExtra("type", pushMessageExt2.getMsgType());
                                intentA3.putExtra("seid", pushMessageExt2.getSeid());
                                intentA3.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                                intentA3.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                                intentA3.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                                intentA3.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                                bVarA = bVar;
                                c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA3, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                            }
                            if (pushMessageExt2.isTrendAlert()) {
                                Intent intentA4 = rg.c.a(context, intent, iNextInt);
                                intentA4.setFlags(335544320);
                                intentA4.putExtra("url", pushMessageExt2.getUrl());
                                intentA4.putExtra("title", pushMessageExt2.getSubject());
                                intentA4.putExtra("from", r5);
                                intentA4.putExtra("type", "icbu_ae_trends_alert");
                                intentA4.putExtra("seid", pushMessageExt2.getSeid());
                                intentA4.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                                intentA4.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                                intentA4.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                                intentA4.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                                c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA4, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                            }
                            str5 = ((PushMessage) pushMessageExt2).msgType;
                            if (str5 != null) {
                                str8 = str2;
                                if (str5.equals(str8)) {
                                    Intent intentA5 = rg.c.a(context, intent, iNextInt);
                                    intentA5.setFlags(335544320);
                                    intentA5.putExtra("from", r5);
                                    intentA5.putExtra("type", str8);
                                    intentA5.putExtra("seid", pushMessageExt2.getSeid());
                                    intentA5.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                                    intentA5.putExtra("isGem", "false");
                                    intentA5.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                                    intentA5.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                                    intentA5.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                                    bVarA = bVarA;
                                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA5, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                                }
                            }
                            str6 = ((PushMessage) pushMessageExt2).msgType;
                            if (str6 != null) {
                                str7 = str;
                                if (str6.equals(str7)) {
                                    Intent intentA6 = rg.c.a(context, intent, iNextInt);
                                    intentA6.setFlags(335544320);
                                    intentA6.putExtra("from", r5);
                                    intentA6.putExtra("type", str7);
                                    intentA6.putExtra("seid", pushMessageExt2.getSeid());
                                    intentA6.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                                    intentA6.putExtra("isGem", "true");
                                    intentA6.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                                    intentA6.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                                    intentA6.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA6, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            str4 = "TaobaoIntentService";
                            sf.a.b(str4, "onMessage error:" + th.getMessage());
                            HashMap map4 = new HashMap();
                            map4.put("message", stringExtra + CodeInputView.EMPTY_TEXT);
                            map4.put(AHESnapshotModel.KEY_ERROR_MSG, th.getMessage());
                            j.f("Page_Push", "onMessage_Error", map4);
                            return;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        str4 = "TaobaoIntentService";
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                str = "icbu_ae_gdpr_ge";
            }
        }
        try {
            int i11 = ie.a.f14040a;
            map = (Map) JSON.parseObject(stringExtra, Map.class);
            a(map);
            boolean zK15 = ib0.a.c().k("isPromotion", true);
            boolean zK16 = ib0.a.c().k("isPromotionRbm", false);
            zK = ib0.a.c().k("isMsg", true);
            zK2 = ib0.a.c().k("notificationOrderMessageFlag", true);
            zK3 = ib0.a.c().k("isMsgRbm", false);
            zK4 = ib0.a.c().k("notificationOrderMessageRbmFlag", false);
            boolean zK17 = ib0.a.c().k("notificationPriceReduction", true);
            boolean zK18 = ib0.a.c().k("notificationPriceReductionRbm", false);
            boolean zK19 = ib0.a.c().k("notificationOrderStatusFlag", true);
            boolean zK110 = ib0.a.c().k("notificationOrderStatusRbmFlag", false);
            boolean zK111 = ib0.a.c().k("notificationTrendAlertFlag", true);
            boolean zK112 = ib0.a.c().k("notificationTrendAlertRbmFlag", false);
            boolean zK113 = ib0.a.c().k("notificationUGCFlag", true);
            boolean zK114 = ib0.a.c().k("notificationUGCRbmFlag", false);
            if (map.get("title") == null && (pushMessageExt = (PushMessageExt) JSON.parseObject((String) map.get("title"), PushMessageExt.class)) != null) {
                if (!k.s() && n.a(pushMessageExt)) {
                    n.b(pushMessageExt);
                    return;
                }
                pushMessageExt.messageId = intent.getStringExtra("id");
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1186872011")) {
                    iSurgeon.surgeon$dispatch("1186872011", new Object[]{this, intent, pushMessageExt});
                } else if (pushMessageExt.enableHeadsup) {
                    uf.a.a(new com.alibaba.aliexpress.android.search.core.ahe.holder.l(intent, pushMessageExt, 2));
                }
                i(pushMessageExt);
                h(context, zK, zK2, zK3, zK4, pushMessageExt);
                pushMessageExt2 = pushMessageExt;
                iNextInt = this.f8130a.nextInt(1000000);
                d.b(context).getClass();
                bVarA = d.a();
                v vVar2 = bVarA.f17476a;
                bVarA.f17476a.f1759z.icon = getNotificationIcon();
                vVar2.c(true);
                bVarA.f17476a.f1744k = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                vVar2.h(BitmapFactory.decodeResource(context.getResources(), 2131232401));
                bVarA.c(pushMessageExt2.getSubject());
                detail = pushMessageExt2.getDetail();
                if (TextUtils.isEmpty(detail)) {
                    detail = zi.b.b();
                }
                bVarA.f17476a.d(detail);
                vVar2.f(-1);
                str4 = "TaobaoIntentService";
                if (!pushMessageExt2.isWeb() && zK15 && !zK16) {
                    Intent intentA7 = rg.c.a(context, intent, iNextInt);
                    intentA7.setFlags(335544320);
                    intentA7.putExtra("url", pushMessageExt2.getUrl());
                    intentA7.putExtra("title", pushMessageExt2.getSubject());
                    intentA7.putExtra("from", "push");
                    intentA7.putExtra("type", "icbu_ae_web");
                    intentA7.putExtra("seid", pushMessageExt2.getSeid());
                    intentA7.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                    intentA7.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                    intentA7.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                    intentA7.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                    bVarA = bVarA;
                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt, intentA7, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                } else if (!pushMessageExt2.isUGC() && zK113 && !zK114) {
                    Intent intentA8 = rg.c.a(context, intent, iNextInt);
                    intentA8.setFlags(335544320);
                    intentA8.putExtra("url", pushMessageExt2.getUrl());
                    intentA8.putExtra("title", pushMessageExt2.getSubject());
                    intentA8.putExtra("from", "push");
                    intentA8.putExtra("type", "icbu_ae_web");
                    intentA8.putExtra("seid", pushMessageExt2.getSeid());
                    intentA8.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                    intentA8.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                    intentA8.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                    intentA8.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                    bVarA = bVarA;
                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt, intentA8, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                }
                if (pushMessageExt2.isStart() && zK15 && !zK16) {
                    Intent intentA9 = rg.c.a(context, intent, iNextInt);
                    intentA9.putExtra("type", pushMessageExt2.getMsgType());
                    intentA9.putExtra("seid", pushMessageExt2.getSeid());
                    intentA9.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                    intentA9.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                    intentA9.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                    intentA9.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                    pushMessageExt2 = pushMessageExt2;
                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA9, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                }
                if (pushMessageExt2.isWishListMsg() && zK17 && !zK18) {
                    Intent intentA10 = rg.c.a(context, intent, iNextInt);
                    intentA10.setFlags(335544320);
                    intentA10.putExtra("type", pushMessageExt2.getMsgType());
                    intentA10.putExtra("seid", pushMessageExt2.getSeid());
                    intentA10.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                    intentA10.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                    intentA10.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                    intentA10.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                    pushMessageExt2 = pushMessageExt2;
                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA10, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                }
                if (pushMessageExt2.isOrderStatusMsg() && zK19 && !zK110) {
                    Intent intentA11 = rg.c.a(context, intent, iNextInt);
                    intentA11.setFlags(335544320);
                    zi.b bVar2 = bVarA;
                    String str10 = str3;
                    intentA11.putExtra(str10, (String) pushMessageExt2.getArgs().get(str10));
                    intentA11.putExtra("from", "push");
                    intentA11.putExtra("type", pushMessageExt2.getMsgType());
                    intentA11.putExtra("seid", pushMessageExt2.getSeid());
                    intentA11.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                    intentA11.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                    intentA11.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                    intentA11.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                    bVarA = bVar2;
                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA11, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                }
                if (pushMessageExt2.isTrendAlert() && zK111 && !zK112) {
                    Intent intentA12 = rg.c.a(context, intent, iNextInt);
                    intentA12.setFlags(335544320);
                    intentA12.putExtra("url", pushMessageExt2.getUrl());
                    intentA12.putExtra("title", pushMessageExt2.getSubject());
                    intentA12.putExtra("from", r5);
                    intentA12.putExtra("type", "icbu_ae_trends_alert");
                    intentA12.putExtra("seid", pushMessageExt2.getSeid());
                    intentA12.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                    intentA12.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                    intentA12.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                    intentA12.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                    c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA12, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                }
                str5 = ((PushMessage) pushMessageExt2).msgType;
                if (str5 != null) {
                    str8 = str2;
                    if (str5.equals(str8)) {
                        Intent intentA13 = rg.c.a(context, intent, iNextInt);
                        intentA13.setFlags(335544320);
                        intentA13.putExtra("from", r5);
                        intentA13.putExtra("type", str8);
                        intentA13.putExtra("seid", pushMessageExt2.getSeid());
                        intentA13.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                        intentA13.putExtra("isGem", "false");
                        intentA13.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                        intentA13.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                        intentA13.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                        bVarA = bVarA;
                        c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA13, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                    }
                }
                str6 = ((PushMessage) pushMessageExt2).msgType;
                if (str6 != null) {
                    str7 = str;
                    if (str6.equals(str7)) {
                        Intent intentA14 = rg.c.a(context, intent, iNextInt);
                        intentA14.setFlags(335544320);
                        intentA14.putExtra("from", r5);
                        intentA14.putExtra("type", str7);
                        intentA14.putExtra("seid", pushMessageExt2.getSeid());
                        intentA14.putExtra("task_uuid", pushMessageExt2.getTask_uuid());
                        intentA14.putExtra("isGem", "true");
                        intentA14.putExtra("AliAgooMsgID", pushMessageExt2.messageId);
                        intentA14.putExtra("isCustomUIType", ug.a.g().m(pushMessageExt2));
                        intentA14.putExtra("customUIType", ug.a.g().f(pushMessageExt2));
                        c(context, pushMessageExt2, bVarA, PendingIntent.getActivity(context, iNextInt + 1, intentA14, com.aliexpress.common.util.k.a(134217728)), iNextInt);
                    }
                }
            }
        } catch (Throwable th9) {
            th = th9;
            str4 = "TaobaoIntentService";
        }
    }

    public void onRegistered(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377319161")) {
            iSurgeon.surgeon$dispatch("377319161", new Object[]{this, context, str});
            return;
        }
        Intent intent = new Intent(ACTION);
        intent.putExtra("command", "registered");
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }
}
