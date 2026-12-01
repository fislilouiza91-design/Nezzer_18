package com.taobao.message.msgboxtree.engine.check;

import com.taobao.message.msgboxtree.engine.Task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface TaskCheckable<T> {
    boolean check(Task<T> task);
}
