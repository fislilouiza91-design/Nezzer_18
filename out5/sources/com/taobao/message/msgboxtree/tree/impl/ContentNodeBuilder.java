package com.taobao.message.msgboxtree.tree.impl;

import android.taobao.windvane.embed.a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdFormat;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.repository.FolderRepository;
import com.taobao.message.msgboxtree.repository.MessageRepository;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ContentNodeBuilder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "ContentNodeBuilder";
    private FolderRepository mFolderRepository;
    private MessageRepository mMessageRepository;
    private SessionRepository mSessionRepository;
    private TreeExternalProvider mTreeExternalProvider;

    public ContentNodeBuilder(@NonNull MessageRepository messageRepository, @NonNull SessionRepository sessionRepository, @NonNull FolderRepository folderRepository, @Nullable TreeExternalProvider treeExternalProvider) {
        this.mMessageRepository = messageRepository;
        this.mSessionRepository = sessionRepository;
        this.mFolderRepository = folderRepository;
        this.mTreeExternalProvider = treeExternalProvider;
    }

    public static boolean allowsDisplay(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251864088")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("251864088", new Object[]{obj})).booleanValue();
        }
        if (!(obj instanceof Message) && !(obj instanceof Session)) {
            return true;
        }
        try {
            SessionIdPolicy.Mode mode = SessionIdSwitch.isEnabled() ? SessionIdPolicy.Mode.CIPHER : SessionIdPolicy.Mode.PLAIN;
            Code sessionCode = obj instanceof Message ? ((Message) obj).getSessionCode() : ((Session) obj).getSessionCode();
            SessionIdPolicy.Mode modeClassify = SessionIdFormat.classify(sessionCode == null ? null : SessionCodeConverter.getSessionId(sessionCode));
            if (modeClassify == mode) {
                return true;
            }
            SessionIdDiagnostics.detail("display_data_admission", "DISCARDED", "会话 ID 类型与当前链路不一致或缺失，不交给前台展示", new Object[]{"entityType", obj instanceof Message ? "MESSAGE" : RequestPoolManager.Type.SESSION, "idMode", modeClassify, "expectedMode", mode, "nextAction", "LEGACY_REBASE_OR_ORIGINAL_RELOAD"});
            return false;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("display_data_admission", e, false);
            return false;
        }
    }

    public static ContentNode assembleContent(Node node, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098808254")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("-2098808254", new Object[]{node, obj});
        }
        if (obj == null || !allowsDisplay(obj)) {
            return null;
        }
        NodeImpl nodeImpl = (NodeImpl) node.m4clone();
        nodeImpl.setEntityData(obj);
        return nodeImpl;
    }

    @Nullable
    public static ContentNode<Message> assembleMessage(@Nullable Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025903824")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("1025903824", new Object[]{message});
        }
        if (message == null || !allowsDisplay(message)) {
            return null;
        }
        NodeImpl nodeImpl = new NodeImpl();
        String sessionId = SessionCodeConverter.getSessionId(message.getSessionCode());
        nodeImpl.setNodeCode(buildNodeCodeWithMessage(message.getMessageCode()));
        nodeImpl.setParentCode(new Code(a.c(NodeConstant.GENERATED_SESSION_LIST_NODE_ID_PREFIX, sessionId)));
        nodeImpl.setType(2);
        nodeImpl.setDataCode(message.getMessageCode());
        nodeImpl.setEntityData(message);
        return nodeImpl;
    }

    public static List<ContentNode> assembleMessageList(@Nullable List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748500089")) {
            return (List) iSurgeon.surgeon$dispatch("1748500089", new Object[]{list});
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Message> it = list.iterator();
        while (it.hasNext()) {
            ContentNode<Message> contentNodeAssembleMessage = assembleMessage(it.next());
            if (contentNodeAssembleMessage != null) {
                arrayList.add(contentNodeAssembleMessage);
            }
        }
        return arrayList;
    }

    @Nullable
    public static List<ContentNode> assembleNodeList(List<? extends Node> list, MessageRepository messageRepository, SessionRepository sessionRepository, FolderRepository folderRepository) {
        Folder folder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-71291025")) {
            return (List) iSurgeon.surgeon$dispatch("-71291025", new Object[]{list, messageRepository, sessionRepository, folderRepository});
        }
        StringBuilder sb = new StringBuilder("assembleNodeList param size = ");
        sb.append(list != null ? list.size() : 0);
        MessageLog.d(TAG, sb.toString());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Node node : list) {
            if (!(node instanceof ContentNode) || ((ContentNode) node).getEntityData() == null) {
                if (node.isMessageNode()) {
                    arrayList.add(node.getDataCode());
                } else if (node.isSessionNode()) {
                    arrayList2.add(node.getDataCode());
                } else if (node.isFolderNode()) {
                    arrayList3.add(node.getDataCode());
                }
            }
        }
        List<Message> messageList = messageRepository.getMessageList(arrayList);
        List<Session> list2 = sessionRepository.getList(arrayList2);
        List<Folder> folderList = folderRepository.getFolderList(arrayList3);
        HashMap map = new HashMap(16);
        HashMap map2 = new HashMap(16);
        HashMap map3 = new HashMap(16);
        if (messageList != null) {
            for (Message message : messageList) {
                map.put(message.getMessageCode(), message);
            }
        }
        if (list2 != null) {
            for (Session session : list2) {
                map2.put(session.getSessionCode(), session);
            }
        }
        if (folderList != null) {
            for (Folder folder2 : folderList) {
                map3.put(new Code(folder2.getFolderId()), folder2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Node node2 : list) {
            if (!(node2 instanceof ContentNode)) {
                throw new RuntimeException("Stub!");
            }
            ContentNode contentNode = (ContentNode) node2;
            if (contentNode.isMessageNode()) {
                Message message2 = (Message) map.get(node2.getDataCode());
                if (message2 != null) {
                    contentNode.setEntityData(message2);
                }
            } else if (contentNode.isSessionNode()) {
                Session session2 = (Session) map2.get(node2.getDataCode());
                if (session2 != null) {
                    contentNode.setEntityData(session2);
                }
            } else if (contentNode.isFolderNode() && (folder = (Folder) map3.get(node2.getDataCode())) != null) {
                contentNode.setEntityData(folder);
            }
            if (contentNode.getEntityData() != null && allowsDisplay(contentNode.getEntityData())) {
                arrayList4.add(contentNode);
            }
        }
        MessageLog.d(TAG, "assembleNodeList return size = " + arrayList4.size());
        return arrayList4;
    }

    public static Code buildNodeCodeWithMessage(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123133968")) {
            return (Code) iSurgeon.surgeon$dispatch("-1123133968", new Object[]{code});
        }
        String messageId = MessageCodeConverter.getMessageId(code);
        String clientId = MessageCodeConverter.getClientId(code);
        String strConcat = null;
        String strConcat2 = (messageId == null || messageId.isEmpty()) ? null : NodeConstant.GENERATED_MESSAGE_NODE_ID_PREFIX.concat(messageId);
        if (clientId != null && !clientId.isEmpty()) {
            strConcat = NodeConstant.GENERATED_MESSAGE_NODE_ID_PREFIX.concat(clientId);
        }
        return new Code(strConcat2, strConcat);
    }

    public static Code buildNodeCodeWithSession(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299611137")) {
            return (Code) iSurgeon.surgeon$dispatch("-1299611137", new Object[]{code});
        }
        return new Code(NodeConstant.GENERATED_SESSION_LIST_NODE_ID_PREFIX + SessionCodeConverter.getSessionId(code));
    }
}
