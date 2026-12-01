package com.taobao.message.ripple.channel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.network.IConnectionReceiver;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.constant.ChannelConstants;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.tao.messagekit.core.Contants.Constant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessagePushReceiver extends BroadcastReceiver implements IConnectionReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "MessagePushReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "910502178")) {
            iSurgeon.surgeon$dispatch("910502178", new Object[]{this, context, intent});
            return;
        }
        String action = intent.getAction();
        MessageLog.e(TAG, "onReceive: " + intent.getExtras());
        if (ChannelConstants.MESSAGE_PUSH_RECEIVER_ACTION.equals(action)) {
            try {
                Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.channel.MessagePushReceiver.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void execute() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-64026369")) {
                            iSurgeon2.surgeon$dispatch("-64026369", new Object[]{this});
                            return;
                        }
                        String stringExtra = intent.getStringExtra(ChannelConstants.SESSION_VIEW_ID_INTENT_KEY);
                        String stringExtra2 = intent.getStringExtra("messageId");
                        intent.getStringExtra("userId");
                        String stringExtra3 = intent.getStringExtra(ChannelConstants.SELLER_ID);
                        String stringExtra4 = intent.getStringExtra(ChannelConstants.BUYER_USER_ID);
                        String stringExtra5 = intent.getStringExtra(ChannelConstants.SEND_TIME);
                        String stringExtra6 = intent.getStringExtra(ChannelConstants.DIRECTION);
                        intent.getIntExtra(ChannelConstants.NAMESPACE_INTENT_KEY, 1);
                        intent.getIntExtra(ChannelConstants.ACCOUNTTYPE_INTENT_KEY, 1);
                        String identifier = ConfigManager.getInstance().getLoginAdapter() != null ? ConfigManager.getInstance().getLoginAdapter().getIdentifier() : "";
                        MessageDatasource messageDatasource = (MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, identifier);
                        if (SessionIdSwitch.isEnabled()) {
                            stringExtra = SessionIdSyncDataFilter.selectPushId(identifier, stringExtra, intent.getStringExtra("secSessionViewId"));
                            if (TextUtils.isEmpty(stringExtra)) {
                                SessionIdDiagnostics.detail("push_event_dispatch", "SKIPPED", "未取得可用会话 ID，停止本次通知事件分发，不代表消息已删除", new Object[]{TLogEventConst.PARAM_UPLOAD_REASON, "EMPTY_SELECTED_SESSION_ID"});
                                return;
                            }
                        }
                        if (messageDatasource == null) {
                            MessageLog.e(MessagePushReceiver.TAG, "onReceive: messageDatasource is null, identifier=" + identifier);
                            return;
                        }
                        synchronized (messageDatasource) {
                            Event event = new Event();
                            event.type = EventType.MessageChangedTypeNew.name();
                            event.name = "newMessageFromAgoo";
                            HashMap map = new HashMap();
                            map.put(ChannelConstants.SESSION_VIEW_ID_INTENT_KEY, new Code(stringExtra));
                            map.put("messageId", new Code(stringExtra2));
                            map.put("identifier", identifier);
                            map.put("syncModeType", Constant.Monitor.PULL_RATE);
                            event.content = map;
                            messageDatasource.postEvent(event);
                        }
                        if (ConfigManager.getInstance().getMessageUTTrackProvider() != null) {
                            ConfigManager.getInstance().getMessageUTTrackProvider().onMessageAgooReceive(stringExtra2, stringExtra5, stringExtra6, stringExtra4, stringExtra3);
                        }
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void onReceive(String str, Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147104280")) {
            iSurgeon.surgeon$dispatch("1147104280", new Object[]{this, str, map});
        } else if (map != null) {
            onReceive((Context) map.get("agooContext"), (Intent) map.get("agooIntent"));
        }
    }
}
