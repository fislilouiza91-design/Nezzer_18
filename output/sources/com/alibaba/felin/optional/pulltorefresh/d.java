package com.alibaba.felin.optional.pulltorefresh;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements PullToRefreshBase.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PullToRefreshBase f13034a;

    public d(PullToRefreshBase pullToRefreshBase) {
        this.f13034a = pullToRefreshBase;
    }

    @Override // com.alibaba.felin.optional.pulltorefresh.PullToRefreshBase.h
    public final void a() {
        this.f13034a.c(0, 200L, 225L, null);
    }
}
