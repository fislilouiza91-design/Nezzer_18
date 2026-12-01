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
import j61.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessageBoxPushDeleteReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Intent createIntent(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888087194")) {
            return (Intent) iSurgeon.surgeon$dispatch("-888087194", new Object[]{context});
        }
        Intent intent = new Intent();
        intent.setAction(context.getPackageName() + ".intent.action.messagebox_push_delete");
        intent.setPackage(context.getPackageName());
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AccsMessage accsMessage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987940974")) {
            iSurgeon.surgeon$dispatch("-987940974", new Object[]{this, context, intent});
            return;
        }
        if (!a.b().k()) {
            l.c("MessageBoxPushDeleteReceiver", "not login", new Object[0]);
            return;
        }
        if (intent == null || intent.getAction() == null) {
            l.c("MessageBoxPushDeleteReceiver", "onReceive, action is null", new Object[0]);
            return;
        }
        try {
            accsMessage = (AccsMessage) intent.getSerializableExtra("message");
        } catch (Exception e) {
            l.d("MessageBoxPushDeleteReceiver", e, new Object[0]);
            accsMessage = null;
        }
        if (accsMessage == null) {
            l.c("MessageBoxPushDeleteReceiver", "onReceive, push msg is null", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1878773398")) {
            iSurgeon2.surgeon$dispatch("-1878773398", new Object[]{this, accsMessage});
        } else if (accsMessage.noticeEvent != null) {
            NotificationTrackProvider.NoticeEvent.Builder builder = new NotificationTrackProvider.NoticeEvent.Builder();
            builder.copyFrom(accsMessage.noticeEvent).setPhase(NotificationTrackProvider.Phase.DELETE).setSubPhase(NotificationTrackProvider.SubPhase.START.getName());
            NotificationTrackProvider.NoticeEvent noticeEventBuild = builder.build();
            NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
            if (notificationTrackProvider != null) {
                notificationTrackProvider.onTrackEvent(noticeEventBuild);
            }
        }
        w.b(context, accsMessage);
    }
}
