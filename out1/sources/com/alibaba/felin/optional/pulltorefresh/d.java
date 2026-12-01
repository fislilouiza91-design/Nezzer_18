package com.alibaba.felin.optional.pulltorefresh;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements PullToRefreshBase.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PullToRefreshBase f10925a;

    public d(PullToRefreshBase pullToRefreshBase) {
        this.f10925a = pullToRefreshBase;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase.h
    public final void a() {
        this.f10925a.c(0, 200L, 225L, null);
    }
}
