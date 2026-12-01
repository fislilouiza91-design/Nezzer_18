package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.OfficialMessageRepository;
import com.taobao.message.msgboxtree.task.action.data.OfficialRequestData;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.network.fetchofficialmessage.FetchOfficialMessageUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialMessageLocalListTaskHandler implements TaskHandler<OfficialRequestData, List<Message>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;
    private OfficialMessageRepository mOfficialMessageRepository;

    public OfficialMessageLocalListTaskHandler(OfficialMessageRepository officialMessageRepository, String str) {
        this.mOfficialMessageRepository = officialMessageRepository;
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<OfficialRequestData> task, TaskObserver<List<Message>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        List<Message> messageList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386729598")) {
            iSurgeon.surgeon$dispatch("1386729598", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier));
        if (!FetchOfficialMessageUtils.getPreUseNewIMBAFlags(this.mIdentifier, strValueOf)) {
            this.mOfficialMessageRepository.deleteAll();
            FetchOfficialMessageUtils.putPreUseNewIMBAFlags(this.mIdentifier, strValueOf, true);
        }
        OfficialRequestData data = task.getData();
        if (data.isSkipCache() || data.isUseNewLogic() || (data.getFetchType() == FetchType.FetchTypeNew && data.getCursor() > 0)) {
            taskObserver.onData(null, new DataInfo(0));
        } else {
            Code sessionCode = data.getSessionCode();
            if (sessionCode == null || TextUtils.isEmpty(sessionCode.getId())) {
                sessionCode = task.getTarget();
            }
            String id = sessionCode.getId();
            if (!TextUtils.isEmpty(id) && id.startsWith(NodeConstant.GENERATED_SESSION_LIST_NODE_ID_PREFIX)) {
                id = id.substring(8);
            }
            long cursor = data.getCursor();
            if (data.getFetchType() == FetchType.FetchTypeOld) {
                if (cursor > 0) {
                    cursor--;
                }
                messageList = this.mOfficialMessageRepository.getOldMessageList(id, cursor, data.getPageSize());
            } else {
                if (cursor > 0) {
                    cursor++;
                }
                messageList = this.mOfficialMessageRepository.getMessageList(id, cursor, data.getPageSize());
            }
            taskObserver.onData(messageList, new DataInfo(0));
        }
        taskObserver.onCompleted();
    }
}
