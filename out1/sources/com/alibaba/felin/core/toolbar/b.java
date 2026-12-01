package com.alibaba.felin.core.toolbar;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FakeActionBar f10304a;

    public b(FakeActionBar fakeActionBar) {
        this.f10304a = fakeActionBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FakeActionBar fakeActionBar = this.f10304a;
        if (fakeActionBar.f10302f != null) {
            fakeActionBar.f10302f.a();
        }
    }
}
