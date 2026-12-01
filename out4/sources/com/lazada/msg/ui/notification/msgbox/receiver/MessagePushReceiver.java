package com.lazada.msg.ui.notification.msgbox.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.global.message.ripple.push.AccsMessage;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.provider.LoginProvider;
import com.taobao.message.kit.provider.NotificationTrackProvider;
import com.taobao.message.kit.util.MessageLog;
import java.io.Serializable;
import to1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MessagePushReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String MESSAGE_INTENT_KEY = "message";
    public static final String MESSAGE_PUSH_RECEIVER_ACTION = ".intent.action.MESSAGEBOX_PUSH_RECEIVE";
    public static final String TAG = "MessagePushReceiver";

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ AccsMessage a;

        public a(AccsMessage accsMessage) {
            this.a = accsMessage;
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [T, com.alibaba.global.message.ripple.push.AccsMessage] */
        @Override // java.lang.Runnable
        public final void run() {
            EventChannelSupport eventChannelSupport;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-812998049")) {
                iSurgeon.surgeon$dispatch("-812998049", new Object[]{this});
                return;
            }
            String strAccess$000 = MessagePushReceiver.access$000(MessagePushReceiver.this);
            if (TextUtils.isEmpty(strAccess$000) || (eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, strAccess$000)) == null) {
                return;
            }
            Event event = new Event();
            event.type = "show_notification";
            event.name = "msgbox_from_agoo";
            event.content = this.a;
            eventChannelSupport.postEvent(event);
        }
    }

    public static String access$000(MessagePushReceiver messagePushReceiver) {
        messagePushReceiver.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123678110")) {
            return (String) iSurgeon.surgeon$dispatch("-1123678110", new Object[]{messagePushReceiver});
        }
        LoginProvider loginAdapter = ConfigManager.getInstance().getLoginAdapter();
        if (loginAdapter == null) {
            return null;
        }
        return loginAdapter.getIdentifier();
    }

    public static Intent createIntent(Context context, AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-203023907")) {
            return (Intent) iSurgeon.surgeon$dispatch("-203023907", new Object[]{context, accsMessage});
        }
        Intent intent = new Intent();
        intent.setAction(context.getPackageName() + MESSAGE_PUSH_RECEIVER_ACTION);
        intent.setPackage(context.getPackageName());
        intent.putExtra("message", (Serializable) accsMessage);
        return intent;
    }

    public final void a(AccsMessage accsMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "437507485")) {
            iSurgeon.surgeon$dispatch("437507485", new Object[]{this, accsMessage});
            return;
        }
        if (accsMessage.noticeEvent != null) {
            NotificationTrackProvider.NoticeEvent.Builder builder = new NotificationTrackProvider.NoticeEvent.Builder();
            builder.copyFrom(accsMessage.noticeEvent).setSubPhase(NotificationTrackProvider.SubPhase.SUCCESS.getName());
            NotificationTrackProvider.NoticeEvent noticeEventBuild = builder.build();
            NotificationTrackProvider notificationTrackProvider = ConfigManager.getInstance().getNotificationTrackProvider();
            if (notificationTrackProvider != null) {
                notificationTrackProvider.onTrackEvent(noticeEventBuild);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265673260")) {
            iSurgeon.surgeon$dispatch("265673260", new Object[]{this, context, intent});
            return;
        }
        String action = intent.getAction();
        MessageLog.d(TAG, "onReceive action: " + action);
        if ((context.getPackageName() + MESSAGE_PUSH_RECEIVER_ACTION).equals(action)) {
            try {
                MessageLog.d(TAG, "onReceive data: " + intent.getExtras());
                AccsMessage accsMessage = (AccsMessage) intent.getSerializableExtra("message");
                if (accsMessage == null) {
                    return;
                }
                a(accsMessage);
                e.b().c(new a(accsMessage), "MessagePushReceiver-onReceive");
            } catch (Exception e) {
                e.printStackTrace();
                kp1.a.n(TAG, "onReceive", e);
            }
        }
    }
}
