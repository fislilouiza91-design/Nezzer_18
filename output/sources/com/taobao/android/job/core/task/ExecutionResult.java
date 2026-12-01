package com.taobao.android.job.core.task;

import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ExecutionResult<T, R> {
    private static final String EMPTY = "";
    private final T id;
    private final String message;
    private final R result;
    private int status;
    private final ExecutionSummary summary;

    public ExecutionResult(T t7, R r6, int i12, ExecutionSummary executionSummary) {
        this(t7, r6, i12, "", executionSummary);
    }

    public static <T, R> ExecutionResult<T, R> failed(T t7, R r6, String str) {
        return new ExecutionResult<>(t7, r6, 0, str, ExecutionSummary.create(-1L, -1L));
    }

    public static <T, R> ExecutionResult<T, R> success(T t7, R r6, long j12, long j13) {
        return new ExecutionResult<>(t7, r6, 2, "", ExecutionSummary.create(j12, j13));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ExecutionResult.class != obj.getClass()) {
            return false;
        }
        ExecutionResult executionResult = (ExecutionResult) obj;
        T t7 = this.id;
        if (t7 == null) {
            if (executionResult.id != null) {
                return false;
            }
        } else if (!t7.equals(executionResult.id)) {
            return false;
        }
        return true;
    }

    public T getId() {
        return this.id;
    }

    public String getMessage() {
        return this.message;
    }

    public R getResult() {
        return this.result;
    }

    public int getStatus() {
        return this.status;
    }

    public ExecutionSummary getSummary() {
        return this.summary;
    }

    public int hashCode() {
        T t7 = this.id;
        return 31 + (t7 == null ? 0 : t7.hashCode());
    }

    public boolean isFailed() {
        return this.status == 0;
    }

    public boolean isSkipped() {
        return 1 == this.status;
    }

    public boolean isSuccess() {
        return 2 == this.status;
    }

    public void skipped() {
        this.status = 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExecutionResult [id=");
        sb2.append(this.id);
        sb2.append(", result=");
        sb2.append(this.result);
        sb2.append(", status=");
        sb2.append(this.status);
        sb2.append(", message=");
        return a0.b(sb2, this.message, "]");
    }

    private ExecutionResult(T t7, R r6, int i12, String str, ExecutionSummary executionSummary) {
        this.id = t7;
        this.result = r6;
        this.status = i12;
        this.message = str;
        this.summary = executionSummary;
    }

    public void failed() {
        this.status = 0;
    }
}
