package com.aliexpress.sky.user.widgets;

import android.app.Activity;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyFakeActionBar a;

    public o(SkyFakeActionBar skyFakeActionBar) {
        this.a = skyFakeActionBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514601573")) {
            iSurgeon.surgeon$dispatch("-1514601573", new Object[]{this, view});
            return;
        }
        SkyFakeActionBar skyFakeActionBar = this.a;
        if (skyFakeActionBar.e != null) {
            skyFakeActionBar.e.a();
        } else if (skyFakeActionBar.getContext() instanceof Activity) {
            ((Activity) skyFakeActionBar.getContext()).onBackPressed();
        }
    }
}
