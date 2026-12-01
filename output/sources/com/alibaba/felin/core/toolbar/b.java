package com.alibaba.felin.core.toolbar;

import android.view.View;
import com.aliexpress.module.picview.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FakeActionBar f12413a;

    public b(FakeActionBar fakeActionBar) {
        this.f12413a = fakeActionBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FakeActionBar fakeActionBar = this.f12413a;
        if (fakeActionBar.f12411f != null) {
            ((h) fakeActionBar.f12411f).a();
        }
    }
}
