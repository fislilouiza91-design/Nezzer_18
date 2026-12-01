package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b2 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment a;

    public b2(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        this.a = skyVerifyForBindFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1050075725")) {
            iSurgeon.surgeon$dispatch("1050075725", new Object[]{this, view});
        } else {
            SkyVerifyForBindFragment.O2(this.a);
        }
    }
}
