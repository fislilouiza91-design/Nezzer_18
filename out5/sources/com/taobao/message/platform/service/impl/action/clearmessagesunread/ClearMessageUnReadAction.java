package com.taobao.message.platform.service.impl.action.clearmessagesunread;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.platform.constant.PlatformEventConstants;
import com.taobao.message.platform.service.impl.IEventPoster;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ClearMessageUnReadAction extends BaseClearAllMessageUnreadAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "ClearMessageUnRead";

    public ClearMessageUnReadAction(String str, MessageDatasource messageDatasource, MessageBoxTree messageBoxTree, SessionDatasource sessionDatasource, FolderRepository folderRepository, NodeRepository nodeRepository, IEventPoster iEventPoster) {
        super(str, messageDatasource, messageBoxTree, sessionDatasource, folderRepository, nodeRepository, iEventPoster);
    }

    @Override // com.taobao.message.platform.service.impl.action.clearmessagesunread.BaseClearAllMessageUnreadAction
    public List<ChangedRecoder> getChangeRecorder(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2004905941")) {
            return (List) iSurgeon.surgeon$dispatch("-2004905941", new Object[]{this, list});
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

    @Override // com.taobao.message.platform.service.impl.action.clearmessagesunread.BaseClearAllMessageUnreadAction
    public String getMessageUpdateType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1320823463") ? (String) iSurgeon.surgeon$dispatch("-1320823463", new Object[]{this}) : PlatformEventConstants.MESSAGE_READ_EVENT_NAME;
    }
}
