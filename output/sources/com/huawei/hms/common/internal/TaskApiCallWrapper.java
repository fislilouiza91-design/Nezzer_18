package com.huawei.hms.common.internal;

import vl1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaskApiCallWrapper<TResult> extends BaseContentWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TaskApiCall<? extends AnyClient, TResult> f47017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<TResult> f47018b;

    public TaskApiCallWrapper(TaskApiCall<? extends AnyClient, TResult> taskApiCall, g<TResult> gVar) {
        super(1);
        this.f47017a = taskApiCall;
        this.f47018b = gVar;
    }

    public TaskApiCall<? extends AnyClient, TResult> getTaskApiCall() {
        return this.f47017a;
    }

    public g<TResult> getTaskCompletionSource() {
        return this.f47018b;
    }
}
