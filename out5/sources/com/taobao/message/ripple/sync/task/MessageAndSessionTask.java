package com.taobao.message.ripple.sync.task;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.monitor.MsgKitTimeUtil;
import com.taobao.message.kit.monitor.utim.IMUTMonitorManager;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdFormat;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.SyncSessionDataSource;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.utils.RippleReachClientUtils;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.constant.SyncConstants;
import com.taobao.message.sync.executor.inter.BaseTask;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.message.sync.statis.pojo.ReachClientEvent;
import com.taobao.message.sync.util.SyncContext;
import com.taobao.message.sync.util.SyncReqScene;
import com.taobao.tao.powermsg.model.ReportInfo;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import d20.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageAndSessionTask extends BaseTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String ORANGE_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT = "enable_delete_message_in_current_chat";
    private static final String ORANGE_NAMESPACE_IM_CONFIG = "im_config";
    private static final String ORANGE_SP_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT = "im_config_enable_delete_message_in_current_chat";
    private List<Message> firstSyncMessages;
    private List<Message> hasMoreMessages;
    private List<Message> messages;
    private boolean postEvent;
    private List<Session> sessions;

    public MessageAndSessionTask() {
        this(true);
    }

    private void commitSuccessOrFail(boolean z, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938851554")) {
            iSurgeon.surgeon$dispatch("-938851554", new Object[]{this, Boolean.valueOf(z), str, str2});
        } else if (z) {
            MsgMonitor.commitSuccess("im", "constant_sync_mtop_success_to_db");
        } else {
            MsgMonitor.commitFail("im", "constant_sync_mtop_success_to_db", str, str2);
        }
    }

    private boolean handleMessages() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51676189")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-51676189", new Object[]{this})).booleanValue();
        }
        return saveMessage(this.messages, false, false) && saveMessage(this.firstSyncMessages, true, false) && saveMessage(this.hasMoreMessages, true, true);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private boolean handleSessions() throws Throwable {
        List<Session> list;
        boolean z;
        char c;
        DBDataResult<List<Session>> dBDataResultAddSessions;
        Iterator<Session> it;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798957298")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("798957298", new Object[]{this})).booleanValue();
        }
        MessageLog.d(SyncConstants.SYNC_TAG, "begin handleSessions");
        List<Session> list2 = this.sessions;
        if (list2 == null || list2.isEmpty()) {
            return true;
        }
        RippleReachClientUtils.onSessionReached(getSyncContext(), this.sessions, ReachClientEvent.PhaseType.DETAIL_DATA_RECEIVE);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap(this.sessions.size());
        for (Session session : this.sessions) {
            arrayList.add(session.getSessionCode());
            map.put(SessionCodeConverter.getSessionId(session.getSessionCode()), session.getSyncContext());
        }
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        CallContext callContextObtain = CallContext.obtain(identifier);
        Iterator<Session> it2 = this.sessions.iterator();
        while (it2.hasNext()) {
            Session next = it2.next();
            Map<String, String> sessionData = next.getSessionData();
            Map<String, String> localData = next.getLocalData();
            if (localData == null) {
                localData = new HashMap<>();
                next.setLocalData(localData);
            }
            if (sessionData != null) {
                localData.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_SUMMRY, sessionData.get("content"));
                localData.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_TIME, sessionData.get(SessionViewMappingKey.VIEW_ATTR_VIEW_MODIFY_TIME));
                int integer = ValueUtil.getInteger(sessionData, "nonReadNumber", i);
                try {
                    it = it2;
                    try {
                        SessionIdDiagnostics.detail("unread_session_payload", "OBSERVED", "会话推送未读数；消息入库不会自行将首页数字加一", new Object[]{"idMode", SessionIdFormat.classify(SessionCodeConverter.getSessionId(next.getSessionCode())), "nonReadNumber", Integer.valueOf(integer)});
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    it = it2;
                }
                localData.put("nonReadNumber", String.valueOf(integer));
                sessionData.put("nonReadNumber", String.valueOf(integer));
            } else {
                it = it2;
            }
            it2 = it;
            i = 0;
        }
        long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
        SessionDatasource sessionDatasource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier);
        if (sessionDatasource == null || (dBDataResultAddSessions = sessionDatasource.addSessions(this.sessions, false, callContextObtain)) == null) {
            list = null;
            z = false;
        } else {
            boolean z2 = dBDataResultAddSessions.success;
            list = dBDataResultAddSessions.data;
            z = z2;
        }
        if (!z && SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
            c = 4;
        } else {
            c = 4;
            SyncSessionDataSource.getInstance().saveMaxSessionVersion(this.namespace, this.accountType, this.accountId, this.sessions);
        }
        MessageLog.d(SyncConstants.SYNC_TAG, "handleSessions success = " + z);
        if (z) {
            if (list != null && !list.isEmpty()) {
                for (Session session2 : list) {
                    session2.setSyncContext((SyncContext) map.get(SessionCodeConverter.getSessionId(session2.getSessionCode())));
                }
                RippleReachClientUtils.onSessionReached(getSyncContext(), list, ReachClientEvent.PhaseType.INSERT_DB);
            }
            MsgKitMonitor.putMonitorDBEndTime(getTaskId(), currentTimeStamp);
            ImMonitorTrackUtil.trackChainCostTime("constant_sync2DB", getTaskId());
            commitSuccessOrFail(true, "", "");
            String str = (!this.postEvent || list == null || list.isEmpty()) ? "SKIPPED" : "DISPATCH";
            String taskId = getTaskId();
            Boolean boolValueOf = Boolean.valueOf(this.postEvent);
            Integer numValueOf = Integer.valueOf(list == null ? 0 : list.size());
            Object[] objArr = new Object[6];
            objArr[0] = ReportInfo.COL_TASK;
            objArr[1] = taskId;
            objArr[2] = "postEvent";
            objArr[3] = boolValueOf;
            objArr[c] = "rows";
            objArr[5] = numValueOf;
            SessionIdDiagnostics.detail("unread_session_event", str, "检查会话更新事件是否发出，未读监听需另外确认收到", objArr);
            if (this.postEvent && list != null && !list.isEmpty()) {
                MessageLog.d(SyncConstants.SYNC_TAG, "handleSessions postEvent");
                Event event = new Event();
                event.type = EventType.SessionChangedTypeUpdate.name();
                event.name = "updateSessionFromSync";
                event.content = list;
                ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier)).postEvent(event);
            }
            Iterator<Session> it3 = this.sessions.iterator();
            while (it3.hasNext()) {
                IMUTMonitorManager.getInstance().commitMonitorSuccess(it3.next().getFromTaskId(), "200");
            }
        } else {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("Session_DB insertError: sessionDatasource==null?: ");
                sb.append(sessionDatasource == null);
                sb.append(" sessions is empty: ");
                List<Session> list3 = this.sessions;
                sb.append(list3 == null || list3.isEmpty());
                String string = sb.toString();
                commitSuccessOrFail(false, "Session_DB_Error", string);
                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_sync2DB", false, "Session_DB_Error", string, getTaskId());
                Iterator<Session> it4 = this.sessions.iterator();
                while (it4.hasNext()) {
                    IMUTMonitorManager.getInstance().commitMonitorFail(it4.next().getFromTaskId(), "201", string, "200");
                }
            } catch (Exception unused3) {
            }
        }
        return z;
    }

    private static boolean isEnableDeleteMessageInCurrentChat() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044862746")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1044862746", new Object[0])).booleanValue();
        }
        try {
            return Boolean.parseBoolean(ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeSpConfig(ORANGE_SP_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, ORANGE_NAMESPACE_IM_CONFIG, ORANGE_KEY_ENABLE_DELETE_MESSAGE_IN_CURRENT_CHAT));
        } catch (Exception unused) {
            return true;
        }
    }

    private boolean saveMessage(List<Message> list, boolean z, boolean z2) {
        boolean zAddMessages;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1675949662")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1675949662", new Object[]{this, list, Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        MessageLog.d(SyncConstants.SYNC_TAG, "begin handleMessages");
        if (list == null || list.isEmpty()) {
            return true;
        }
        RippleReachClientUtils.onMsgsReached(getSyncContext(), list, ReachClientEvent.PhaseType.DETAIL_DATA_RECEIVE);
        String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
        CallContext callContextObtain = CallContext.obtain(identifier);
        boolean zIsEnableDeleteMessageInCurrentChat = isEnableDeleteMessageInCurrentChat();
        long currentTimeStamp = MsgKitTimeUtil.getCurrentTimeStamp();
        MessageDatasource messageDatasource = (MessageDatasource) DataSourceManager.getInstance().get(MessageDatasource.class, identifier);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if (messageDatasource != null) {
            for (Message message : list) {
                if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                    try {
                        MessageLog.i(SyncConstants.SYNC_TAG, "burn-debug sync msg=" + message.getMessageCode() + ", status=" + message.getStatus() + ", burnable=" + message.getBurnable() + ", isRemoved=" + message.isRemoved());
                    } catch (Exception e) {
                        MessageLog.e(SyncConstants.SYNC_TAG, "burn-debug sync msg log error, msg=" + e.getMessage());
                    }
                }
                if (message.isRemoved()) {
                    arrayList.add(message);
                    if (zIsEnableDeleteMessageInCurrentChat) {
                        try {
                            String messageId = MessageCodeConverter.getMessageId(message.getMessageCode());
                            if (messageId != null && messageId.length() > 0) {
                                hashSet.add(messageId);
                            }
                        } catch (Exception e2) {
                            if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                                MessageLog.e(SyncConstants.SYNC_TAG, "burn-debug collect delete messageId error, msg=" + e2.getMessage());
                            }
                        }
                    }
                }
                i = 2;
            }
            zAddMessages = messageDatasource.addMessages(list, true, i, callContextObtain);
        } else {
            zAddMessages = false;
        }
        MessageLog.i(SyncConstants.SYNC_TAG, "handleMessages success = " + zAddMessages);
        if (zAddMessages) {
            MsgKitMonitor.putMonitorDBEndTime(getTaskId(), currentTimeStamp);
            ImMonitorTrackUtil.trackChainCostTime("constant_sync2DB", getTaskId());
            commitSuccessOrFail(true, "", "");
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap(list.size());
            for (Message message2 : list) {
                arrayList2.add(message2.getMessageCode());
                map.put(MessageCodeConverter.getMessageId(message2.getMessageCode()), message2.getSyncContext());
                IMUTMonitorManager.getInstance().commitMonitorSuccess(message2.getFromTaskId(), "200");
            }
            MessageLog.d(SyncConstants.SYNC_TAG, "before postEvent, messageCodeList = " + arrayList2);
            List<Message> messagesWithCodeList = messageDatasource.getMessagesWithCodeList(arrayList2, callContextObtain);
            SessionIdDiagnostics.detail("message_event_readback", "RESULT", "消息保存后回查，只有查到且未删除的消息才会发布新消息事件", new Object[]{"requestedRows", Integer.valueOf(arrayList2.size()), "readRows", Integer.valueOf(messagesWithCodeList == null ? 0 : messagesWithCodeList.size()), "postEvent", Boolean.valueOf(this.postEvent)});
            if (messagesWithCodeList != null && messagesWithCodeList.size() > 0) {
                if (zIsEnableDeleteMessageInCurrentChat && !hashSet.isEmpty()) {
                    try {
                        for (int size = messagesWithCodeList.size() - 1; size >= 0; size--) {
                            Message message3 = messagesWithCodeList.get(size);
                            String messageId2 = MessageCodeConverter.getMessageId(message3.getMessageCode());
                            if (messageId2 != null && hashSet.contains(messageId2)) {
                                if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                                    MessageLog.i(SyncConstants.SYNC_TAG, "burn-debug filter new event msg=" + message3.getMessageCode());
                                }
                                messagesWithCodeList.remove(size);
                            }
                        }
                    } catch (Exception e3) {
                        if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                            MessageLog.e(SyncConstants.SYNC_TAG, "burn-debug filter new event error, msg=" + e3.getMessage());
                        }
                    }
                }
                if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                    MessageLog.i(SyncConstants.SYNC_TAG, "burn-debug new event dbMsgs size=" + messagesWithCodeList.size() + ", deleteMessages size=" + arrayList.size());
                }
            }
            if (messagesWithCodeList != null && messagesWithCodeList.size() > 0) {
                for (Message message4 : messagesWithCodeList) {
                    message4.setSyncContext((SyncContext) map.get(MessageCodeConverter.getMessageId(message4.getMessageCode())));
                }
                RippleReachClientUtils.onMsgsReached(getSyncContext(), messagesWithCodeList, ReachClientEvent.PhaseType.INSERT_DB);
                if (this.postEvent) {
                    if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                        MessageLog.i(SyncConstants.SYNC_TAG, "burn-debug post new event size=" + messagesWithCodeList.size());
                    }
                    Event event = new Event();
                    event.type = EventType.MessageChangedTypeNew.name();
                    event.name = "newMessageFromSync";
                    event.content = messagesWithCodeList;
                    event.arg1 = Boolean.valueOf(z);
                    event.arg2 = Boolean.valueOf(z2);
                    SessionIdDiagnostics.detail("message_event", "DISPATCH", "向数据源监听器发送新消息事件，后续应看到 notification_receive", new Object[]{"rows", Integer.valueOf(messagesWithCodeList.size()), "isFirst", Boolean.valueOf(z), "hasMore", Boolean.valueOf(z2)});
                    messageDatasource.postEvent(event);
                }
            }
            if (arrayList.size() > 0) {
                if (Env.isDebug() && zIsEnableDeleteMessageInCurrentChat) {
                    MessageLog.i(SyncConstants.SYNC_TAG, "burn-debug post recall event size=" + arrayList.size() + ", deleteMessageIdSet=" + hashSet);
                }
                Event event2 = new Event();
                event2.type = EventType.MessageChangedTypeRecall.name();
                event2.content = ContentNodeBuilder.assembleMessageList(arrayList);
                if (((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, identifier)) != null) {
                    ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, identifier)).postEvent(event2);
                }
            }
            trackMessageArrived(list);
        } else {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("Session_DB insertError: messageDatasource==null?: ");
                sb.append(messageDatasource == null);
                sb.append(" messages is empty: ");
                sb.append(list.isEmpty());
                String string = sb.toString();
                commitSuccessOrFail(false, "Message_DB_Error", string);
                ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_sync2DB", false, "Message_DB_Error", string, getTaskId());
                Iterator<Message> it = list.iterator();
                while (it.hasNext()) {
                    IMUTMonitorManager.getInstance().commitMonitorFail(it.next().getFromTaskId(), "201", string, "200");
                }
            } catch (Exception unused) {
            }
        }
        return zAddMessages;
    }

    private void trackMessageArrived(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107127415")) {
            iSurgeon.surgeon$dispatch("1107127415", new Object[]{this, list});
            return;
        }
        if (list != null) {
            try {
                if (list.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList(list.size());
                Iterator<Message> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(MessageCodeConverter.getMessageId(it.next().getMessageCode()));
                }
                SyncReqScene reqScene = getReqScene();
                if (reqScene == null) {
                    reqScene = SyncReqScene.UNKNOWN;
                }
                HashMap map = new HashMap();
                map.put("type", reqScene.getSceneStr());
                map.put("msgList", JSON.toJSONString(arrayList));
                if (ConfigManager.getInstance().getUtTrackProvider() != null) {
                    ConfigManager.getInstance().getUtTrackProvider().commitCustomEvent("im_msg_insert_to_db", map);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void addMessage(Message message, boolean z, boolean z2, String str, SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621099514")) {
            iSurgeon.surgeon$dispatch("-1621099514", new Object[]{this, message, Boolean.valueOf(z), Boolean.valueOf(z2), str, syncContext});
            return;
        }
        if (message != null) {
            message.setFromTaskId(str);
            message.setSyncContext(syncContext);
        }
        if (!z) {
            this.messages.add(message);
        } else if (z2) {
            this.hasMoreMessages.add(message);
        } else {
            this.firstSyncMessages.add(message);
        }
    }

    public void addSession(Session session, String str, SyncContext syncContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "508586470")) {
            iSurgeon.surgeon$dispatch("508586470", new Object[]{this, session, str, syncContext});
            return;
        }
        session.setFromTaskId(str);
        session.setSyncContext(syncContext);
        this.sessions.add(session);
    }

    @Override // com.taobao.message.sync.executor.inter.BaseTask
    public void execute(TaskContext taskContext) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975899250")) {
            iSurgeon.surgeon$dispatch("975899250", new Object[]{this, taskContext});
            return;
        }
        if (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged() && !SessionIdSyncDataFilter.isManaged(getNamespace(), getAccountType(), getAccountId())) {
            if (taskContext != null) {
                taskContext.onError();
                return;
            }
            return;
        }
        boolean zHandleSessions = handleSessions();
        boolean zHandleMessages = handleMessages();
        boolean z = (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) ? zHandleSessions & zHandleMessages : zHandleSessions | zHandleMessages;
        if (taskContext != null) {
            if (z) {
                taskContext.onComplete();
            } else {
                taskContext.onError();
            }
        }
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "41957113")) {
            return (String) iSurgeon.surgeon$dispatch("41957113", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("MessageAndSessionTask{ messageSize = ");
        sb.append(this.messages.size());
        sb.append(" firstSyncMessagesSize = ");
        sb.append(this.firstSyncMessages.size());
        sb.append(" hasMoreMessagesSize = ");
        sb.append(this.hasMoreMessages.size());
        sb.append(",sessionSize = ");
        sb.append(this.sessions.size());
        sb.append(" messages=");
        sb.append(this.messages);
        sb.append(", sessions=");
        return c.a(sb, this.sessions, '}');
    }

    public MessageAndSessionTask(boolean z) {
        this.postEvent = true;
        this.messages = new ArrayList();
        this.firstSyncMessages = new ArrayList();
        this.hasMoreMessages = new ArrayList();
        this.sessions = new ArrayList();
        this.postEvent = z;
    }
}
