package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public r(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1404025321")) {
            iSurgeon.surgeon$dispatch("-1404025321", new Object[]{this, view});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        com.aliexpress.sky.user.util.c0.n(skyEmailVerifyFrameFragmentV2.getPage(), "AEMember_register_email_modifyemail_clk", ke.i.j(skyEmailVerifyFrameFragmentV2, skyEmailVerifyFrameFragmentV2.getSPM_B(), "modifyemail", ""), null);
        FragmentActivity activity = skyEmailVerifyFrameFragmentV2.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
