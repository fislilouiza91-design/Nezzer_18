package com.taobao.android.job.core.graph;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface DependencyGraph<T, R> extends DependencyAware<T> {
    Collection<Node<T, R>> allNodes();

    Node<T, R> get(T t7);

    Set<Node<T, R>> getInitialNodes();

    Set<Node<T, R>> getLeafNodes();

    Set<Node<T, R>> getNonProcessedRootNodes();

    int size();
}
