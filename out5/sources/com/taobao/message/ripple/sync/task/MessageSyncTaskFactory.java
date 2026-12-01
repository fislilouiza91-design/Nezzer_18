package com.taobao.message.ripple.sync.task;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.procotol.ProtocolInfo;
import com.taobao.message.kit.procotol.ProtocolParser;
import com.taobao.message.kit.result.Result;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.sync.executor.BizModel;
import com.taobao.message.sync.executor.inter.BaseTask;
import com.taobao.message.sync.executor.inter.BaseTaskFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageSyncTaskFactory implements BaseTaskFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "IM_MessageSyncTaskFactory";
    private String identifier;

    public MessageSyncTaskFactory(String str) {
        this.identifier = str;
    }

    @Override // com.taobao.message.sync.executor.inter.BaseTaskFactory
    public List<BaseTask> createTasks(@NonNull List<BizModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976763525")) {
            return (List) iSurgeon.surgeon$dispatch("976763525", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        MessageAndSessionTask messageAndSessionTask = new MessageAndSessionTask();
        for (BizModel bizModel : list) {
            Result resultProcess = ProtocolParser.process(bizModel.getBizData());
            if (resultProcess.isSuccess() && resultProcess.getData() != null) {
                if (((ProtocolInfo) resultProcess.getData()).bodyEntity instanceof Message) {
                    messageAndSessionTask.addMessage((Message) ((ProtocolInfo) resultProcess.getData()).bodyEntity, bizModel.isFirstSync(), bizModel.isHasMore(), bizModel.getFromTaskId(), bizModel.getSyncContext());
                } else if (((ProtocolInfo) resultProcess.getData()).bodyEntity instanceof Session) {
                    messageAndSessionTask.addSession((Session) ((ProtocolInfo) resultProcess.getData()).bodyEntity, bizModel.getFromTaskId(), bizModel.getSyncContext());
                }
            }
        }
        arrayList.add(messageAndSessionTask);
        return arrayList;
    }

    @Override // com.taobao.message.sync.executor.inter.BaseTaskFactory
    public boolean isSupportType(int i, int i2, String str, @NonNull BizModel bizModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-914278402")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-914278402", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, bizModel})).booleanValue();
        }
        Result resultProcessHead = ProtocolParser.processHead(bizModel.getBizData());
        if (resultProcessHead.isSuccess() && resultProcessHead.getData() != null) {
            String identifier = ConfigManager.getInstance().getLoginAdapter().getIdentifier();
            if ((((ProtocolInfo) resultProcessHead.getData()).header.type == 1 || ((ProtocolInfo) resultProcessHead.getData()).header.type == 12) && TextUtils.equals(identifier, this.identifier)) {
                return true;
            }
        }
        return false;
    }
}
