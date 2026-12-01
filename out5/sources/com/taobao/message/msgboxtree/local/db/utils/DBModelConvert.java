package com.taobao.message.msgboxtree.local.db.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.NodeCodeConverter;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.model.Folder;
import com.taobao.message.msgboxtree.remote.ComputeConverter;
import com.taobao.message.msgboxtree.tree.ChildDefaultValue;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import com.taobao.message.msgboxtree.tree.sort.SortData;
import com.taobao.message.msgboxtree.tree.sort.linear.LinearChildSortData;
import com.taobao.message.orm_common.model.FolderModel;
import com.taobao.message.orm_common.model.NodeModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DBModelConvert {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String CHILD_DEFAULT_COMPUTED = "childDefaultComputed";
    public static final String CHILD_DEFAULT_SYNC_MODE = "childDefaultSyncMode";
    public static final String CHILD_DEFAULT_VIRTUAL = "childDefaultVirtual";
    public static final String CHILD_SORT_DATA = "childSortData";
    public static final String COMPUTED = "computed";
    public static final String SORT_DATA = "sortData";

    public static List<FolderModel> listParseFolderDoToFolderModel(List<Folder> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "213810122")) {
            return (List) iSurgeon.surgeon$dispatch("213810122", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            FolderModel folderDoToFolderModel = parseFolderDoToFolderModel(list.get(size));
            if (folderDoToFolderModel != null) {
                arrayList.add(folderDoToFolderModel);
            }
        }
        return arrayList;
    }

    public static List<Folder> listParseFolderModelToFolderDo(List<FolderModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499284466")) {
            return (List) iSurgeon.surgeon$dispatch("1499284466", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Folder folderModelToFolderDo = parseFolderModelToFolderDo(list.get(size));
            if (folderModelToFolderDo != null) {
                arrayList.add(folderModelToFolderDo);
            }
        }
        return arrayList;
    }

    public static List<NodeModel> listParseNodeDoToNodeModel(List<Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514716066")) {
            return (List) iSurgeon.surgeon$dispatch("1514716066", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            NodeModel nodeDoToNodeModel = parseNodeDoToNodeModel(list.get(size));
            if (nodeDoToNodeModel != null) {
                arrayList.add(nodeDoToNodeModel);
            }
        }
        return arrayList;
    }

    public static List<Node> listParseNodeModelToNodeDo(List<NodeModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523343886")) {
            return (List) iSurgeon.surgeon$dispatch("-1523343886", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Node nodeModelToNodeDo = parseNodeModelToNodeDo(list.get(size));
            if (nodeModelToNodeDo != null) {
                arrayList.add(nodeModelToNodeDo);
            }
        }
        return arrayList;
    }

    public static FolderModel parseFolderDoToFolderModel(Folder folder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-468185271")) {
            return (FolderModel) iSurgeon.surgeon$dispatch("-468185271", new Object[]{folder});
        }
        if (folder == null) {
            return null;
        }
        FolderModel folderModel = new FolderModel();
        folderModel.setFolderId(folder.getFolderId());
        folderModel.setViewType(folder.getViewType());
        HashMap map = new HashMap();
        if (folder.getViewData() != null) {
            map.putAll(folder.getViewData());
        }
        folderModel.setViewData(map);
        HashMap map2 = new HashMap();
        if (folder.getLocalData() != null) {
            map2.putAll(folder.getLocalData());
        }
        folderModel.setLocalData(map2);
        folderModel.setCreateTime(TimeStamp.getCurrentTimeStamp());
        folderModel.setModifyTime(TimeStamp.getCurrentTimeStamp());
        folderModel.setServerTime(TimeStamp.getCurrentTimeStamp());
        return folderModel;
    }

    public static Folder parseFolderModelToFolderDo(FolderModel folderModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848489145")) {
            return (Folder) iSurgeon.surgeon$dispatch("-848489145", new Object[]{folderModel});
        }
        if (folderModel == null) {
            return null;
        }
        Folder folder = new Folder();
        folder.setFolderId(folderModel.getFolderId());
        folder.setViewType(folderModel.getViewType());
        HashMap map = new HashMap();
        if (folderModel.getViewData() != null) {
            map.putAll(folderModel.getViewData());
        }
        folder.setViewData(map);
        HashMap map2 = new HashMap();
        if (folderModel.getLocalData() != null) {
            map2.putAll(folderModel.getLocalData());
        }
        folder.setLocalData(map2);
        return folder;
    }

    public static NodeModel parseNodeDoToNodeModel(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "137313708")) {
            return (NodeModel) iSurgeon.surgeon$dispatch("137313708", new Object[]{node});
        }
        if (node == null) {
            return null;
        }
        NodeModel nodeModel = new NodeModel();
        nodeModel.setNodeId(NodeCodeConverter.getNodeId(node.getNodeCode()));
        nodeModel.setVersion(node.getVersion());
        nodeModel.setParentId(NodeCodeConverter.getNodeId(node.getParentCode()));
        nodeModel.setType(node.getType());
        nodeModel.setIsVirtual(node.isVirtual());
        nodeModel.setSyncMode(node.getSyncMode());
        nodeModel.setSortType(node.getSortType());
        nodeModel.setChildSortType(node.getChildSortType());
        nodeModel.setExt(node.getExt());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CHILD_SORT_DATA, JSON.toJSONString(node.getChildSortData()));
        jSONObject.put(SORT_DATA, JSON.toJSONString(node.getSortData()));
        jSONObject.put(COMPUTED, JSON.toJSONString(node.getComputedMap()));
        if (node.getChildDefault() != null) {
            jSONObject.put(CHILD_DEFAULT_VIRTUAL, Boolean.valueOf(node.getChildDefault().isVirtual()));
            if (node.getChildDefault().getComputedMap() != null) {
                jSONObject.put(CHILD_DEFAULT_COMPUTED, JSON.toJSONString(node.getChildDefault().getComputedMap()));
            }
            jSONObject.put(CHILD_DEFAULT_SYNC_MODE, Integer.valueOf(node.getChildDefault().getSyncMode()));
        }
        nodeModel.setData(jSONObject.toJSONString());
        nodeModel.setStatus(node.getStatus());
        nodeModel.setTag(node.getMergeTag());
        nodeModel.setDataId(NodeCodeConverter.getDataId(node.getDataCode()));
        nodeModel.setCreateTime(TimeStamp.getCurrentTimeStamp());
        nodeModel.setModifyTime(TimeStamp.getCurrentTimeStamp());
        nodeModel.setServerTime(TimeStamp.getCurrentTimeStamp());
        nodeModel.setNeedInit(node.isNeedInit());
        return nodeModel;
    }

    public static Node parseNodeModelToNodeDo(NodeModel nodeModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "239797436")) {
            return (Node) iSurgeon.surgeon$dispatch("239797436", new Object[]{nodeModel});
        }
        if (nodeModel == null) {
            return null;
        }
        NodeImpl nodeImpl = new NodeImpl();
        nodeImpl.setVersion(nodeModel.getVersion());
        nodeImpl.setNodeCode(new Code(nodeModel.getNodeId()));
        nodeImpl.setParentCode(new Code(nodeModel.getParentId()));
        nodeImpl.setConfigNode(1);
        nodeImpl.setVirtual(nodeModel.isVirtual());
        nodeImpl.setSyncMode(nodeModel.getSyncMode());
        nodeImpl.setChildSortType(nodeModel.getChildSortType());
        nodeImpl.setSortType(nodeModel.getSortType());
        nodeImpl.setExt(nodeModel.getExt());
        JSONObject object = JSON.parseObject(nodeModel.getData());
        String string = object.getString(CHILD_SORT_DATA);
        String string2 = object.getString(SORT_DATA);
        String string3 = object.getString(COMPUTED);
        Object linearChildSortData = new LinearChildSortData();
        String string4 = object.getString(CHILD_DEFAULT_COMPUTED);
        if (nodeModel.getChildSortType() == 0) {
            linearChildSortData = JSON.parseObject(string, LinearChildSortData.class);
        }
        SortData sortData = new SortData();
        if (nodeModel.getSortType() == 0) {
            sortData = (SortData) JSON.parseObject(string2, SortData.class);
        }
        if (string3 != null) {
            nodeImpl.setComputedMap(ComputeConverter.convert(string3));
        }
        nodeImpl.setChildSortData(linearChildSortData);
        nodeImpl.setSortData(sortData);
        nodeImpl.setStatus(nodeModel.getStatus());
        nodeImpl.setType(nodeModel.getType());
        nodeImpl.setMergeTag(nodeModel.getTag());
        nodeImpl.setDataCode(new Code(nodeModel.getDataId()));
        ChildDefaultValue childDefaultValue = new ChildDefaultValue();
        childDefaultValue.setComputedMap(ComputeConverter.convert(string4));
        childDefaultValue.setSyncMode(ValueUtil.getInteger(object, CHILD_DEFAULT_SYNC_MODE));
        childDefaultValue.setVirtual(ValueUtil.getBoolean(object, CHILD_DEFAULT_VIRTUAL));
        nodeImpl.setChildDefault(childDefaultValue);
        nodeImpl.setNeedInit(nodeModel.isNeedInit());
        return nodeImpl;
    }
}
