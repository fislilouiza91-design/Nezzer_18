package com.taobao.message.platform.service.impl.action.updatemessage;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.mtop.clickmessage.MtopImbaReceiverUserMessageServiceClickMessageRequest;
import com.taobao.message.platform.mtop.clickmessage.MtopImbaReceiverUserMessageServiceClickMessageResponse;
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
public class ReadMessageAction extends BaseUpdateMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public ReadMessageAction(String str, MessageDatasource messageDatasource, MessageBoxTree messageBoxTree, SessionDatasource sessionDatasource, FolderRepository folderRepository, NodeRepository nodeRepository, IEventPoster iEventPoster) {
        super(str, messageDatasource, messageBoxTree, sessionDatasource, folderRepository, nodeRepository, iEventPoster);
    }

    @Override // com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction
    public List<ChangedRecoder> getChangeRecorder(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258906239")) {
            return (List) iSurgeon.surgeon$dispatch("-258906239", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        for (Message message : list) {
            ChangedRecoder changedRecoder = new ChangedRecoder();
            changedRecoder.setEntryCode(message.getMessageCode());
            try {
                if (message.getBody() != null && (message.getBody() instanceof ChatMessageBody)) {
                    ChatMessageBody chatMessageBody = (ChatMessageBody) message.getBody();
                    if (chatMessageBody.getReadStatus() == 0) {
                        chatMessageBody.setReadStatus(1);
                        String jSONString = JSON.toJSONString(chatMessageBody);
                        HashMap map = new HashMap();
                        map.put("body", jSONString);
                        changedRecoder.setChangedMap(map);
                        changedRecoder.setChangedTime(System.currentTimeMillis());
                        arrayList.add(changedRecoder);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    @Override // com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction
    public String getMessageUpdateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-382650429") ? (String) iSurgeon.surgeon$dispatch("-382650429", new Object[]{this}) : PlatformEventConstants.MESSAGE_READ_EVENT_NAME;
    }

    @Override // com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction
    public void sendMtopRequest(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575151310")) {
            iSurgeon.surgeon$dispatch("575151310", new Object[]{this, str, str2});
            return;
        }
        MtopImbaReceiverUserMessageServiceClickMessageRequest mtopImbaReceiverUserMessageServiceClickMessageRequest = new MtopImbaReceiverUserMessageServiceClickMessageRequest();
        mtopImbaReceiverUserMessageServiceClickMessageRequest.setSessionId(str);
        mtopImbaReceiverUserMessageServiceClickMessageRequest.setMessageIds(str2);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(mtopImbaReceiverUserMessageServiceClickMessageRequest), MtopImbaReceiverUserMessageServiceClickMessageResponse.class, new IRemoteListener() { // from class: com.taobao.message.platform.service.impl.action.updatemessage.ReadMessageAction.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1676350553")) {
                    iSurgeon2.surgeon$dispatch("-1676350553", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-428634256")) {
                    iSurgeon2.surgeon$dispatch("-428634256", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                }
            }
        });
    }
}
