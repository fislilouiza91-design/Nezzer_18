package com.taobao.android.job.core.task;

import android.taobao.windvane.webview.c;
import androidx.annotation.NonNull;
import com.taobao.android.job.core.helper.TimeHelpers;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ExecutionSummary {
    public final long endTime;
    public final int executed;
    public boolean isMainThread = false;
    public final long startTime;
    public final int total;

    private ExecutionSummary(int i, int i2, long j, long j2) {
        this.total = i;
        this.executed = i2;
        this.startTime = j;
        this.endTime = j2;
    }

    public static ExecutionSummary create(int i, int i2, long j, long j2) {
        return new ExecutionSummary(i, i2, j, j2);
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ExecutionSummary{duration=");
        sb.append(TimeHelpers.between(this.startTime, this.endTime));
        sb.append(", total=");
        sb.append(this.total);
        sb.append(", executed=");
        sb.append(this.executed);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", isMainThread=");
        return c.a(sb, this.isMainThread ? 1 : 0, '}');
    }

    public static ExecutionSummary create(long j, long j2) {
        return new ExecutionSummary(1, 1, j, j2);
    }
}
