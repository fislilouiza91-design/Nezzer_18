package com.taobao.android.job.core;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SchedulePolicy {
    private int scheduleBehavior;
    public static final SchedulePolicy TERMINATING = new SchedulePolicy().terminating();
    public static final SchedulePolicy IMMEDIATE_NON_TERMINATING = new SchedulePolicy().immediateNonTerminating();

    private SchedulePolicy immediateNonTerminating() {
        this.scheduleBehavior = 1;
        return this;
    }

    private SchedulePolicy terminating() {
        this.scheduleBehavior = 0;
        return this;
    }

    public int getScheduleBehavior() {
        return this.scheduleBehavior;
    }

    public boolean isImmediateNonTerminating() {
        return 1 == this.scheduleBehavior;
    }

    public boolean isTerminating() {
        return this.scheduleBehavior == 0;
    }
}
