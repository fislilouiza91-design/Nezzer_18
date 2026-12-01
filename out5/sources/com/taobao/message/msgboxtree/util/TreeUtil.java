package com.taobao.message.msgboxtree.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.helper.PathSelector;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean checkInNode(Tree tree, Code code, ContentNode contentNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-962417391") ? ((Boolean) iSurgeon.surgeon$dispatch("-962417391", new Object[]{tree, code, contentNode})).booleanValue() : checkInNode(tree, code, contentNode.getParentCode());
    }

    private static boolean checkInNodePath(Tree tree, Code code, Code code2, List<Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716181887")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1716181887", new Object[]{tree, code, code2, list})).booleanValue();
        }
        int i = -1;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).getNodeCode().equals(code)) {
                i = i2;
            }
        }
        if (i < 0) {
            return false;
        }
        for (int i3 = 0; i3 < i; i3++) {
            if (!list.get(i3).isVirtual()) {
                return false;
            }
        }
        return true;
    }

    public static boolean checkInNode(Tree tree, Code code, Code code2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "75334667")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("75334667", new Object[]{tree, code, code2})).booleanValue();
        }
        Set<List<Node>> setAllLinkPath = PathSelector.allLinkPath(tree, code2);
        if (setAllLinkPath != null) {
            Iterator<List<Node>> it = setAllLinkPath.iterator();
            while (it.hasNext()) {
                if (checkInNodePath(tree, code, code2, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
