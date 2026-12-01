package com.alibaba.aliexpresshd;

import ah.b;
import aj1.j;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.taobao.windvane.embed.a;
import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import androidx.p004work.impl.utils.d;
import com.alibaba.aliexpresshd.notification.PushMessageExt;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.aliexpress.service.utils.l;
import com.taobao.agoo.BaseNotifyClickActivity;
import dh.p;
import eu0.i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ThirdNotificationClickActivity extends BaseNotifyClickActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038039132")) {
            return (String) iSurgeon.surgeon$dispatch("-1038039132", new Object[]{th2});
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(th2.getClass().getName());
            sb2.append(": ");
            sb2.append(th2.getMessage());
            sb2.append("###");
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace != null) {
                sb2.append("StackTrace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    sb2.append("###");
                    sb2.append(stackTraceElement.toString());
                }
            }
            return sb2.toString();
        } catch (Exception e10) {
            i.a("ThirdNotificationClickActivity_getStackTrace", e10);
            l.d("ThirdNotificationClickActivity", e10, new Object[0]);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1870649724")) {
            iSurgeon.surgeon$dispatch("1870649724", new Object[]{str, str2});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("type", str);
            map.put("detail", str2);
            j.g("ThirdNotificationClickedProcessMessageError", map);
        } catch (Exception e10) {
            i.a("ThirdNotificationClickActivity_monitorProcessMessageError", e10);
            l.d("ThirdNotificationClickActivity", e10, new Object[0]);
        }
    }

    public final boolean c() {
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286218130")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1286218130", new Object[]{this})).booleanValue();
        }
        try {
            z10 = getApplicationInfo().targetSdkVersion >= 26 && Build.VERSION.SDK_INT >= 26;
        } catch (Exception e10) {
            i.a("ThirdNotificationClickActivity_processMessage", e10);
            l.d("ThirdNotificationClickActivity", e10, new Object[0]);
        }
        l.a("ThirdNotificationClickActivity", d.a("needCompatOreoNotification|", z10), new Object[0]);
        return z10;
    }

    public final void d(Intent intent) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2097850467")) {
            iSurgeon.surgeon$dispatch("2097850467", new Object[]{this, intent});
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str2 : extras.keySet()) {
                StringBuilder sbB = v.b(str2, " : ");
                sbB.append(extras.get(str2) != null ? extras.get(str2) : "NULL");
                l.c("ThirdNotificationClickActivity", sbB.toString(), new Object[0]);
            }
        }
        String stringExtra = intent.getStringExtra("body");
        l.a("ThirdNotificationClickActivity", a.c("onMessage: ", stringExtra), new Object[0]);
        if (TextUtils.isEmpty(stringExtra)) {
            l.c("ThirdNotificationClickActivity", "onEmptyMessage", new Object[0]);
            b("param", "message empty");
            finish();
            return;
        }
        String strA = b.a(stringExtra);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-959628135")) {
            str = "orderId";
            iSurgeon2.surgeon$dispatch("-959628135", new Object[]{strA});
        } else {
            str = "orderId";
            try {
                HashMap map = new HashMap();
                map.put("dataType", strA);
                p.a("ThirdNotificationClickedProcessMessageStarted", map);
                j.e("ThirdNotificationClickedProcessMessageStarted", map);
            } catch (Exception e10) {
                i.a("ThirdNotificationClickActivity_monitorProcessMessageStarted", e10);
                l.d("ThirdNotificationClickActivity", e10, new Object[0]);
            }
        }
        try {
            Intent intent2 = new Intent();
            intent2.putExtra("id", intent.getStringExtra("id"));
            intent2.putExtra("body", intent.getStringExtra("body"));
            intent2.putExtra("task_id", intent.getStringExtra("task_id"));
            try {
                intent2.putExtra("key_ae_app_is_active", String.valueOf(!isTaskRoot()));
                intent2.setAction("com.alibaba.aliexpresshd.intent.action.message_third_notification_push_click");
                if (c()) {
                    TaobaoIntentService.sendImplicitBroadcast(this, intent2);
                } else {
                    sendBroadcast(intent2);
                }
            } catch (Throwable th2) {
                i.b("ThirdNotificationClickActivity_processMessage", th2);
                l.d("ThirdNotificationClickActivity", th2, new Object[0]);
            }
        } catch (Throwable th3) {
            i.b("ThirdNotificationClickActivity_processMessage", th3);
            l.d("ThirdNotificationClickActivity", th3, new Object[0]);
        }
        try {
            int i10 = ie.a.f14040a;
            Map map2 = (Map) JSON.parseObject(stringExtra, Map.class);
            boolean z10 = ("system".equals(strA) || "im".equals(strA)) ? false : true;
            if (map2.get("title") == null) {
                l.c("ThirdNotificationClickActivity", "message has no title", new Object[0]);
                if (z10) {
                    b("param", "message has no title");
                }
                finish();
                return;
            }
            PushMessageExt pushMessageExt = (PushMessageExt) JSON.parseObject((String) map2.get("title"), PushMessageExt.class);
            if (pushMessageExt == null) {
                if (z10) {
                    b("param", "title cast PushMessageExt failed");
                }
                finish();
                return;
            }
            Intent intent3 = new Intent((Context) this, (Class<?>) NotificationDispatcherActivity.class);
            intent3.putExtra("NotificationDispatcherActivity_intent_key_data_type", strA);
            intent3.putExtra("type", pushMessageExt.getMsgType());
            intent3.putExtra("seid", pushMessageExt.getSeid());
            intent3.putExtra("task_uuid", pushMessageExt.getTask_uuid());
            intent3.putExtra("pageFrom", "push");
            intent3.setFlags(335544320);
            if (pushMessageExt.getUrl() != null) {
                intent3.putExtra("url", pushMessageExt.getUrl());
            }
            if (pushMessageExt.getSubject() != null) {
                intent3.putExtra("title", pushMessageExt.getSubject());
            }
            if (pushMessageExt.getArgs() != null) {
                String str3 = str;
                if (pushMessageExt.getArgs().get(str3) != null) {
                    intent3.putExtra(str3, (String) pushMessageExt.getArgs().get(str3));
                }
            }
            String str4 = ((PushMessage) pushMessageExt).msgType;
            if (str4 != null && str4.equals("icbu_ae_gdpr_ge")) {
                intent3.putExtra("isGem", "true");
            }
            startActivity(intent3);
            finish();
        } catch (Throwable th4) {
            i.b("ThirdNotificationClickActivity_processMessage", th4);
            b("exception", a(th4));
            l.d("ThirdNotificationClickActivity", th4, new Object[0]);
            finish();
        }
    }

    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576309103")) {
            iSurgeon.surgeon$dispatch("-1576309103", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        try {
            HashMap map = new HashMap();
            p.a("ThirdNotificationClicked", map);
            j.e("ThirdNotificationClicked", map);
        } catch (Exception e10) {
            i.a("ThirdNotificationClickActivity_onCreate", e10);
            l.a("ThirdNotificationClickActivity", " onCreate ", new Object[]{e10});
        }
    }

    public void onMessage(Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904905055")) {
            iSurgeon.surgeon$dispatch("-904905055", new Object[]{this, intent});
            return;
        }
        super.onMessage(intent);
        try {
            d(intent);
        } catch (Throwable th2) {
            i.b("ThirdNotificationClickActivity_onMessage", th2);
            b("exception", a(th2));
            l.b("ThirdNotificationClickActivity", "processMessage occur error", th2, new Object[0]);
            finish();
        }
    }
}
