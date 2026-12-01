package com.alibaba.felin.core.toolbar;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FakeActionBar f12412a;

    public a(FakeActionBar fakeActionBar) {
        this.f12412a = fakeActionBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FakeActionBar fakeActionBar = this.f12412a;
        if (fakeActionBar.f12410e != null) {
            fakeActionBar.f12410e.a();
        } else if (fakeActionBar.getContext() instanceof Activity) {
            ((Activity) fakeActionBar.getContext()).onBackPressed();
        }
    }
}
