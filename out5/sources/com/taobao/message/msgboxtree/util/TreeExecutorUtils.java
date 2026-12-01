package com.taobao.message.msgboxtree.util;

import androidx.appcompat.view.menu.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.engine.Task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TreeExecutorUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "TreeExecutor";

    public static String buildLogTag(Task task) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632964793")) {
            return (String) iSurgeon.surgeon$dispatch("-632964793", new Object[]{task});
        }
        return c.a(task != null ? task.getType() : 0, "TreeExecutor_");
    }
}
