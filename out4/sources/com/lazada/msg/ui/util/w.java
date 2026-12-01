package com.lazada.msg.ui.util;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.api.pojo.PushMessage;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.NotificationTrackProvider;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ NotificationTrackProvider.NoticeEvent a;

        public a(NotificationTrackProvider.NoticeEvent noticeEvent) {
            this.a = noticeEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1927475557")) {
                iSurgeon.surgeon$dispatch("-1927475557", new Object[]{this});
                return;
            }
            NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
            if (notificationTrackProvider != null) {
                NotificationTrackProvider.NoticeEvent noticeEvent = this.a;
                String str = (String) noticeEvent.getExtras().get("agooMsgId");
                String str2 = (String) noticeEvent.getExtras().get("agooTaskId");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                notificationTrackProvider.onAgooDismissMsg(n.a(), str, str2);
            }
        }
    }

    public static void a(Context context, AccsMessage accsMessage, String str) {
        JSONObject object;
        JSONObject jSONObject;
        Set<String> setKeySet;
        JSONObject jSONObject2;
        String jSONString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1066382304")) {
            iSurgeon.surgeon$dispatch("1066382304", new Object[]{context, accsMessage, str});
            return;
        }
        PushMessage pushMessage = accsMessage.originMessage;
        if (pushMessage == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("NotificationDispatcherActivity_intent_key_data_type", "moduleMessage_".concat(str));
        bundle.putString("type", pushMessage.getMsgType());
        bundle.putString("from", "push");
        if (pushMessage.isWeb() || pushMessage.isPromotion() || pushMessage.isTrendAlert()) {
            bundle.putString("url", pushMessage.getUrl());
            bundle.putString("title", pushMessage.getSubject());
        }
        if (pushMessage.isOrderStatusMsg()) {
            bundle.putString("orderId", (String) pushMessage.args.get("orderId"));
        }
        String str2 = accsMessage.trace;
        if (str2 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1358607831")) {
                jSONString = (String) iSurgeon2.surgeon$dispatch("1358607831", new Object[]{str2});
            } else {
                try {
                    JSONObject object2 = JSON.parseObject(str2);
                    jSONString = (object2 == null || (jSONObject2 = object2.getJSONObject("utClick")) == null || !jSONObject2.containsKey("args")) ? null : jSONObject2.getJSONObject("args").toJSONString();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (!TextUtils.isEmpty(jSONString)) {
                bundle.putString("seid", jSONString);
            }
        }
        a9.f.a(context, bundle, "https://m.aliexpress.com/app/notification_dispatcher.html");
        NotificationTrackProvider.NoticeEvent noticeEvent = accsMessage.noticeEvent;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-339083540")) {
            iSurgeon3.surgeon$dispatch("-339083540", new Object[]{noticeEvent});
        } else if (noticeEvent != null) {
            NotificationTrackProvider.NoticeEvent noticeEventBuild = new NotificationTrackProvider.NoticeEvent.Builder().copyFrom(noticeEvent).setPhase(NotificationTrackProvider.Phase.CLICK).setSubPhase("before2Dispatcher").build();
            try {
                com.aliexpress.service.utils.l.a("MessagePushUtils", "trackMsgClkResult: data:" + JSON.toJSONString(noticeEventBuild), new Object[0]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            to1.e.b().c(new x(noticeEventBuild, noticeEvent), "trackMsgClkResult");
        }
        String str3 = accsMessage.trace;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "254188351")) {
            iSurgeon4.surgeon$dispatch("254188351", new Object[]{str3});
            return;
        }
        if (TextUtils.isEmpty(str3) || (object = JSON.parseObject(str3)) == null || (jSONObject = object.getJSONObject("utClick")) == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject3 = jSONObject.getJSONObject("args");
            if (jSONObject3 != null && (setKeySet = jSONObject3.keySet()) != null) {
                for (String str4 : setKeySet) {
                    map.put(str4, jSONObject3.getString(str4));
                }
            }
            ke.i.F("push", jSONObject.getString("clickName"), map);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public static void b(Context context, AccsMessage accsMessage) {
        NotificationTrackProvider.NoticeEvent noticeEvent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "527620361")) {
            iSurgeon.surgeon$dispatch("527620361", new Object[]{context, accsMessage});
        } else {
            if (accsMessage.originMessage == null || (noticeEvent = accsMessage.noticeEvent) == null) {
                return;
            }
            to1.e.b().c(new a(noticeEvent), "messageBoxDelete");
        }
    }
}
