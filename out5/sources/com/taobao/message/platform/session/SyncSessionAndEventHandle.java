package com.taobao.message.platform.session;

import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.monitor.ImMonitorTrackUtil;
import com.taobao.message.kit.monitor.MsgKitMonitor;
import com.taobao.message.kit.monitor.utim.IMUTMonitorManager;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.remote.TreeRemoteInterface;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionDO;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionListData;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.SyncSessionDataSource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.segment.helper.MixInboxHelper;
import com.taobao.message.ripple.sync.task.MessageAndSessionTask;
import com.taobao.message.sync.MessageSyncFacade;
import com.taobao.message.sync.SyncSessionHandler;
import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.datasource.SyncDataSource;
import com.taobao.message.sync.util.KeyGenerator;
import com.taobao.message.sync.util.SyncReqScene;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncSessionAndEventHandle implements SyncSessionHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final int MAX_TRY_TIME = 3;
    private static final String TAG = "SyncSession";
    private Map<String, SyncSessionTask> taskMap = new ConcurrentHashMap();

    public class SyncSessionTask {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private String accountId;
        private int accountType;
        private MixInboxHelper mixInboxHelper;
        private int namespace;
        private SyncReqScene syncReqScene;

        public SyncSessionTask(int i, int i2, String str, String str2, SyncReqScene syncReqScene) {
            this.namespace = i;
            this.accountType = i2;
            this.accountId = str;
            this.syncReqScene = syncReqScene;
            this.mixInboxHelper = new MixInboxHelper(str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void postEvent(String str, List<Session> list, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1738821780")) {
                iSurgeon.surgeon$dispatch("1738821780", new Object[]{this, str, list, Long.valueOf(j)});
                return;
            }
            if (list == null || list.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Session session = null;
            long j2 = 0;
            for (Session session2 : list) {
                if (!ValueUtil.getBoolean(session2.getSessionData(), "isRead", true) && !TextUtils.isEmpty(ValueUtil.getString(session2.getSessionData(), SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_ID_KEY)) && !TextUtils.isEmpty(ValueUtil.getString(session2.getSessionData(), "content"))) {
                    long j3 = ValueUtil.getLong(session2.getSessionData(), SessionViewMappingKey.VIEW_ATTR_VIEW_MODIFY_TIME);
                    if (j3 > j && (j2 == 0 || j2 < j3)) {
                        session = session2;
                        j2 = j3;
                    }
                }
            }
            if (session != null) {
                Message message = new Message();
                String string = ValueUtil.getString(session.getSessionData(), SessionViewMappingKey.VIEW_ATTR_LAST_MESSAGE_ID_KEY);
                String string2 = ValueUtil.getString(session.getSessionData(), "content");
                message.setSessionCode(session.getSessionCode());
                message.setMessageCode(new Code(string));
                message.setSummary(string2);
                message.setSenderId(ValueUtil.getString(session.getTarget(), "targetId"));
                message.setSenderAccountType(ValueUtil.getInteger(session.getTarget(), "userAccountType"));
                ChatMessageBody chatMessageBody = new ChatMessageBody();
                chatMessageBody.setReadStatus(0);
                message.setBody(chatMessageBody);
                HashMap map = new HashMap();
                map.put("nickName", ValueUtil.getString(session.getSessionData(), SessionViewMappingKey.VIEW_ATTR_TITLE));
                message.setExt(map);
                arrayList.add(message);
            }
            if (arrayList.size() > 0) {
                MessageLog.i(SyncSessionAndEventHandle.TAG, new Object[]{"post notification event,message list size = ", Integer.valueOf(arrayList.size())});
                Event event = new Event();
                event.type = EventType.NotificationEventType.name();
                event.content = arrayList;
                ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, str)).postEvent(event);
            }
        }

        private void postUtMonitor(String str, Session session) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-876292083")) {
                iSurgeon.surgeon$dispatch("-876292083", new Object[]{this, str, session});
            } else {
                if (session == null || session.getSessionData() == null) {
                    return;
                }
                IMUTMonitorManager.getInstance().addMonitorFromQuerySessionList(str, session.getSessionData().get("version"), session.getSessionCode().getId(), session.getSessionData().get("senderId"), session.getSessionData().get("senderAccountType"));
            }
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:25:0x0101  */
        /* JADX WARN: Code duplicated, block: B:63:0x0283  */
        /* JADX WARN: Code duplicated, block: B:72:0x02b9 A[Catch: Exception -> 0x02a8, TRY_LEAVE, TryCatch #1 {Exception -> 0x02a8, blocks: (B:67:0x02a4, B:70:0x02ad, B:72:0x02b9), top: B:90:0x02a4 }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0334  */
        /* JADX WARN: Code duplicated, block: B:94:0x00d5 A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:72:0x02b9, please report this as an issue */
        public boolean syncSession(TaskContext taskContext) throws Throwable {
            char c;
            final long sortTime;
            boolean z;
            long jLongValue;
            Object obj;
            long jMax;
            int i;
            long j;
            Object obj2;
            long j2;
            long j3;
            long j4;
            char c2;
            Result<SessionListData> resultQuerySessionList;
            Result<SessionListData> result;
            long syncId;
            long j5;
            int i2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1802703176")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1802703176", new Object[]{this, taskContext})).booleanValue();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            MessageLog.i(SyncSessionAndEventHandle.TAG, "begin syncSession");
            String chainId = MsgKitMonitor.getChainId();
            MsgKitMonitor.putMonitorInCache(chainId);
            String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
            long localSessionVersion = SyncSessionDataSource.getInstance().getLocalSessionVersion(this.namespace, this.accountType, this.accountId);
            if (localSessionVersion <= 0) {
                MessageLog.e(SyncSessionAndEventHandle.TAG, "localSessionVersion < 0");
                return false;
            }
            SessionDatasource sessionDatasource = (SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, identifier);
            if (sessionDatasource != null) {
                c = 3;
                List<Session> topSessions = sessionDatasource.getTopSessions(CallContext.obtain(identifier), 103, 1);
                if (topSessions != null && topSessions.size() > 0) {
                    sortTime = topSessions.get(0).getSortTime();
                }
                z = false;
                jLongValue = SyncDataSource.getInstance().getMemSyncId(this.namespace, this.accountType, this.accountId, "im").longValue();
                obj = " maxSyncId = :";
                jMax = localSessionVersion;
                i = 30;
                while (true) {
                    Long lValueOf = Long.valueOf(localSessionVersion);
                    Long lValueOf2 = Long.valueOf(jLongValue);
                    j = jLongValue;
                    Object[] objArr = new Object[4];
                    objArr[z ? 1 : 0] = "load Session list，maxSessionVersion = :";
                    objArr[1] = lValueOf;
                    objArr[2] = obj;
                    objArr[c] = lValueOf2;
                    MessageLog.i(SyncSessionAndEventHandle.TAG, objArr);
                    if (Module.getInstance().get(TreeRemoteInterface.class, identifier) == null) {
                        obj2 = obj;
                        j2 = jElapsedRealtime;
                        resultQuerySessionList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, identifier)).querySessionList(jMax, 100, this.accountType);
                        if (Env.isDebug()) {
                            SystemClock.elapsedRealtime();
                        }
                        if (!resultQuerySessionList.isSuccess() && resultQuerySessionList.getData() != null) {
                            if (!this.accountId.equals(((SessionListData) resultQuerySessionList.getData()).getUserAccountId()) || this.accountType != ((SessionListData) resultQuerySessionList.getData()).getUserAccountType()) {
                                MessageLog.e(SyncSessionAndEventHandle.TAG, "accountId is not equal");
                                return true;
                            }
                            if (((SessionListData) resultQuerySessionList.getData()).getSessionViewDTOList() == null || ((SessionListData) resultQuerySessionList.getData()).getSessionViewDTOList().size() <= 0) {
                                result = resultQuerySessionList;
                                j3 = localSessionVersion;
                                MessageLog.e(SyncSessionAndEventHandle.TAG, "querySessionList 返回的session列表 为空");
                                syncId = j;
                            } else {
                                final ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                result = resultQuerySessionList;
                                MessageAndSessionTask messageAndSessionTask = new MessageAndSessionTask(false);
                                messageAndSessionTask.setAccountId(this.accountId);
                                messageAndSessionTask.setNamespace(this.namespace);
                                messageAndSessionTask.setAccountType(this.accountType);
                                messageAndSessionTask.setReqScene(this.syncReqScene);
                                messageAndSessionTask.setTaskId(chainId);
                                Iterator<SessionDO> it = ((SessionListData) result.getData()).getSessionViewDTOList().iterator();
                                while (true) {
                                    Iterator<SessionDO> it2 = it;
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    long j6 = localSessionVersion;
                                    SessionDO next = it2.next();
                                    messageAndSessionTask.addSession(next, chainId, null);
                                    arrayList.add(next);
                                    arrayList2.add(next.getSessionCode().getId());
                                    postUtMonitor(chainId, next);
                                    it = it2;
                                    localSessionVersion = j6;
                                }
                                j3 = localSessionVersion;
                                messageAndSessionTask.execute(null);
                                this.mixInboxHelper.deleteBySessionId(arrayList2);
                                if (Env.isDebug()) {
                                    SystemClock.elapsedRealtime();
                                }
                                jMax = Math.max(jMax, SyncSessionDataSource.getInstance().getMemSessionVersion(this.namespace, this.accountType, this.accountId));
                                syncId = j < ((SessionListData) result.getData()).getSyncId() ? ((SessionListData) result.getData()).getSyncId() : j;
                                MessageLog.i(SyncSessionAndEventHandle.TAG, "querySessionList 返回的session列表size= " + ((SessionListData) result.getData()).getSessionViewDTOList().size() + " 请求的maxSessionVersion: " + jMax + " maxSyncId: " + syncId);
                                Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.platform.session.SyncSessionAndEventHandle.SyncSessionTask.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    public void execute() {
                                        ISurgeon iSurgeon2 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon2, "951374983")) {
                                            iSurgeon2.surgeon$dispatch("951374983", new Object[]{this});
                                        } else {
                                            SyncSessionTask syncSessionTask = SyncSessionTask.this;
                                            syncSessionTask.postEvent(syncSessionTask.accountId, arrayList, sortTime);
                                        }
                                    }
                                });
                                if (Env.isDebug()) {
                                    SystemClock.elapsedRealtime();
                                }
                                ((EventChannelSupport) Module.getInstance().get(EventChannelSupport.class, identifier)).postEvent(Event.obtain(EventType.SessionBatchUpdate.name(), (String) null, (Object) null));
                            }
                            try {
                                if (syncId >= ((SessionListData) result.getData()).getSyncId()) {
                                    j5 = syncId;
                                    if (((SessionListData) result.getData()).getSyncDatas() == null) {
                                        MessageLog.e(SyncSessionAndEventHandle.TAG, "querySessionList 返回的SyncDatas 为空");
                                        MsgMonitor.commitCount("im", "sync_datamap_null", "maxSessionVersion: " + jMax, 1.0d);
                                    }
                                } else {
                                    try {
                                        if (((SessionListData) result.getData()).getSessionViewDTOList() != null) {
                                            try {
                                                if (((SessionListData) result.getData()).getSessionViewDTOList().size() <= 0) {
                                                    j5 = syncId;
                                                }
                                                if (((SessionListData) result.getData()).getSyncDatas() == null) {
                                                    MessageLog.e(SyncSessionAndEventHandle.TAG, "querySessionList 返回的SyncDatas 为空");
                                                    MsgMonitor.commitCount("im", "sync_datamap_null", "maxSessionVersion: " + jMax, 1.0d);
                                                }
                                            } catch (Exception unused) {
                                                j5 = syncId;
                                            }
                                        }
                                        MsgMonitor.commitCount("im", "im_abnormalchain_querysession_empty", "maxSessionVersion: " + jMax, 1.0d);
                                        if (((SessionListData) result.getData()).getSyncDatas() == null) {
                                            MessageLog.e(SyncSessionAndEventHandle.TAG, "querySessionList 返回的SyncDatas 为空");
                                            MsgMonitor.commitCount("im", "sync_datamap_null", "maxSessionVersion: " + jMax, 1.0d);
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    MessageLog.e(SyncSessionAndEventHandle.TAG, "querySessionList maxSyncId 比本地的大，但是sessionlist返回的是空");
                                    j5 = syncId;
                                }
                            } catch (Exception unused3) {
                                j5 = syncId;
                            }
                            i2 = i - 1;
                            if (i2 <= 0) {
                                MessageLog.e(SyncSessionAndEventHandle.TAG, "limit <= 0");
                            } else if (((SessionListData) result.getData()).isHasMore()) {
                                MessageLog.i(SyncSessionAndEventHandle.TAG, "hasMore");
                                i = i2;
                                obj = obj2;
                                jElapsedRealtime = j2;
                                jLongValue = j5;
                                localSessionVersion = j3;
                                z = false;
                            } else {
                                MessageLog.e(SyncSessionAndEventHandle.TAG, "syncSession end");
                            }
                            j4 = j5;
                            c2 = 0;
                            z = true;
                            break;
                        }
                        j3 = localSessionVersion;
                        String errorCode = resultQuerySessionList.getErrorCode();
                        c2 = 0;
                        MessageLog.e(SyncSessionAndEventHandle.TAG, new Object[]{"load Session fail，errorCode = :", errorCode});
                        ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_session_sync2DB", false, resultQuerySessionList.getErrorCode(), resultQuerySessionList.getErrorMsg(), chainId);
                        j4 = j;
                        z = false;
                        break;
                    }
                    MessageLog.e(SyncSessionAndEventHandle.TAG, "TreeRemoteInterface == null ");
                    obj2 = obj;
                    j2 = jElapsedRealtime;
                    j3 = localSessionVersion;
                    j4 = j;
                    c2 = 0;
                    break;
                }
                if (z) {
                    Long lValueOf3 = Long.valueOf(j3);
                    Long lValueOf4 = Long.valueOf(j4);
                    Long lValueOf5 = Long.valueOf(SystemClock.elapsedRealtime() - j2);
                    Object[] objArr2 = new Object[6];
                    objArr2[c2] = "load Session success，maxSessionVersion = :";
                    objArr2[1] = lValueOf3;
                    objArr2[2] = obj2;
                    objArr2[c] = lValueOf4;
                    objArr2[4] = " time :";
                    objArr2[5] = lValueOf5;
                    MessageLog.i(SyncSessionAndEventHandle.TAG, objArr2);
                    ImMonitorTrackUtil.trackChainCostTime("constant_session_sync2DB", chainId);
                    MessageSyncFacade.getInstance().initSyncQueue(this.namespace, this.accountType, this.accountId, "im", j4, 1);
                }
                return z;
            }
            c = 3;
            sortTime = -1;
            z = false;
            jLongValue = SyncDataSource.getInstance().getMemSyncId(this.namespace, this.accountType, this.accountId, "im").longValue();
            obj = " maxSyncId = :";
            jMax = localSessionVersion;
            i = 30;
            while (true) {
                Long lValueOf6 = Long.valueOf(localSessionVersion);
                Long lValueOf7 = Long.valueOf(jLongValue);
                j = jLongValue;
                Object[] objArr3 = new Object[4];
                objArr3[z ? 1 : 0] = "load Session list，maxSessionVersion = :";
                objArr3[1] = lValueOf6;
                objArr3[2] = obj;
                objArr3[c] = lValueOf7;
                MessageLog.i(SyncSessionAndEventHandle.TAG, objArr3);
                if (Module.getInstance().get(TreeRemoteInterface.class, identifier) == null) {
                    obj2 = obj;
                    j2 = jElapsedRealtime;
                    resultQuerySessionList = ((TreeRemoteInterface) Module.getInstance().get(TreeRemoteInterface.class, identifier)).querySessionList(jMax, 100, this.accountType);
                    if (Env.isDebug()) {
                        SystemClock.elapsedRealtime();
                    }
                    if (!resultQuerySessionList.isSuccess()) {
                    }
                    j3 = localSessionVersion;
                    String errorCode2 = resultQuerySessionList.getErrorCode();
                    c2 = 0;
                    MessageLog.e(SyncSessionAndEventHandle.TAG, new Object[]{"load Session fail，errorCode = :", errorCode2});
                    ImMonitorTrackUtil.trackChainSuccessOrFailRate("constant_session_sync2DB", false, resultQuerySessionList.getErrorCode(), resultQuerySessionList.getErrorMsg(), chainId);
                    j4 = j;
                    z = false;
                    break;
                }
                MessageLog.e(SyncSessionAndEventHandle.TAG, "TreeRemoteInterface == null ");
                obj2 = obj;
                j2 = jElapsedRealtime;
                j3 = localSessionVersion;
                j4 = j;
                c2 = 0;
                break;
                MessageLog.i(SyncSessionAndEventHandle.TAG, "hasMore");
                i = i2;
                obj = obj2;
                jElapsedRealtime = j2;
                jLongValue = j5;
                localSessionVersion = j3;
                z = false;
            }
            if (z) {
                Long lValueOf8 = Long.valueOf(j3);
                Long lValueOf9 = Long.valueOf(j4);
                Long lValueOf10 = Long.valueOf(SystemClock.elapsedRealtime() - j2);
                Object[] objArr4 = new Object[6];
                objArr4[c2] = "load Session success，maxSessionVersion = :";
                objArr4[1] = lValueOf8;
                objArr4[2] = obj2;
                objArr4[c] = lValueOf9;
                objArr4[4] = " time :";
                objArr4[5] = lValueOf10;
                MessageLog.i(SyncSessionAndEventHandle.TAG, objArr4);
                ImMonitorTrackUtil.trackChainCostTime("constant_session_sync2DB", chainId);
                MessageSyncFacade.getInstance().initSyncQueue(this.namespace, this.accountType, this.accountId, "im", j4, 1);
            }
            return z;
        }
    }

    private SyncSessionTask getSyncSessionTask(int i, int i2, String str, SyncReqScene syncReqScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450668694")) {
            return (SyncSessionTask) iSurgeon.surgeon$dispatch("1450668694", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, syncReqScene});
        }
        String strGenerate = KeyGenerator.generate(Integer.valueOf(i), Integer.valueOf(i2), str);
        SyncSessionTask syncSessionTask = this.taskMap.get(strGenerate);
        if (syncSessionTask != null) {
            return syncSessionTask;
        }
        SyncSessionTask syncSessionTask2 = new SyncSessionTask(i, i2, str, ConfigManager.getInstance().getLoginAdapter().getIdentifier(), syncReqScene);
        this.taskMap.put(strGenerate, syncSessionTask2);
        return syncSessionTask2;
    }

    @Override // com.taobao.message.sync.SyncSessionHandler
    public boolean syncSession(int i, int i2, String str, TaskContext taskContext, SyncReqScene syncReqScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1534065738") ? ((Boolean) iSurgeon.surgeon$dispatch("-1534065738", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, taskContext, syncReqScene})).booleanValue() : getSyncSessionTask(i, i2, str, syncReqScene).syncSession(taskContext);
    }
}
