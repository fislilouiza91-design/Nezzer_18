package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IMResultJsonConvert;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.util.Triple;
import com.taobao.message.orm_common.constant.OfficialMessageModelKey;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.network.officialreadmessage.OfficialReadMessageRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteOfficialMessageReadTaskHandler implements TaskHandler<EventNodeData<Message>, List<ChangedRecoder>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;

    public RemoteOfficialMessageReadTaskHandler(String str) {
        this.mIdentifier = str;
    }

    private List<Message> filterMessages(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946350945")) {
            return (List) iSurgeon.surgeon$dispatch("-946350945", new Object[]{this, list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            if (message != null && !TextUtils.isEmpty(MessageCodeConverter.getMessageId(message.getMessageCode()))) {
                Object body = message.getBody();
                if (body == null) {
                    arrayList.add(message);
                } else if ((body instanceof ChatMessageBody) && ((ChatMessageBody) body).getReadStatus() != 1) {
                    arrayList.add(message);
                }
            }
        }
        return arrayList;
    }

    private Map<String, Triple<String, String, List<Code>>> getMessageIds(List<Message> list) {
        Map<String, Object> ext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789552146")) {
            return (Map) iSurgeon.surgeon$dispatch("-1789552146", new Object[]{this, list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (Message message : list) {
            if (message != null) {
                String sessionId = SessionCodeConverter.getSessionId(message.getSessionCode());
                if (!TextUtils.isEmpty(sessionId)) {
                    Object body = message.getBody();
                    if ((body instanceof ChatMessageBody) && (ext = ((ChatMessageBody) body).getExt()) != null) {
                        String strCastToString = TypeUtils.castToString(ext.get("subSessionViewId"));
                        if (strCastToString == null) {
                            strCastToString = "";
                        }
                        String strA = a.a(sessionId, "_", strCastToString);
                        Triple triple = (Triple) map.get(strA);
                        if (triple == null) {
                            Triple triple2 = new Triple(sessionId, strCastToString, new ArrayList());
                            map.put(strA, triple2);
                            triple = triple2;
                        }
                        Code messageCode = message.getMessageCode();
                        if (!messageCode.isNull()) {
                            ((List) triple.getThird()).add(messageCode);
                        }
                    }
                }
            }
        }
        return map;
    }

    private Result<Object> readMessageRemote(String str, String str2, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435748845")) {
            return (Result) iSurgeon.surgeon$dispatch("1435748845", new Object[]{this, str, str2, list});
        }
        String str3 = (String) androidx.appcompat.graphics.drawable.a.b("official_read_message_api_key");
        if (TextUtils.isEmpty(str3)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("official_read_message_api_key api not registered");
            }
            return Result.error("official_read_message_api_key api not registered");
        }
        String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier));
        String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(this.mIdentifier);
        OfficialReadMessageRequest officialReadMessageRequest = new OfficialReadMessageRequest(str3);
        officialReadMessageRequest.userAccountType = strValueOf;
        officialReadMessageRequest.userAccountId = userId;
        officialReadMessageRequest.sessionViewId = str;
        officialReadMessageRequest.subSessionViewId = str2;
        officialReadMessageRequest.messageIdList = list;
        return ConnectionAdapterManager.instance().getConnection(1).syncRequest(officialReadMessageRequest.toRequest(), new IMResultJsonConvert(Object.class));
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<EventNodeData<Message>> task, TaskObserver<List<ChangedRecoder>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1340190486")) {
            iSurgeon.surgeon$dispatch("-1340190486", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        EventNodeData<Message> data = task.getData();
        if (data.getType() == 2) {
            List<Message> listFilterMessages = filterMessages(data.getContentList());
            if (listFilterMessages == null || listFilterMessages.isEmpty()) {
                taskObserver.onCompleted();
                return;
            }
            Map<String, Triple<String, String, List<Code>>> messageIds = getMessageIds(listFilterMessages);
            if (messageIds == null || messageIds.isEmpty()) {
                taskObserver.onCompleted();
                return;
            }
            ArrayList<Code> arrayList = new ArrayList(listFilterMessages.size());
            Iterator<Map.Entry<String, Triple<String, String, List<Code>>>> it = messageIds.entrySet().iterator();
            while (it.hasNext()) {
                Triple<String, String, List<Code>> value = it.next().getValue();
                if (value != null && !value.getThird().isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(value.getThird().size());
                    Iterator<Code> it2 = value.getThird().iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(MessageCodeConverter.getMessageId(it2.next()));
                    }
                    Result<Object> messageRemote = readMessageRemote(value.getFirst(), value.getSecond(), arrayList2);
                    if (messageRemote != null && messageRemote.isSuccess()) {
                        arrayList.addAll(value.getThird());
                    }
                }
            }
            if (arrayList.isEmpty()) {
                taskObserver.onError(ErrorCode.UNKNOW, "read message failed", null);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Code code : arrayList) {
                ChangedRecoder changedRecoder = new ChangedRecoder();
                changedRecoder.setEntryCode(code);
                HashMap map = new HashMap(1);
                map.put(OfficialMessageModelKey.BODY_READ_STATUS, 1);
                changedRecoder.setChangedMap(map);
                arrayList3.add(changedRecoder);
            }
            taskObserver.onData(arrayList3, new DataInfo(1));
            taskObserver.onCompleted();
        }
    }
}
