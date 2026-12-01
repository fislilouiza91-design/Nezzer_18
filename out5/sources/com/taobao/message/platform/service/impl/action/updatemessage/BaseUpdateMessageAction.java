package com.taobao.message.platform.service.impl.action.updatemessage;

import androidx.collection.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.MessageActionState;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.helper.PathSelector;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.NodeRepository;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.orm_common.constant.tree.FolderModelKey;
import com.taobao.message.platform.service.impl.IEventPoster;
import com.taobao.message.ripple.datasource.MessageDatasource;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseUpdateMessageAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private FolderRepository folderRepository;
    protected IEventPoster mEventPoster;
    protected String mIdentifier;
    protected MessageBoxTree mMessageBoxTree;
    protected MessageDatasource mMessageDataSource;
    protected SessionDatasource mSessionDataSource;
    private NodeRepository nodeRepository;

    public BaseUpdateMessageAction(String str, MessageDatasource messageDatasource, MessageBoxTree messageBoxTree, SessionDatasource sessionDatasource, FolderRepository folderRepository, NodeRepository nodeRepository, IEventPoster iEventPoster) {
        this.mMessageDataSource = messageDatasource;
        this.mMessageBoxTree = messageBoxTree;
        this.mSessionDataSource = sessionDatasource;
        this.mEventPoster = iEventPoster;
        this.nodeRepository = nodeRepository;
        this.folderRepository = folderRepository;
        this.mIdentifier = str;
    }

    private String convertMessagesToIds(Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "522687064") ? (String) iSurgeon.surgeon$dispatch("522687064", new Object[]{this, set}) : JSON.toJSONString(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMtopParam(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661540428")) {
            return (Map) iSurgeon.surgeon$dispatch("1661540428", new Object[]{this, list});
        }
        HashMap map = new HashMap();
        for (Message message : list) {
            if (map.containsKey(message.getSessionCode())) {
                ((Set) map.get(message.getSessionCode())).add(message.getMessageCode());
            } else {
                HashSet hashSet = new HashSet();
                map.put(message.getSessionCode(), hashSet);
                hashSet.add(message.getMessageCode());
            }
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            HashSet hashSet2 = new HashSet();
            Iterator it = ((Set) entry.getValue()).iterator();
            while (it.hasNext()) {
                String messageId = MessageCodeConverter.getMessageId((Code) it.next());
                if (messageId != null) {
                    hashSet2.add(messageId);
                }
            }
            map2.put(SessionCodeConverter.getSessionId((Code) entry.getKey()), convertMessagesToIds(hashSet2));
        }
        return map2;
    }

    public void execute(final List<Message> list, GetResultListener<List<MessageActionState>, Object> getResultListener, List<MessageActionState> list2, Set<String> set, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933905764")) {
            iSurgeon.surgeon$dispatch("-933905764", new Object[]{this, list, getResultListener, list2, set, callContext});
        } else {
            new ArrayList();
            this.mMessageDataSource.updateMessages(getChangeRecorder(list), new GetResultListener() { // from class: com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                private void handlePostMessageUpdateEvent() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-884326794")) {
                        iSurgeon2.surgeon$dispatch("-884326794", new Object[]{this});
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ContentNode<Message> contentNodeAssembleMessage = ContentNodeBuilder.assembleMessage((Message) it.next());
                        if (contentNodeAssembleMessage != null) {
                            arrayList.add(contentNodeAssembleMessage);
                        }
                    }
                    BaseUpdateMessageAction baseUpdateMessageAction = BaseUpdateMessageAction.this;
                    baseUpdateMessageAction.mEventPoster.postMessageUpdateEvent(baseUpdateMessageAction.getMessageUpdateType(), true, arrayList);
                }

                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-735212887")) {
                        iSurgeon2.surgeon$dispatch("-735212887", new Object[]{this, str, str2, obj});
                    }
                }

                public void onSuccess(Object obj, Object obj2) {
                    Set<List<Node>> setAllLinkPath;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1467456086")) {
                        iSurgeon2.surgeon$dispatch("1467456086", new Object[]{this, obj, obj2});
                        return;
                    }
                    c cVar = new c();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Code sessionCode = ((Message) it.next()).getSessionCode();
                        if (sessionCode != null && (setAllLinkPath = PathSelector.allLinkPath(BaseUpdateMessageAction.this.mMessageBoxTree, 1, sessionCode)) != null) {
                            for (List<Node> list3 : setAllLinkPath) {
                                if (list3 != null) {
                                    for (Node node : list3) {
                                        String messageId = MessageCodeConverter.getMessageId(node.getParentCode());
                                        if (!cVar.contains(messageId) && ("2".equals(messageId) || MessageService.MSG_DB_NOTIFY_DISMISS.equals(messageId) || MessageService.MSG_ACCS_READY_REPORT.equals(messageId))) {
                                            arrayList.add(node.getParentCode());
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (arrayList.size() == 0) {
                        return;
                    }
                    List<Folder> folderList = BaseUpdateMessageAction.this.folderRepository.getFolderList(arrayList);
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
                            BaseUpdateMessageAction.this.folderRepository.update(arrayList2);
                        }
                        EventNodeData eventNodeData = new EventNodeData();
                        eventNodeData.setContentList(folderList);
                        eventNodeData.setType(0);
                        ((TreeEngine) Module.getInstance().get(TreeEngine.class, BaseUpdateMessageAction.this.mIdentifier)).execute(Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, BaseUpdateMessageAction.this.mMessageBoxTree.getRootNode().getNodeCode(), eventNodeData), new SafeTaskObserver(null) { // from class: com.taobao.message.platform.service.impl.action.updatemessage.BaseUpdateMessageAction.1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onCompleted() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "2042541539")) {
                                    iSurgeon3.surgeon$dispatch("2042541539", new Object[]{this});
                                } else {
                                    super.onCompleted();
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onData(Object obj3, DataInfo dataInfo) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "695830486")) {
                                    iSurgeon3.surgeon$dispatch("695830486", new Object[]{this, obj3, dataInfo});
                                }
                            }

                            @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                            public void onError(String str, String str2, Object obj3) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-462913290")) {
                                    iSurgeon3.surgeon$dispatch("-462913290", new Object[]{this, str, str2, obj3});
                                } else {
                                    super.onError(str, str2, obj3);
                                }
                            }
                        }, callContext);
                    }
                    handlePostMessageUpdateEvent();
                    for (Map.Entry entry : BaseUpdateMessageAction.this.getMtopParam(list).entrySet()) {
                        BaseUpdateMessageAction.this.sendMtopRequest((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }, callContext);
        }
    }

    public abstract List<ChangedRecoder> getChangeRecorder(List<Message> list);

    public abstract String getMessageUpdateType();

    public abstract void sendMtopRequest(String str, String str2);
}
