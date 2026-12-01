package com.taobao.android.job.core.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class Task<T, R> {
    private T id;
    private boolean considerExecutionError = true;
    private boolean shouldRunImmediately = false;

    public abstract R execute();

    public T getId() {
        return this.id;
    }

    public boolean intercept(ExecutionResults<T, R> executionResults) {
        return true;
    }

    public void setConsiderExecutionError(boolean z12) {
        this.considerExecutionError = z12;
    }

    public void setId(T t7) {
        this.id = t7;
    }

    public boolean shouldConsiderExecutionError() {
        return this.considerExecutionError;
    }

    public void shouldRunImmediately(boolean z12) {
        this.shouldRunImmediately = z12;
    }

    public boolean shouldRunImmediately() {
        return this.shouldRunImmediately;
    }
}
