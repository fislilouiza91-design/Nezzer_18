package com.aliexpress.android.aesearch.srp.util.pool;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/util/pool/TaskPriority;", InitSecurityBridge.BLANK_STRING, "value", InitSecurityBridge.BLANK_STRING, "threadPriority", "(Ljava/lang/String;III)V", "getThreadPriority", "()I", "getValue", "CRITICAL", "HIGH", "NORMAL", "LOW", "BACKGROUND", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum TaskPriority {
    CRITICAL(0, 10),
    HIGH(1, 7),
    NORMAL(2, 5),
    LOW(3, 3),
    BACKGROUND(4, 1);

    private final int threadPriority;
    private final int value;

    TaskPriority(int i, int i2) {
        this.value = i;
        this.threadPriority = i2;
    }

    public final int getThreadPriority() {
        return this.threadPriority;
    }

    public final int getValue() {
        return this.value;
    }
}
