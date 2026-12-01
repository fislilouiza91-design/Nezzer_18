package com.taobao.message.msgboxtree.remote;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.procotol.ProtocolInfo;
import com.taobao.message.kit.procotol.ProtocolParser;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.model.CursorTime;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.model.Mirror;
import com.taobao.message.msgboxtree.tree.ChildDefaultValue;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.msgboxtree.tree.sort.SortData;
import com.taobao.message.msgboxtree.tree.sort.linear.LinearChildSortData;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String KEY_MERGE_TAG = "tag";

    public static List<NodeImpl> convert(String str, List<RemoteNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1327375305") ? (List) iSurgeon.surgeon$dispatch("-1327375305", new Object[]{str, list}) : convert(str, list, null);
    }

    @Nullable
    public static List<NodeImpl> convert(String str, List<RemoteNode> list, @Nullable CursorTime cursorTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388313795")) {
            return (List) iSurgeon.surgeon$dispatch("-1388313795", new Object[]{str, list, cursorTime});
        }
        if (list == null || list.isEmpty()) {
            if (cursorTime == null) {
                return null;
            }
            cursorTime.startCursorTime = 0L;
            cursorTime.endCursorTime = 0L;
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (cursorTime != null) {
            cursorTime.startCursorTime = Long.MAX_VALUE;
            cursorTime.endCursorTime = Long.MIN_VALUE;
        }
        Iterator<RemoteNode> it = list.iterator();
        while (it.hasNext()) {
            NodeImpl nodeImplConvert = convert(str, it.next());
            if (nodeImplConvert != null) {
                arrayList.add(nodeImplConvert);
                if (cursorTime != null) {
                    cursorTime.startCursorTime = Math.min(cursorTime.startCursorTime, nodeImplConvert.getSortKey());
                    cursorTime.endCursorTime = Math.max(cursorTime.endCursorTime, nodeImplConvert.getSortKey());
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static NodeImpl convert(String str, @Nullable RemoteNode remoteNode) {
        Mirror mirror;
        Message message;
        Session session;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2060574183")) {
            return (NodeImpl) iSurgeon.surgeon$dispatch("2060574183", new Object[]{str, remoteNode});
        }
        if (remoteNode == null) {
            return null;
        }
        NodeImpl nodeImpl = new NodeImpl();
        nodeImpl.setVersion(str);
        nodeImpl.setNodeCode(new Code(remoteNode.getNodeId()));
        nodeImpl.setParentCode(new Code(remoteNode.getParentNodeId()));
        nodeImpl.setConfigNode(remoteNode.getConfigNode());
        nodeImpl.setVirtual(remoteNode.isVirtual());
        nodeImpl.setSyncMode(remoteNode.getSyncMode());
        nodeImpl.setType(remoteNode.getType());
        nodeImpl.setStatus(remoteNode.getStatus());
        nodeImpl.setDataCode(new Code(remoteNode.getDataId()));
        nodeImpl.setNeedInit(remoteNode.isNeedInit());
        nodeImpl.setChildSortType(remoteNode.getChildSortType());
        if (remoteNode.getExt() != null) {
            try {
                nodeImpl.setExt(JSON.parseObject(remoteNode.getExt()));
            } catch (Exception unused) {
            }
        }
        nodeImpl.setChildSortData(new LinearChildSortData());
        if (remoteNode.getChildSortType() == 0 && remoteNode.getChildSortData() != null) {
            nodeImpl.setChildSortData(JSON.parseObject(remoteNode.getChildSortData(), LinearChildSortData.class));
        }
        nodeImpl.setSortType(remoteNode.getSortType());
        nodeImpl.setSortData(new SortData());
        if (remoteNode.getSortType() == 0 && remoteNode.getSortData() != null) {
            nodeImpl.setSortData((SortData) JSON.parseObject(remoteNode.getSortData(), SortData.class));
        }
        if (remoteNode.getData() != null) {
            if (remoteNode.getType() == 1) {
                Result resultProcess = ProtocolParser.process(remoteNode.getData());
                if (resultProcess.isSuccess() && resultProcess.getData() != null && (((ProtocolInfo) resultProcess.getData()).bodyEntity instanceof Session) && (session = (Session) ((ProtocolInfo) resultProcess.getData()).bodyEntity) != null) {
                    Map<String, String> sessionData = session.getSessionData();
                    Map<String, String> localData = session.getLocalData();
                    if (localData == null) {
                        localData = new HashMap<>();
                        session.setLocalData(localData);
                    }
                    if (sessionData != null) {
                        localData.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_SUMMRY, sessionData.get("content"));
                        localData.put(SessionViewMappingKey.LOCAL_KEY_LAST_MSG_TIME, sessionData.get(SessionViewMappingKey.VIEW_ATTR_VIEW_MODIFY_TIME));
                        localData.put("nonReadNumber", String.valueOf(ValueUtil.getInteger(sessionData, "nonReadNumber", 0)));
                    }
                    nodeImpl.setEntityData(session);
                    nodeImpl.setDataCode(session.getSessionCode());
                }
            } else if (remoteNode.getType() == 2) {
                Result resultProcess2 = ProtocolParser.process(remoteNode.getData());
                if (resultProcess2.isSuccess() && resultProcess2.getData() != null && (((ProtocolInfo) resultProcess2.getData()).bodyEntity instanceof Message) && (message = (Message) ((ProtocolInfo) resultProcess2.getData()).bodyEntity) != null) {
                    nodeImpl.setEntityData(message);
                    nodeImpl.setDataCode(message.getMessageCode());
                    nodeImpl.setNodeCode(ContentNodeBuilder.buildNodeCodeWithMessage(message.getMessageCode()));
                }
            } else if (remoteNode.getType() == 0) {
                Folder folder = (Folder) JSON.parseObject(remoteNode.getData(), Folder.class);
                if (folder != null) {
                    nodeImpl.setEntityData(folder);
                    nodeImpl.setDataCode(new Code(folder.getFolderId()));
                }
            } else if (remoteNode.getType() == 3 && (mirror = (Mirror) JSON.parseObject(remoteNode.getData(), Mirror.class)) != null) {
                nodeImpl.setEntityData(mirror);
                nodeImpl.setDataCode(new Code(mirror.getRelatedNodeId()));
            }
        }
        nodeImpl.setComputedMap(ComputeConverter.convert(remoteNode.getComputed()));
        if (remoteNode.getExt() != null) {
            nodeImpl.setMergeTag(JSON.parseObject(remoteNode.getExt()).getString(KEY_MERGE_TAG));
        }
        ChildDefaultValue childDefaultValue = new ChildDefaultValue();
        childDefaultValue.setVirtual(remoteNode.isChildDefaultVirtual());
        childDefaultValue.setSyncMode(remoteNode.getChildDefaultSyncMode());
        childDefaultValue.setComputedMap(ComputeConverter.convert(remoteNode.getChildDefaultComputed()));
        nodeImpl.setChildDefault(childDefaultValue);
        return nodeImpl;
    }
}
