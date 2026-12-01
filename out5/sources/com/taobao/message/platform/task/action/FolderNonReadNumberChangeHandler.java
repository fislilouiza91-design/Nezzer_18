package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import androidx.collection.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.helper.PathSelector;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.orm_common.constant.tree.FolderModelKey;
import com.taobao.message.orm_common.model.ChatMessageBody;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FolderNonReadNumberChangeHandler extends ActionHandler<EventNodeData<Message>, ContentNode, ContentNode> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private FolderRepository mFolderRepository;
    private String mIdentifier;

    public FolderNonReadNumberChangeHandler(FolderRepository folderRepository, String str) {
        this.mFolderRepository = folderRepository;
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921753652")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1921753652", new Object[]{this, node})).booleanValue();
        }
        String messageId = MessageCodeConverter.getMessageId(node.getNodeCode());
        return (TextUtils.equals(messageId, MessageService.MSG_ACCS_NOTIFY_DISMISS) || TextUtils.equals(messageId, AgooConstants.ACK_REMOVE_PACKAGE) || TextUtils.equals(messageId, AgooConstants.ACK_BODY_NULL)) && node.isSessionNode();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ContentNode, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, ContentNode contentNode, DataInfo dataInfo, CallContext callContext) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703188782")) {
            return (Pair) iSurgeon.surgeon$dispatch("-703188782", new Object[]{this, task, executeStore, contentNode, dataInfo, callContext});
        }
        EventNodeData<Message> data = task.getData();
        if (data.getType() == 2) {
            List<Message> contentList = data.getContentList();
            if (contentList == null || contentList.size() <= 0) {
                i = 0;
            } else {
                Iterator<Message> it = contentList.iterator();
                i = 0;
                while (it.hasNext()) {
                    ChatMessageBody chatMessageBody = (ChatMessageBody) it.next().getBody();
                    if (chatMessageBody != null && chatMessageBody.getReadStatus() == 0) {
                        i++;
                    }
                }
            }
            if (i <= 0) {
                return new Pair<>(contentNode, dataInfo);
            }
            c cVar = new c();
            ArrayList arrayList = new ArrayList();
            Set<List<Node>> setAllLinkPath = PathSelector.allLinkPath(task.getTree(), 1, contentNode.getDataCode());
            if (setAllLinkPath != null) {
                for (List<Node> list : setAllLinkPath) {
                    if (list != null) {
                        for (Node node : list) {
                            String messageId = MessageCodeConverter.getMessageId(node.getParentCode());
                            if (!cVar.contains(messageId) && ("2".equals(messageId) || MessageService.MSG_DB_NOTIFY_DISMISS.equals(messageId) || MessageService.MSG_ACCS_READY_REPORT.equals(messageId))) {
                                arrayList.add(node.getParentCode());
                            }
                        }
                    }
                }
            }
            if (arrayList.size() == 0) {
                return new Pair<>(contentNode, dataInfo);
            }
            List<Folder> folderList = this.mFolderRepository.getFolderList(arrayList);
            if (folderList != null && folderList.size() > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (Folder folder : folderList) {
                    int integer = ValueUtil.getInteger(folder.getViewData(), "nonReadNumber");
                    if (integer > 0) {
                        folder.getViewData().put("nonReadNumber", String.valueOf(integer - 1));
                        ChangedRecoder changedRecoder = new ChangedRecoder();
                        changedRecoder.setEntryCode(new Code(folder.getFolderId()));
                        HashMap map = new HashMap();
                        map.put(FolderModelKey.VIEW_DATA, folder.getViewData());
                        changedRecoder.setChangedMap(map);
                        arrayList2.add(changedRecoder);
                    }
                }
                if (arrayList2.size() > 0) {
                    this.mFolderRepository.update(arrayList2);
                    EventNodeData eventNodeData = new EventNodeData();
                    eventNodeData.setContentList(folderList);
                    eventNodeData.setType(0);
                    ((TreeEngine) Module.getInstance().get(TreeEngine.class, this.mIdentifier)).execute(Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, task.getTree().getRootNode().getNodeCode(), eventNodeData), new SafeTaskObserver(null) { // from class: com.taobao.message.platform.task.action.FolderNonReadNumberChangeHandler.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onCompleted() {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-800056077")) {
                                iSurgeon2.surgeon$dispatch("-800056077", new Object[]{this});
                            } else {
                                super.onCompleted();
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onData(Object obj, DataInfo dataInfo2) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-1850056986")) {
                                iSurgeon2.surgeon$dispatch("-1850056986", new Object[]{this, obj, dataInfo2});
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onError(String str, String str2, Object obj) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-966523898")) {
                                iSurgeon2.surgeon$dispatch("-966523898", new Object[]{this, str, str2, obj});
                            } else {
                                super.onError(str, str2, obj);
                            }
                        }
                    }, callContext);
                }
            }
        }
        return new Pair<>(contentNode, dataInfo);
    }
}
