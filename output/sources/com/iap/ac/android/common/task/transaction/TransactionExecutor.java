package com.iap.ac.android.common.task.transaction;

import com.iap.ac.android.common.log.ACLog;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TransactionExecutor {
    static final String TAG = "TransactionExecutor";
    volatile Transaction mActive;
    final ArrayDeque<Transaction> mTransactions = new ArrayDeque<>();

    private void scheduleNext() {
        Transaction transaction;
        synchronized (this.mTransactions) {
            this.mActive = this.mTransactions.poll();
            transaction = this.mActive;
        }
        if (this.mActive == null) {
            ACLog.d(TAG, "TransactionExecutor.scheduleNext(mTransactions is empty)");
        } else {
            ACLog.d(TAG, "TransactionExecutor.scheduleNext()");
            transaction.run();
        }
    }

    public String addTransaction(Transaction transaction) {
        synchronized (this.mTransactions) {
            this.mTransactions.offer(transaction);
        }
        if (this.mActive == null) {
            scheduleNext();
        } else {
            ACLog.v(TAG, "TransactionExecutor.execute(a transaction is running, so don't call scheduleNext())");
        }
        return transaction.id;
    }

    public void removeTransaction(String str) {
        for (Transaction transaction : this.mTransactions) {
            if (transaction.id.equals(str)) {
                synchronized (this.mTransactions) {
                    this.mTransactions.remove(transaction);
                }
                break;
            }
        }
        if (this.mActive != null && this.mActive.id.equals(str)) {
            this.mActive = null;
        }
        if (this.mActive == null) {
            scheduleNext();
        } else {
            ACLog.v(TAG, "TransactionExecutor.execute(a transaction is running, so don't call scheduleNext())");
        }
    }

    public void shutdown() {
        this.mTransactions.clear();
    }
}
