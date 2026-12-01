package com.taobao.message.msgboxtree.engine.helper;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.sort.SortHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "NodeHelper";
    private SortHelper mSortHelper = new SortHelper();

    public int countNode(List<ContentNode> list, int i) {
        int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-18493920")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-18493920", new Object[]{this, list, Integer.valueOf(i)})).intValue();
        }
        if (list == null) {
            return 0;
        }
        Iterator<ContentNode> it = list.iterator();
        while (it.hasNext()) {
            if (i == it.next().getType()) {
                i2++;
            }
        }
        return i2;
    }

    public List<ContentNode> filter(List<ContentNode> list, long j, FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1226736982")) {
            return (List) iSurgeon.surgeon$dispatch("1226736982", new Object[]{this, list, Long.valueOf(j), fetchType});
        }
        MessageLog.d(TAG, new Object[]{Thread.currentThread().getName(), "#cursor filter before size: ", Integer.valueOf(list.size())});
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ContentNode contentNode = (ContentNode) arrayList.get(size);
            if (FetchType.FetchTypeOld.equals(fetchType) && contentNode.getSortKey() < j) {
                arrayList.remove(size);
            }
        }
        MessageLog.d(TAG, new Object[]{Thread.currentThread().getName(), "#cursor filter after size: ", Integer.valueOf(arrayList.size())});
        return arrayList;
    }

    public boolean isObtainEndSegment(long j, FetchType fetchType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868881621")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("868881621", new Object[]{this, Long.valueOf(j), fetchType})).booleanValue();
        }
        return j == -1 || FetchType.FetchTypeOld.equals(fetchType);
    }

    public <T> List<T> selectInnerMessageList(List<ContentNode> list, int i, Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661756467")) {
            return (List) iSurgeon.surgeon$dispatch("1661756467", new Object[]{this, list, Integer.valueOf(i), cls});
        }
        ArrayList arrayList = new ArrayList();
        for (ContentNode contentNode : list) {
            if (contentNode.getType() == i) {
                arrayList.add(contentNode.getEntityData());
            }
        }
        return arrayList;
    }

    public int selectOldNode(List<ContentNode> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1694699236")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1694699236", new Object[]{this, list, Integer.valueOf(i)})).intValue();
        }
        if (list == null) {
            return -1;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).getType() == i) {
                return i2;
            }
        }
        return -1;
    }

    public void sort(Node node, @NonNull List<ContentNode> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813692299")) {
            iSurgeon.surgeon$dispatch("-813692299", new Object[]{this, node, list});
        } else {
            this.mSortHelper.sort(node, list);
        }
    }

    public List<ContentNode> filter(List<ContentNode> list, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230068721")) {
            return (List) iSurgeon.surgeon$dispatch("230068721", new Object[]{this, list, Integer.valueOf(i)});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
            list = arrayList;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).getType() != i) {
                list.remove(size);
            }
        }
        return arrayList;
    }

    public List<ContentNode> filter(List<ContentNode> list, int i, boolean z, int i2) {
        int size;
        int i3;
        int i4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729191710")) {
            return (List) iSurgeon.surgeon$dispatch("-1729191710", new Object[]{this, list, Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2)});
        }
        MessageLog.d(TAG, new Object[]{Thread.currentThread().getName(), "#filterType filter before size: ", Integer.valueOf(list.size())});
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            size = arrayList.size() - 1;
            i3 = 0;
            i4 = -1;
        } else {
            size = 0;
            i3 = 0;
            i4 = 1;
        }
        int i5 = 0;
        while (i3 < arrayList.size()) {
            i3++;
            int i6 = size + i4;
            Node node = (Node) arrayList.get(size);
            if (hashSet.contains(node.getNodeCode())) {
                arrayList2.add(Integer.valueOf(size));
            } else {
                hashSet.add(node.getNodeCode());
                if (node.getType() == i && (i5 = i5 + 1) > i2) {
                    arrayList2.add(Integer.valueOf(size));
                }
            }
            size = i6;
        }
        if (z) {
            Collections.reverse(arrayList2);
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            arrayList.remove(((Integer) arrayList2.get(size2)).intValue());
        }
        MessageLog.d(TAG, new Object[]{Thread.currentThread().getName(), "#filterType filter after size: ", Integer.valueOf(arrayList.size())});
        return arrayList;
    }
}
