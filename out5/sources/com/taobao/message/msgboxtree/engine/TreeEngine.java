package com.taobao.message.msgboxtree.engine;

import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.core.Scheduler;
import com.taobao.message.msgboxtree.tree.Tree;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface TreeEngine extends TreeExecutor, ChainConfigSupport {
    <T> void execute(Task task, TaskObserver<T> taskObserver, Scheduler scheduler, CallContext callContext);

    Tree getTree();
}
