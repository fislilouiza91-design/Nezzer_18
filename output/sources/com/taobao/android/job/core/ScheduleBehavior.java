package com.taobao.android.job.core;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ScheduleBehavior {
    public static final int IMMEDIATE_NON_TERMINATING = 1;
    public static final int SCHEDULED_ON_CONDITION = 3;
    public static final int SCHEDULED_WHEN_IDLE = 2;
    public static final int TERMINATING = 0;
}
