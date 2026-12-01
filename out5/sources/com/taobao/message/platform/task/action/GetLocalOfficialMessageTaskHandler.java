package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.OfficialMessageDatasource;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetLocalOfficialMessageTaskHandler implements TaskHandler<EventNodeData<String>, List<Message>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private List<Message> createMessages(Code code, List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-166540855")) {
            return (List) iSurgeon.surgeon$dispatch("-166540855", new Object[]{this, code, list});
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            Message message = new Message();
            message.setMessageCode(new Code(str));
            message.setSessionCode(code);
            arrayList.add(message);
        }
        return arrayList;
    }

    private void doNext(Code code, List<String> list, Task<EventNodeData<String>> task, TaskObserver<List<Message>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342029852")) {
            iSurgeon.surgeon$dispatch("-1342029852", new Object[]{this, code, list, task, taskObserver, executeContext, callContext});
            return;
        }
        List<Message> messageList = ((OfficialMessageDatasource) DataSourceManager.getInstance().get(OfficialMessageDatasource.class, callContext.getIdentifier())).getMessageList(list, callContext);
        if (messageList == null || messageList.isEmpty()) {
            messageList = createMessages(code, list);
        } else if (code == null) {
            code = messageList.get(0).getSessionCode();
        }
        if (code == null) {
            code = task.getTarget();
        }
        EventNodeData eventNodeData = new EventNodeData();
        eventNodeData.setType(2);
        eventNodeData.setContentList(messageList);
        executeContext.invoke(Task.obtain(NodeTaskType.EVENT_READ_OFFICIAL_MESSAGE_ITEM, task.getTree(), code, eventNodeData), taskObserver, callContext);
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<EventNodeData<String>> task, TaskObserver<List<Message>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        List<String> contentList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120725967")) {
            iSurgeon.surgeon$dispatch("120725967", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        EventNodeData<String> data = task.getData();
        if (data.getType() != 2 || (contentList = data.getContentList()) == null || contentList.isEmpty()) {
            taskObserver.onCompleted();
        } else {
            String stringExtra = data.getStringExtra("sessionId");
            doNext(TextUtils.isEmpty(stringExtra) ? null : new Code(stringExtra), contentList, task, taskObserver, executeContext, callContext);
        }
    }
}
