package com.alibaba.felin.optional.fab;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatingActionMenu f12799a;

    public b(FloatingActionMenu floatingActionMenu) {
        this.f12799a = floatingActionMenu;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FloatingActionMenu floatingActionMenu = this.f12799a;
        floatingActionMenu.toggle(floatingActionMenu.L);
    }
}
