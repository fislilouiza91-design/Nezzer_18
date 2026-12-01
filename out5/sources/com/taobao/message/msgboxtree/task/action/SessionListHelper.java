package com.taobao.message.msgboxtree.task.action;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import com.taobao.message.msgboxtree.tree.Tree;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionListHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String EXT_MOUNT_NODE_CODE = "mount_node_code";
    private final String mTag;
    private final SessionRepository sessionRepository;

    public SessionListHelper(SessionRepository sessionRepository, String str) {
        this.sessionRepository = sessionRepository;
        this.mTag = str;
    }

    public ContentNode convertSessionToNode(Tree tree, Node node, Code code, Session session) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550546138")) {
            return (ContentNode) iSurgeon.surgeon$dispatch("-550546138", new Object[]{this, tree, node, code, session});
        }
        NodeImpl nodeImpl = new NodeImpl();
        nodeImpl.setNodeCode(code);
        nodeImpl.setType(1);
        if (node.getChildDefault() != null) {
            nodeImpl.setSyncMode(node.getChildDefault().getSyncMode());
            nodeImpl.setVirtual(node.getChildDefault().isVirtual());
            nodeImpl.setComputedMap(node.getChildDefault().getComputedMap());
        } else {
            nodeImpl.setSyncMode(0);
            nodeImpl.setVirtual(false);
        }
        nodeImpl.setVersion(tree.getTreeVersion());
        nodeImpl.setParentCode(node.getNodeCode());
        nodeImpl.setDataCode(session.getSessionCode());
        nodeImpl.getExt().put(EXT_MOUNT_NODE_CODE, node.getNodeCode());
        return ContentNodeBuilder.assembleContent(nodeImpl, session);
    }

    public List<ContentNode> findChildNode(Tree tree, Node node, int i, long j, boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761018696")) {
            return (List) iSurgeon.surgeon$dispatch("-761018696", new Object[]{this, tree, node, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
        }
        ArrayList arrayList = new ArrayList();
        List<Session> nonReadListByMergeTag = z2 ? this.sessionRepository.getNonReadListByMergeTag(node.getMergeTag(), i, j, true, false) : this.sessionRepository.getListByMergeTag(node.getMergeTag(), i, j, false, true, false);
        List<Session> tagsListByMergeTag = !z2 ? this.sessionRepository.getTagsListByMergeTag(node.getMergeTag(), -1, -1L, true, false) : null;
        List<Session> nonReadMergeAccountListByMergeTag = z3 ? z2 ? this.sessionRepository.getNonReadMergeAccountListByMergeTag(node.getMergeTag()) : this.sessionRepository.getMergeAccountListByMergeTag(node.getMergeTag()) : null;
        ArrayList<Session> arrayList2 = new ArrayList((nonReadListByMergeTag == null ? 0 : nonReadListByMergeTag.size()) + (tagsListByMergeTag == null ? 0 : tagsListByMergeTag.size()) + (nonReadMergeAccountListByMergeTag != null ? nonReadMergeAccountListByMergeTag.size() : 0));
        HashSet hashSet = new HashSet();
        if (nonReadListByMergeTag != null) {
            for (Session session : nonReadListByMergeTag) {
                arrayList2.add(session);
                hashSet.add(session.getEntityId());
            }
        }
        if (tagsListByMergeTag != null) {
            for (Session session2 : tagsListByMergeTag) {
                if (!hashSet.contains(session2.getEntityId())) {
                    arrayList2.add(session2);
                }
            }
        }
        if (nonReadMergeAccountListByMergeTag != null) {
            arrayList2.addAll(nonReadMergeAccountListByMergeTag);
        }
        String str = this.mTag;
        StringBuilder sb = new StringBuilder("child session size: ");
        sb.append(nonReadListByMergeTag == null ? "null" : Integer.valueOf(nonReadListByMergeTag.size()));
        MessageLog.d(str, sb.toString());
        if (!arrayList2.isEmpty()) {
            for (Session session3 : arrayList2) {
                ContentNode contentNodeConvertSessionToNode = convertSessionToNode(tree, node, ContentNodeBuilder.buildNodeCodeWithSession(session3.getSessionCode()), session3);
                if (contentNodeConvertSessionToNode != null) {
                    arrayList.add(contentNodeConvertSessionToNode);
                }
            }
        }
        return arrayList;
    }

    public List<ContentNode> findChildNodeWithMergeAccount(Tree tree, Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047408062")) {
            return (List) iSurgeon.surgeon$dispatch("1047408062", new Object[]{this, tree, node});
        }
        ArrayList arrayList = new ArrayList();
        List<Session> mergeAccountListByMergeTag = this.sessionRepository.getMergeAccountListByMergeTag(node.getMergeTag());
        String str = this.mTag;
        StringBuilder sb = new StringBuilder("child session size: ");
        sb.append(mergeAccountListByMergeTag == null ? "null" : Integer.valueOf(mergeAccountListByMergeTag.size()));
        MessageLog.d(str, sb.toString());
        if (mergeAccountListByMergeTag != null) {
            for (Session session : mergeAccountListByMergeTag) {
                ContentNode contentNodeConvertSessionToNode = convertSessionToNode(tree, node, ContentNodeBuilder.buildNodeCodeWithSession(session.getSessionCode()), session);
                if (contentNodeConvertSessionToNode != null) {
                    arrayList.add(contentNodeConvertSessionToNode);
                }
            }
        }
        return arrayList;
    }

    public List<ContentNode> findChildNodeWithOfficial(Tree tree, Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375561644")) {
            return (List) iSurgeon.surgeon$dispatch("-1375561644", new Object[]{this, tree, node});
        }
        ArrayList arrayList = new ArrayList();
        SessionModel sessionModel = new SessionModel();
        sessionModel.setMergeTag(node.getMergeTag());
        sessionModel.setType(1000);
        List<Session> listQueryTargetSessionTypeList = this.sessionRepository.queryTargetSessionTypeList(sessionModel, -1, -1L, false, null, null);
        String str = this.mTag;
        StringBuilder sb = new StringBuilder("child session size: ");
        sb.append(listQueryTargetSessionTypeList == null ? "null" : Integer.valueOf(listQueryTargetSessionTypeList.size()));
        MessageLog.d(str, sb.toString());
        if (listQueryTargetSessionTypeList != null) {
            for (Session session : listQueryTargetSessionTypeList) {
                ContentNode contentNodeConvertSessionToNode = convertSessionToNode(tree, node, ContentNodeBuilder.buildNodeCodeWithSession(session.getSessionCode()), session);
                if (contentNodeConvertSessionToNode != null) {
                    arrayList.add(contentNodeConvertSessionToNode);
                }
            }
        }
        return arrayList;
    }

    public List<ContentNode> findChildNodeWithStared(Tree tree, Node node, int i, long j, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729898709")) {
            return (List) iSurgeon.surgeon$dispatch("-729898709", new Object[]{this, tree, node, Integer.valueOf(i), Long.valueOf(j), str, Boolean.valueOf(z)});
        }
        ArrayList arrayList = new ArrayList();
        List<Session> staredListByMergeTag = this.sessionRepository.getStaredListByMergeTag(node.getMergeTag(), i, j, str, true, z);
        String str2 = this.mTag;
        StringBuilder sb = new StringBuilder("child session size: ");
        sb.append(staredListByMergeTag == null ? "null" : Integer.valueOf(staredListByMergeTag.size()));
        MessageLog.d(str2, sb.toString());
        if (staredListByMergeTag != null) {
            for (Session session : staredListByMergeTag) {
                ContentNode contentNodeConvertSessionToNode = convertSessionToNode(tree, node, ContentNodeBuilder.buildNodeCodeWithSession(session.getSessionCode()), session);
                if (contentNodeConvertSessionToNode != null) {
                    arrayList.add(contentNodeConvertSessionToNode);
                }
            }
        }
        return arrayList;
    }
}
