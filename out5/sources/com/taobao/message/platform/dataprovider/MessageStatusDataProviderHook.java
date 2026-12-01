package com.taobao.message.platform.dataprovider;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.platform.mtop.putrangeoffset.PutRangeReadOffsetRequest;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageStatusDataProviderHook implements IDataProviderHook {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageStatus";
    private IDataProvider mDataProvider;
    private EventListener mEventListener;
    private String mIdentifier;

    public class NodeEventListener implements EventListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        private NodeEventListener() {
        }

        private List<ContentNode> filterContentNodes(List<ContentNode> list, List<Session> list2, CallContext callContext) {
            Session session;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1327878884")) {
                return (List) iSurgeon.surgeon$dispatch("1327878884", new Object[]{this, list, list2, callContext});
            }
            HashMap map = new HashMap();
            for (Session session2 : list2) {
                map.put(session2.getSessionCode(), session2);
            }
            new HashMap();
            ArrayList arrayList = new ArrayList();
            int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(callContext.getIdentifier());
            String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(callContext.getIdentifier());
            for (ContentNode contentNode : list) {
                if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                    Message message = (Message) contentNode.getEntityData();
                    if (message.getStatus() == 0 || (message.isRemovedStatus() && message.isBurnable())) {
                        if (message.getSessionCode() != null && (session = (Session) map.get(message.getSessionCode())) != null && TextUtils.equals(userId, message.getSenderId()) && accountType == message.getSenderAccountType()) {
                            long j = ValueUtil.getLong(session.getSessionData(), "toPosition", -2L);
                            long sendTime = message.getSendTime();
                            if (j != -2) {
                                int i = j >= sendTime ? 2 : 1;
                                if (message.getExt() == null) {
                                    message.setExt(new HashMap());
                                }
                                if (ValueUtil.getInteger(message.getExt(), "toMessageReadStatus", -1) != i) {
                                    message.getExt().put("toMessageReadStatus", Integer.valueOf(i));
                                    arrayList.add(contentNode);
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        }

        public void onEvent(Event<?> event) {
            List<ContentNode> list;
            List<ContentNode> dataList;
            List<ContentNode> listFilterContentNodes;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1253191174")) {
                iSurgeon.surgeon$dispatch("-1253191174", new Object[]{this, event});
                return;
            }
            if (!EventType.NodeChangedTypeUpdate.name().equals(event.type) || (list = (List) event.content) == null || list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (ContentNode contentNode : list) {
                if (contentNode.isSessionNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Session)) {
                    arrayList.add((Session) contentNode.getEntityData());
                    hashSet.add(((Session) contentNode.getEntityData()).getSessionCode());
                }
            }
            if (arrayList.isEmpty() || (dataList = MessageStatusDataProviderHook.this.mDataProvider.getDataList()) == null || dataList.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (ContentNode contentNode2 : dataList) {
                if (contentNode2.isMessageNode() && contentNode2.getEntityData() != null && (contentNode2.getEntityData() instanceof Message) && hashSet.contains(((Message) contentNode2.getEntityData()).getSessionCode())) {
                    arrayList2.add(contentNode2);
                }
            }
            if (arrayList2.isEmpty() || (listFilterContentNodes = filterContentNodes(arrayList2, arrayList, CallContext.obtain(MessageStatusDataProviderHook.this.mIdentifier))) == null) {
                return;
            }
            MessageStatusDataProviderHook.this.mDataProvider.notifyDataSetChanged(listFilterContentNodes);
        }
    }

    public MessageStatusDataProviderHook(IDataProvider iDataProvider, String str) {
        this.mDataProvider = iDataProvider;
        this.mIdentifier = str;
    }

    private List<ContentNode> updateMessageStatus(List<ContentNode> list, List<Session> list2, final CallContext callContext) {
        Session session;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1938192856")) {
            return (List) iSurgeon.surgeon$dispatch("1938192856", new Object[]{this, list, list2, callContext});
        }
        MessageLog.i(TAG, "updateMessageStatus");
        HashMap map = new HashMap();
        for (Session session2 : list2) {
            map.put(session2.getSessionCode(), session2);
        }
        HashMap map2 = new HashMap();
        int accountType = ConfigManager.getInstance().getLoginAdapter().getAccountType(callContext.getIdentifier());
        String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(callContext.getIdentifier());
        for (ContentNode contentNode : list) {
            if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                Message message = (Message) contentNode.getEntityData();
                if (message.getStatus() == 0 || (message.isRemovedStatus() && message.isBurnable())) {
                    if (message.getSessionCode() != null && (session = (Session) map.get(message.getSessionCode())) != null) {
                        if (TextUtils.equals(userId, message.getSenderId()) && accountType == message.getSenderAccountType()) {
                            long j = ValueUtil.getLong(session.getSessionData(), "toPosition", -2L);
                            long sendTime = message.getSendTime();
                            if (j != -2) {
                                int i = j >= sendTime ? 2 : 1;
                                if (message.getExt() == null) {
                                    message.setExt(new HashMap());
                                }
                                message.getExt().put("toMessageReadStatus", Integer.valueOf(i));
                            }
                        } else if (ValueUtil.getLong(session.getLocalData(), "localReadTime") < message.getSendTime()) {
                            Long l = (Long) map2.get(session.getSessionCode());
                            if (l == null) {
                                map2.put(session.getSessionCode(), Long.valueOf(message.getSendTime()));
                            } else if (l.longValue() < message.getSendTime()) {
                                map2.put(session.getSessionCode(), Long.valueOf(message.getSendTime()));
                            }
                        }
                    }
                }
            }
        }
        String str = (String) a.b("put_range_offset_api_key");
        if (TextUtils.isEmpty(str)) {
            throw new IllegalStateException("putRangeOffsetApi not registered");
        }
        for (final Map.Entry entry : map2.entrySet()) {
            final Session session3 = (Session) map.get(entry.getKey());
            int integer = ValueUtil.getInteger(session3.getTarget(), "userAccountType");
            Integer numValueOf = Integer.valueOf(integer);
            String string = ValueUtil.getString(session3.getTarget(), "targetId");
            if (integer == 0 || TextUtils.isEmpty(string)) {
                if (Env.isDebug()) {
                    throw new IllegalStateException("session " + session3.toString() + " accountType or accountId is null");
                }
            } else {
                HashMap map3 = new HashMap();
                map3.put("toUserId", string);
                map3.put("toUserType", numValueOf);
                PutRangeReadOffsetRequest putRangeReadOffsetRequest = new PutRangeReadOffsetRequest();
                putRangeReadOffsetRequest.setAPI_NAME(str);
                putRangeReadOffsetRequest.setSessionId(SessionCodeConverter.getSessionId((Code) entry.getKey()));
                putRangeReadOffsetRequest.setTimestamp(((Long) entry.getValue()).longValue());
                putRangeReadOffsetRequest.setExt(map3);
                ConnectionAdapterManager.instance().getConnection(1).asyncRequest(putRangeReadOffsetRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.platform.dataprovider.MessageStatusDataProviderHook.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    public void onResult(int i2, Map<String, Object> map4) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1440002856")) {
                            iSurgeon2.surgeon$dispatch("-1440002856", new Object[]{this, Integer.valueOf(i2), map4});
                            return;
                        }
                        if (map4 == null || map4.isEmpty()) {
                            MessageLog.i(MessageStatusDataProviderHook.TAG, new Object[]{"updateMessageStatus result：", Integer.valueOf(i2)});
                        } else {
                            MessageLog.i(MessageStatusDataProviderHook.TAG, new Object[]{"updateMessageStatus result：", String.valueOf(map4.get("retCode"))});
                        }
                        if (i2 == 200) {
                            if (session3.getLocalData() == null) {
                                session3.setLocalData(new HashMap());
                            }
                            session3.getLocalData().put("localReadTime", String.valueOf(entry.getValue()));
                            ArrayList arrayList = new ArrayList();
                            ChangedRecoder changedRecoder = new ChangedRecoder();
                            changedRecoder.setEntryCode((Code) entry.getKey());
                            HashMap map5 = new HashMap();
                            map5.put("localData", session3.getLocalData());
                            changedRecoder.setChangedMap(map5);
                            arrayList.add(changedRecoder);
                            if (!((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, callContext.getIdentifier())).updateSessions(arrayList, callContext) && Env.isDebug()) {
                                throw new IllegalStateException("update session localData localReadTime error");
                            }
                        }
                    }
                });
            }
        }
        return list;
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProviderHook
    public List<ContentNode> hookBeforePostToScreen(List<ContentNode> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2079932030")) {
            return (List) iSurgeon.surgeon$dispatch("-2079932030", new Object[]{this, list, callContext});
        }
        if (list == null || list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (ContentNode contentNode : list) {
            if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                Message message = (Message) contentNode.getEntityData();
                if (message.getStatus() == 0 || (message.isRemovedStatus() && message.isBurnable())) {
                    if (message.getSessionCode() != null) {
                        arrayList.add(message.getSessionCode());
                    }
                }
            }
        }
        List<Session> sessionsWithCodeList = ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, callContext.getIdentifier())).getSessionsWithCodeList(arrayList, callContext);
        return (sessionsWithCodeList == null || sessionsWithCodeList.isEmpty()) ? list : updateMessageStatus(list, sessionsWithCodeList, callContext);
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProviderHook
    public void onDestory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623504534")) {
            iSurgeon.surgeon$dispatch("623504534", new Object[]{this});
        } else if (this.mEventListener != null) {
            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier);
            if (eventChannelSupport != null) {
                eventChannelSupport.removeEventListener(this.mEventListener);
            }
            this.mEventListener = null;
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProviderHook
    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195770936")) {
            iSurgeon.surgeon$dispatch("-1195770936", new Object[]{this});
            return;
        }
        if (this.mEventListener == null) {
            this.mEventListener = new NodeEventListener();
            EventChannelSupport eventChannelSupport = (EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, this.mIdentifier);
            if (eventChannelSupport != null) {
                eventChannelSupport.addEventListener(this.mEventListener);
            }
        }
    }
}
