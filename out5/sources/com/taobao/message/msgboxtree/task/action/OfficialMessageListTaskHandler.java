package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.msgboxtree.task.action.data.OfficialRequestData;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.network.fetchofficialmessage.FetchOfficialMessagesRequest;
import com.taobao.message.ripple.network.fetchofficialmessage.QueryOfficialMessageListData;
import com.taobao.message.ripple.protocol.body.ProtocolMessageBody;
import com.taobao.message.ripple.protocol.handler.MessageBodyHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialMessageListTaskHandler implements TaskHandler<OfficialRequestData, List<Message>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;
    private final OfficialMessageRepository mOfficialMessageRepository;

    public class TaskObserverImpl implements TaskObserver<List<Message>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private boolean errorCalled;
        private final TaskObserver<List<Message>> observer;
        private final Task<OfficialRequestData> task;

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            TaskObserver<List<Message>> taskObserver;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1584662835")) {
                iSurgeon.surgeon$dispatch("1584662835", new Object[]{this});
            } else {
                if (this.errorCalled || (taskObserver = this.observer) == null) {
                    return;
                }
                taskObserver.onCompleted();
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            TaskObserver<List<Message>> taskObserver;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "133980230")) {
                iSurgeon.surgeon$dispatch("133980230", new Object[]{this, str, str2, obj});
            } else {
                if (this.errorCalled || (taskObserver = this.observer) == null) {
                    return;
                }
                taskObserver.onError(str, str2, obj);
            }
        }

        private TaskObserverImpl(Task<OfficialRequestData> task, TaskObserver<List<Message>> taskObserver) {
            this.errorCalled = false;
            this.task = task;
            this.observer = taskObserver;
        }

        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(List<Message> list, DataInfo dataInfo) {
            long sendTime;
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "472921201")) {
                iSurgeon.surgeon$dispatch("472921201", new Object[]{this, list, dataInfo});
                return;
            }
            if (list != null && !list.isEmpty()) {
                z = true;
            }
            TaskObserver<List<Message>> taskObserver = this.observer;
            if (taskObserver != null && z) {
                taskObserver.onData(list, dataInfo);
            }
            OfficialRequestData data = this.task.getData();
            Code sessionCode = data.getSessionCode();
            if (sessionCode == null || TextUtils.isEmpty(sessionCode.getId())) {
                sessionCode = this.task.getTarget();
            }
            String id = sessionCode.getId();
            if (!TextUtils.isEmpty(id) && id.startsWith(NodeConstant.GENERATED_SESSION_LIST_NODE_ID_PREFIX)) {
                id = id.substring(8);
            }
            String str = id;
            if (FetchType.FetchTypeOld == data.getFetchType() && z && list.size() >= data.getPageSize()) {
                return;
            }
            String str2 = (String) a.b("official_query_message_list_api_key");
            if (TextUtils.isEmpty(str2)) {
                if (Env.isDebug()) {
                    throw new IllegalArgumentException("official_query_message_list_api_key api not registered");
                }
                TaskObserver<List<Message>> taskObserver2 = this.observer;
                if (taskObserver2 != null) {
                    taskObserver2.onError("", "official_query_message_list_api_key api not registered", null);
                    return;
                }
                return;
            }
            String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(OfficialMessageListTaskHandler.this.mIdentifier));
            String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(OfficialMessageListTaskHandler.this.mIdentifier);
            FetchOfficialMessagesRequest fetchOfficialMessagesRequest = new FetchOfficialMessagesRequest(str2, str, strValueOf, ConfigManager.getInstance().getEnvParamsProvider().getNamespace(OfficialMessageListTaskHandler.this.mIdentifier), ConfigManager.getInstance().getMultiLanguageProvider().getCurLanguageCode());
            fetchOfficialMessagesRequest.setSessionType(data.getSessionType());
            fetchOfficialMessagesRequest.setIdentifier(OfficialMessageListTaskHandler.this.mIdentifier);
            fetchOfficialMessagesRequest.setUserAccountId(userId);
            fetchOfficialMessagesRequest.setFetchCount(data.getPageSize());
            long sendTime2 = Long.MAX_VALUE;
            if (z) {
                sendTime = 0;
                for (Message message : list) {
                    if (message.getSendTime() > sendTime) {
                        sendTime = message.getSendTime();
                    }
                    if (message.getSendTime() < sendTime2) {
                        sendTime2 = message.getSendTime();
                    }
                }
            } else {
                sendTime = 0;
            }
            long cursor = data.getCursor();
            if (FetchType.FetchTypeOld == data.getFetchType()) {
                if (z) {
                    fetchOfficialMessagesRequest.setLastMsgTime(sendTime2 - 1);
                } else if (cursor > 0) {
                    fetchOfficialMessagesRequest.setLastMsgTime(cursor - 1);
                } else {
                    fetchOfficialMessagesRequest.setLastMsgTime(-1L);
                }
                fetchOfficialMessagesRequest.setDirection(1);
            } else if (z) {
                fetchOfficialMessagesRequest.setLastMsgTime(sendTime + 1);
                fetchOfficialMessagesRequest.setDirection(-1);
            } else if (cursor > 0) {
                fetchOfficialMessagesRequest.setLastMsgTime(cursor + 1);
                fetchOfficialMessagesRequest.setDirection(-1);
            } else {
                fetchOfficialMessagesRequest.setLastMsgTime(-1L);
                fetchOfficialMessagesRequest.setDirection(1);
            }
            Result resultSyncRequest = ConnectionAdapterManager.instance().getConnection(1).syncRequest(fetchOfficialMessagesRequest.toRequest(), QueryOfficialMessageListData.class);
            if (!resultSyncRequest.isSuccess()) {
                if (data.isUseNewLogic()) {
                    String code = resultSyncRequest.getCode();
                    String message2 = resultSyncRequest.getMessage();
                    this.errorCalled = true;
                    TaskObserver<List<Message>> taskObserver3 = this.observer;
                    if (taskObserver3 != null) {
                        taskObserver3.onError(code, message2, null);
                        return;
                    }
                    return;
                }
                return;
            }
            QueryOfficialMessageListData queryOfficialMessageListData = (QueryOfficialMessageListData) resultSyncRequest.getData();
            if (queryOfficialMessageListData != null) {
                ArrayList arrayList = new ArrayList();
                MessageBodyHandler messageBodyHandler = new MessageBodyHandler();
                List<ProtocolMessageBody> result = queryOfficialMessageListData.getResult();
                if (result != null && !result.isEmpty()) {
                    Iterator<ProtocolMessageBody> it = result.iterator();
                    while (it.hasNext()) {
                        arrayList.add(messageBodyHandler.process(it.next()));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                OfficialMessageListTaskHandler.this.mOfficialMessageRepository.save(arrayList);
                TaskObserver<List<Message>> taskObserver4 = this.observer;
                if (taskObserver4 != null) {
                    taskObserver4.onData(arrayList, new DataInfo(1));
                }
            }
        }
    }

    public OfficialMessageListTaskHandler(OfficialMessageRepository officialMessageRepository, String str) {
        this.mOfficialMessageRepository = officialMessageRepository;
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<OfficialRequestData> task, TaskObserver<List<Message>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424151737")) {
            iSurgeon.surgeon$dispatch("-1424151737", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new TaskObserverImpl(task, taskObserver));
        }
    }
}
