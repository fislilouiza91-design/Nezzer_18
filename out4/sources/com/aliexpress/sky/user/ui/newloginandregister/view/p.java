package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public p(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678784935")) {
            iSurgeon.surgeon$dispatch("-1678784935", new Object[]{this, view});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        if (skyEmailVerifyFrameFragmentV2.getActivity() != null) {
            skyEmailVerifyFrameFragmentV2.getActivity().onBackPressed();
        }
    }
}
