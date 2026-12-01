package com.alibaba.felin.core.toolbar;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FakeActionBar f10305a;

    public c(FakeActionBar fakeActionBar) {
        this.f10305a = fakeActionBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FakeActionBar.access$200(this.f10305a);
    }
}
