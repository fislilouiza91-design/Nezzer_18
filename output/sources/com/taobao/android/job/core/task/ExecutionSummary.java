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

    private ExecutionSummary(int i12, int i13, long j12, long j13) {
        this.total = i12;
        this.executed = i13;
        this.startTime = j12;
        this.endTime = j13;
    }

    public static ExecutionSummary create(int i12, int i13, long j12, long j13) {
        return new ExecutionSummary(i12, i13, j12, j13);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExecutionSummary{duration=");
        sb2.append(TimeHelpers.between(this.startTime, this.endTime));
        sb2.append(", total=");
        sb2.append(this.total);
        sb2.append(", executed=");
        sb2.append(this.executed);
        sb2.append(", startTime=");
        sb2.append(this.startTime);
        sb2.append(", endTime=");
        sb2.append(this.endTime);
        sb2.append(", isMainThread=");
        return c.a(sb2, this.isMainThread ? 1 : 0, '}');
    }

    public static ExecutionSummary create(long j12, long j13) {
        return new ExecutionSummary(1, 1, j12, j13);
    }
}
