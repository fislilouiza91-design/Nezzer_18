package com.taobao.android.job.core.graph;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
final class DependencyGraphImpl<T, R> implements DependencyGraph<T, R>, Serializable {
    private Map<T, Node<T, R>> nodes = new HashMap();

    private void addEdges(Node<T, R> node, Node<T, R> node2) {
        if (node.equals(node2)) {
            return;
        }
        node.addOutGoingNode(node2);
        node2.addInComingNode(node);
    }

    private Node<T, R> addOrGet(T t7) {
        if (this.nodes.containsKey(t7)) {
            return this.nodes.get(t7);
        }
        Node<T, R> nodeCreate = Nodes.create(t7);
        this.nodes.put(t7, nodeCreate);
        return nodeCreate;
    }

    private boolean allParentProcessed(Set<Node<T, R>> set) {
        Iterator<Node<T, R>> it = set.iterator();
        while (it.hasNext()) {
            if (it.next().isNotProcessed()) {
                return false;
            }
        }
        return true;
    }

    private void doProcess(Set<Node<T, R>> set, Set<Node<T, R>> set2) {
        for (Node<T, R> node : set2) {
            if (node.isNotProcessed() && allParentProcessed(node.getInComingNodes())) {
                set.add(node);
            } else if (allParentProcessed(node.getInComingNodes())) {
                doProcess(set, node.getOutGoingNodes());
            }
        }
    }

    @Override // com.taobao.android.job.core.graph.DependencyAware
    public void addAsDependencyToAllInitialNodes(T t7) {
        if (size() == 0) {
            addIndependent(t7);
            return;
        }
        Iterator<Node<T, R>> it = getInitialNodes().iterator();
        while (it.hasNext()) {
            addDependency(t7, it.next().getValue());
        }
    }

    @Override // com.taobao.android.job.core.graph.DependencyAware
    public void addAsDependentOnAllLeafNodes(T t7) {
        if (size() == 0) {
            addIndependent(t7);
            return;
        }
        Iterator<Node<T, R>> it = getLeafNodes().iterator();
        while (it.hasNext()) {
            addDependency(it.next().getValue(), t7);
        }
    }

    @Override // com.taobao.android.job.core.graph.DependencyAware
    public void addDependency(T t7, T t12) {
        addEdges(addOrGet(t7), addOrGet(t12));
    }

    @Override // com.taobao.android.job.core.graph.DependencyAware
    public void addIndependent(T t7) {
        addOrGet(t7);
    }

    @Override // com.taobao.android.job.core.graph.DependencyGraph
    public Collection<Node<T, R>> allNodes() {
        return new ArrayList(this.nodes.values());
    }

    @Override // com.taobao.android.job.core.graph.DependencyGraph
    public Node<T, R> get(T t7) {
        return this.nodes.get(t7);
    }

    @Override // com.taobao.android.job.core.graph.DependencyGraph
    public Set<Node<T, R>> getInitialNodes() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Map.Entry<T, Node<T, R>>> it = this.nodes.entrySet().iterator();
        while (it.hasNext()) {
            Node<T, R> value = it.next().getValue();
            if (value.getInComingNodes().isEmpty()) {
                linkedHashSet.add(value);
            }
        }
        return linkedHashSet;
    }

    @Override // com.taobao.android.job.core.graph.DependencyGraph
    public Set<Node<T, R>> getLeafNodes() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Map.Entry<T, Node<T, R>>> it = this.nodes.entrySet().iterator();
        while (it.hasNext()) {
            Node<T, R> value = it.next().getValue();
            if (value.getOutGoingNodes().isEmpty()) {
                linkedHashSet.add(value);
            }
        }
        return linkedHashSet;
    }

    @Override // com.taobao.android.job.core.graph.DependencyGraph
    public Set<Node<T, R>> getNonProcessedRootNodes() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        doProcess(linkedHashSet, getInitialNodes());
        return linkedHashSet;
    }

    @Override // com.taobao.android.job.core.graph.DependencyGraph
    public int size() {
        return this.nodes.size();
    }
}
