package com.taobao.android.job.core.graph;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface DependencyAware<T> {
    void addAsDependencyToAllInitialNodes(T t7);

    void addAsDependentOnAllLeafNodes(T t7);

    void addDependency(T t7, T t12);

    void addIndependent(T t7);
}
