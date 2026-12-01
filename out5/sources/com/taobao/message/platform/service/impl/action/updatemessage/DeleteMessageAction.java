package com.taobao.message.platform.service.impl.action.updatemessage;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.mtop.deletemessage.MtopImbaReceiverUserMessageServericeDeleteMessageRequest;
import com.taobao.message.platform.mtop.deletemessage.MtopImbaReceiverUserMessageServericeDeleteMessageResponse;
import com.taobao.message.platform.service.impl.IEventPoster;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.tao.remotebusiness.IRemoteListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DeleteMessageAction extends BaseUpdateMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public DeleteMessageAction(String str, MessageDatasource messageDatasource, MessageBoxTree messageBoxTree, SessionDatasource sessionDatasource, FolderRepository folderRepository, NodeRepository nodeRepository, IEventPoster iEventPoster) {
        super(str, messageDatasource, messageBoxTree, sessionDatasource, folderRepository, nodeRepository, iEventPoster);
    }

    @Override // com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction
    public List<ChangedRecoder> getChangeRecorder(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221639338")) {
            return (List) iSurgeon.surgeon$dispatch("-221639338", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            ChangedRecoder changedRecoder = new ChangedRecoder();
            changedRecoder.setEntryCode(message.getMessageCode());
            HashMap map = new HashMap();
            map.put("status", 1);
            changedRecoder.setChangedMap(map);
            changedRecoder.setChangedTime(System.currentTimeMillis());
            arrayList.add(changedRecoder);
        }
        return arrayList;
    }

    @Override // com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction
    public String getMessageUpdateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1069161202") ? (String) iSurgeon.surgeon$dispatch("-1069161202", new Object[]{this}) : PlatformEventConstants.MESSAGE_DELETE_EVENT_NAME;
    }

    @Override // com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction
    public void sendMtopRequest(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603130663")) {
            iSurgeon.surgeon$dispatch("-1603130663", new Object[]{this, str, str2});
            return;
        }
        MtopImbaReceiverUserMessageServericeDeleteMessageRequest mtopImbaReceiverUserMessageServericeDeleteMessageRequest = new MtopImbaReceiverUserMessageServericeDeleteMessageRequest();
        mtopImbaReceiverUserMessageServericeDeleteMessageRequest.setSessionId(str);
        mtopImbaReceiverUserMessageServericeDeleteMessageRequest.setMessageIds(str2);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(mtopImbaReceiverUserMessageServericeDeleteMessageRequest), MtopImbaReceiverUserMessageServericeDeleteMessageResponse.class, new IRemoteListener() { // from class: com.taobao.message.platform.service.impl.action.updatemessage.DeleteMessageAction.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1957152580")) {
                    iSurgeon2.surgeon$dispatch("-1957152580", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1121388293")) {
                    iSurgeon2.surgeon$dispatch("-1121388293", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                }
            }
        });
    }
}
