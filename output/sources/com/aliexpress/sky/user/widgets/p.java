package com.aliexpress.sky.user.widgets;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SkyFakeActionBar f40341a;

    public p(SkyFakeActionBar skyFakeActionBar) {
        this.f40341a = skyFakeActionBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770261882")) {
            iSurgeon.surgeon$dispatch("770261882", new Object[]{this, view});
        } else {
            SkyFakeActionBar.access$100(this.f40341a);
        }
    }
}
