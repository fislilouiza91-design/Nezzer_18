package com.iap.ac.android.common.task.transaction;

import a8.a;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class Transaction implements Runnable {
    private static final AtomicInteger sCount = new AtomicInteger(0);
    final String id = a.c(sCount, new StringBuilder("Transaction_"));

    public final String getId() {
        return this.id;
    }
}
