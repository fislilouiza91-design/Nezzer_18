package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public n(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953544549")) {
            iSurgeon.surgeon$dispatch("-1953544549", new Object[]{this, view});
            return;
        }
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }
}
