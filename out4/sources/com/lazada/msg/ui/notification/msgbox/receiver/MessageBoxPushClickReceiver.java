package com.lazada.msg.ui.notification.msgbox.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.lazada.msg.ui.util.w;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.NotificationTrackProvider;
import com.taobao.message.kit.util.MessageLog;
import j61.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageBoxPushClickReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Intent createIntent(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119985737")) {
            return (Intent) iSurgeon.surgeon$dispatch("-1119985737", new Object[]{context});
        }
        Intent intent = new Intent();
        intent.setAction(context.getPackageName() + ".intent.action.messagebox_push_click");
        intent.setPackage(context.getPackageName());
        return intent;
    }

    public final void a(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158402340")) {
            iSurgeon.surgeon$dispatch("158402340", new Object[]{this, accsMessage});
            return;
        }
        if (accsMessage.noticeEvent != null) {
            NotificationTrackProvider.NoticeEvent.Builder builder = new NotificationTrackProvider.NoticeEvent.Builder();
            builder.copyFrom(accsMessage.noticeEvent).setPhase(NotificationTrackProvider.Phase.CLICK).setSubPhase(NotificationTrackProvider.SubPhase.START.getName());
            NotificationTrackProvider.NoticeEvent noticeEventBuild = builder.build();
            NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
            if (notificationTrackProvider != null) {
                notificationTrackProvider.onTrackEvent(noticeEventBuild);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AccsMessage accsMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1363600861")) {
            iSurgeon.surgeon$dispatch("-1363600861", new Object[]{this, context, intent});
            return;
        }
        if (!a.b().k()) {
            l.c("MessageBoxPushClickReceiver", "not login", new Object[0]);
            return;
        }
        if (intent == null || intent.getAction() == null) {
            l.c("MessageBoxPushClickReceiver", "onReceive, action is null", new Object[0]);
            return;
        }
        try {
            try {
                accsMessage = (AccsMessage) intent.getSerializableExtra("message");
            } catch (Exception e) {
                l.d("MessageBoxPushClickReceiver", e, new Object[0]);
                accsMessage = null;
            }
            if (accsMessage == null) {
                l.c("MessageBoxPushClickReceiver", "onReceive, push msg is null", new Object[0]);
            } else {
                a(accsMessage);
                w.a(context, accsMessage, "MessageBoxPushClickReceiver");
            }
        } catch (RuntimeException e2) {
            MessageLog.e("MessageBoxPushClickReceiver", e2, new Object[0]);
        }
    }
}
