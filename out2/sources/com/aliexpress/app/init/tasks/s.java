package com.aliexpress.app.init.tasks;

import android.os.MessageQueue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class s implements MessageQueue.IdleHandler {
    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return InitSplitCompat.onExcute$lambda$1();
    }
}
