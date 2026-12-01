package com.taobao.android.job.core.graph;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TraverserAction<T, R> {
    void onNewLevel(int i12);

    void onNewPath(int i12);

    void onNode(Node<T, R> node);
}
