package com.taobao.message.msgboxtree.tree.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.debug.GraphvizTreePrinter;
import com.taobao.message.msgboxtree.repository.TreeExternalProvider;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.msgboxtree.tree.Tree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeImpl implements Tree {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "TreeImpl";
    private Map<Code, List<Node>> mChildNodeMap;
    private List<Code> mExternalNodeCodeList;
    private Map<Code, Node> mNodeMap;
    private ReadWriteLock mReadWriteLock = new ReentrantReadWriteLock();
    private Node mRootNode;

    @Nullable
    private TreeExternalProvider mTreeExternalProvider;
    private String mTreeVersion;

    @Deprecated
    public TreeImpl(TreeExternalProvider treeExternalProvider) {
        this.mTreeExternalProvider = treeExternalProvider;
        initData();
    }

    private void addNodeImpl(@NonNull Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "477058959")) {
            iSurgeon.surgeon$dispatch("477058959", new Object[]{this, node});
            return;
        }
        if (!checkNode(node)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("node exist.");
            }
            return;
        }
        this.mNodeMap.put(node.getNodeCode(), node);
        List<Node> arrayList = this.mChildNodeMap.get(node.getParentCode());
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mChildNodeMap.put(node.getParentCode(), arrayList);
        }
        arrayList.add(node);
    }

    private boolean checkNode(@NonNull Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943389446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1943389446", new Object[]{this, node})).booleanValue();
        }
        return !this.mNodeMap.containsKey(node.getNodeCode());
    }

    private Node getEntityNode(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1648776369")) {
            return (Node) iSurgeon.surgeon$dispatch("1648776369", new Object[]{this, node});
        }
        if (!node.isMirrorNode()) {
            return node;
        }
        Node node2 = getNode(node.getDataCode());
        if (node2 == null && Env.isDebug()) {
            throw new IllegalStateException("The mirror node is associated with a nonexistent node");
        }
        if (!node2.isMirrorNode() || !Env.isDebug()) {
            return node2;
        }
        throw new IllegalStateException("The mirror node can not be associated with the mirror node. srcNodeId: " + node.getNodeCode().toDisplayName() + " entityNodeId: " + node2.getNodeCode().toDisplayName());
    }

    private void initData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038980862")) {
            iSurgeon.surgeon$dispatch("-1038980862", new Object[]{this});
            return;
        }
        Map<Code, Node> map = this.mNodeMap;
        if (map == null) {
            this.mNodeMap = new HashMap(8);
        } else {
            map.clear();
        }
        Map<Code, List<Node>> map2 = this.mChildNodeMap;
        if (map2 == null) {
            this.mChildNodeMap = new HashMap(8);
        } else {
            map2.clear();
        }
        List<Code> list = this.mExternalNodeCodeList;
        if (list == null) {
            this.mExternalNodeCodeList = new ArrayList();
        } else {
            list.clear();
        }
        this.mRootNode = null;
    }

    private boolean isEqualEntity(Node node, Node node2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-897475995")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-897475995", new Object[]{this, node, node2})).booleanValue();
        }
        Node entityNode = getEntityNode(node);
        Node entityNode2 = getEntityNode(node2);
        if (entityNode2.getDataCode().equals(entityNode.getDataCode())) {
            if (entityNode.isMessageNode() && entityNode2.isMessageNode()) {
                return true;
            }
            if (entityNode.isSessionNode() && entityNode.isSessionNode()) {
                return true;
            }
            if (entityNode.isFolderNode() && entityNode.isFolderNode()) {
                return true;
            }
        }
        return false;
    }

    private List<Node> listLinkNodeImpl(int i, Code code, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1362395763")) {
            return (List) iSurgeon.surgeon$dispatch("-1362395763", new Object[]{this, Integer.valueOf(i), code, Boolean.valueOf(z)});
        }
        ArrayList arrayList = new ArrayList();
        for (Node node : listNode()) {
            Node entityNode = (z || i == 3) ? node : getEntityNode(node);
            if (i == entityNode.getType() && code.equals(entityNode.getDataCode())) {
                arrayList.add(node);
            }
        }
        return arrayList;
    }

    private void lockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055195931")) {
            iSurgeon.surgeon$dispatch("1055195931", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().lock();
        }
    }

    private void lockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668690362")) {
            iSurgeon.surgeon$dispatch("1668690362", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().lock();
        }
    }

    private void unlockRead() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1257145054")) {
            iSurgeon.surgeon$dispatch("-1257145054", new Object[]{this});
        } else {
            this.mReadWriteLock.readLock().unlock();
        }
    }

    private void unlockWrite() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294403437")) {
            iSurgeon.surgeon$dispatch("-1294403437", new Object[]{this});
        } else {
            this.mReadWriteLock.writeLock().unlock();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public void addNode(List<Node> list) {
        List<Node> nodeList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039261628")) {
            iSurgeon.surgeon$dispatch("1039261628", new Object[]{this, list});
            return;
        }
        lockWrite();
        if (list == null) {
            try {
                if (Env.isDebug()) {
                    throw new IllegalArgumentException("Contains an empty node. Build Tree Error.");
                }
            } catch (Throwable th) {
                unlockWrite();
                throw th;
            }
        }
        for (Node node : list) {
            TreeExternalProvider treeExternalProvider = this.mTreeExternalProvider;
            if (treeExternalProvider != null && (nodeList = treeExternalProvider.getNodeList(node)) != null) {
                for (Node node2 : nodeList) {
                    node2.setParentCode(node.getNodeCode());
                    addNodeImpl(node2);
                }
            }
            addNodeImpl(node);
        }
        unlockWrite();
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public void build(String str, @NonNull List<Node> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1820810683")) {
            iSurgeon.surgeon$dispatch("1820810683", new Object[]{this, str, list});
            return;
        }
        lockWrite();
        try {
            try {
                this.mTreeVersion = str;
                initData();
                addNode(list);
                for (Node node : list) {
                    if (node.getParentCode() == null || node.getParentCode().isNull() || NodeConstant.ROOT_NODE_CODE.equals(node.getNodeCode())) {
                        if (this.mRootNode == null) {
                            this.mRootNode = node;
                        } else if (NodeConstant.ROOT_NODE_CODE.equals(node.getNodeCode())) {
                            this.mRootNode = node;
                        } else if (Env.isDebug()) {
                            throw new IllegalArgumentException("Contains multiple root nodes. Build Tree Error. currentNodeId: " + node.getNodeCode().toDisplayName() + " rootNodeId: " + this.mRootNode.getNodeCode().toDisplayName());
                        }
                    }
                }
                if (this.mRootNode == null && Env.isDebug()) {
                    throw new IllegalArgumentException("The root node has not been found");
                }
                if (Env.isDebug()) {
                    MessageLog.d(TAG, GraphvizTreePrinter.getContent(listNode()));
                }
                unlockWrite();
            } catch (Exception e) {
                e.printStackTrace();
                unlockWrite();
            }
        } catch (Throwable th) {
            unlockWrite();
            throw th;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public Node getNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312297937")) {
            return (Node) iSurgeon.surgeon$dispatch("-312297937", new Object[]{this, code});
        }
        lockRead();
        try {
            return this.mNodeMap.get(code);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    @Nullable
    public Node getParentNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499758649")) {
            return (Node) iSurgeon.surgeon$dispatch("1499758649", new Object[]{this, code});
        }
        lockRead();
        try {
            Node node = getNode(code);
            if (node == null) {
                return null;
            }
            return getNode(node.getParentCode());
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public Node getRootNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060954142")) {
            return (Node) iSurgeon.surgeon$dispatch("1060954142", new Object[]{this});
        }
        lockRead();
        try {
            return this.mRootNode;
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public String getTreeVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2073211240")) {
            return (String) iSurgeon.surgeon$dispatch("2073211240", new Object[]{this});
        }
        lockRead();
        try {
            return this.mTreeVersion;
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listChildNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2081536346")) {
            return (List) iSurgeon.surgeon$dispatch("2081536346", new Object[]{this, code});
        }
        lockRead();
        try {
            ArrayList arrayList = new ArrayList();
            List<Node> list = this.mChildNodeMap.get(code);
            if (list != null) {
                arrayList.addAll(list);
            }
            if (arrayList.isEmpty()) {
                unlockRead();
                return null;
            }
            unlockRead();
            return arrayList;
        } catch (Throwable th) {
            unlockRead();
            throw th;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listDirectLinkNode(int i, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726669942")) {
            return (List) iSurgeon.surgeon$dispatch("1726669942", new Object[]{this, Integer.valueOf(i), code});
        }
        lockRead();
        if (code == null) {
            unlockRead();
            return null;
        }
        try {
            return listLinkNodeImpl(i, code, true);
        } finally {
            unlockRead();
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listLinkNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1620718830")) {
            return (List) iSurgeon.surgeon$dispatch("1620718830", new Object[]{this, code});
        }
        lockRead();
        try {
            ArrayList arrayList = new ArrayList();
            Node node = getNode(code);
            if (node == null) {
                unlockRead();
                return null;
            }
            for (Node node2 : listNode()) {
                if (isEqualEntity(node, node2) && !code.equals(node2.getNodeCode())) {
                    arrayList.add(node2);
                }
            }
            unlockRead();
            return arrayList;
        } catch (Throwable th) {
            unlockRead();
            throw th;
        }
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    @Nullable
    public List<Node> listLogicChildNode(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293245770")) {
            return (List) iSurgeon.surgeon$dispatch("293245770", new Object[]{this, code});
        }
        lockRead();
        try {
            ArrayList arrayList = new ArrayList();
            List<Node> list = this.mChildNodeMap.get(code);
            if (list != null) {
                Iterator<Node> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(getEntityNode(it.next()));
                }
            }
            if (arrayList.isEmpty()) {
                unlockRead();
                return null;
            }
            unlockRead();
            return arrayList;
        } catch (Throwable th) {
            unlockRead();
            throw th;
        }
    }

    public Collection<Node> listNode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1469557227") ? (Collection) iSurgeon.surgeon$dispatch("1469557227", new Object[]{this}) : Collections.unmodifiableCollection(this.mNodeMap.values());
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    @Nullable
    public List<Node> listRootPathNode(Code code) {
        Node node;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1381290017")) {
            return (List) iSurgeon.surgeon$dispatch("1381290017", new Object[]{this, code});
        }
        lockRead();
        try {
            ArrayList arrayList = new ArrayList();
            Node node2 = getNode(code);
            Code nodeCode = null;
            if (node2 == null) {
                unlockRead();
                return null;
            }
            while (node2 != null) {
                arrayList.add(node2);
                nodeCode = node2.getNodeCode();
                node2 = getParentNode(nodeCode);
            }
            if (nodeCode == null || getRootNode() == null || !nodeCode.equals(getRootNode().getNodeCode())) {
                String displayName = "/N";
                String displayName2 = nodeCode == null ? "/N" : nodeCode.toDisplayName();
                if (nodeCode != null && (node = getNode(nodeCode)) != null) {
                    displayName = node.getParentCode().toDisplayName();
                }
                if (Env.isDebug()) {
                    throw new IllegalStateException("The node's parent does not exist. lastNodeId: " + displayName2 + "parentId: " + displayName);
                }
            }
            unlockRead();
            return arrayList;
        } catch (Throwable th) {
            unlockRead();
            throw th;
        }
    }

    public void setExternalProvider(TreeExternalProvider treeExternalProvider) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1307280194")) {
            iSurgeon.surgeon$dispatch("-1307280194", new Object[]{this, treeExternalProvider});
        } else {
            this.mTreeExternalProvider = treeExternalProvider;
        }
    }

    public TreeImpl() {
        initData();
    }

    @Override // com.taobao.message.msgboxtree.tree.Tree
    public List<Node> listLinkNode(int i, Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-801496659")) {
            return (List) iSurgeon.surgeon$dispatch("-801496659", new Object[]{this, Integer.valueOf(i), code});
        }
        lockRead();
        if (code == null) {
            unlockRead();
            return null;
        }
        try {
            return listLinkNodeImpl(i, code, false);
        } finally {
            unlockRead();
        }
    }
}
