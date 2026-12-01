package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "746500931")) {
                iSurgeon.surgeon$dispatch("746500931", new Object[]{this});
                return;
            }
            o oVar = o.this;
            if (oVar.a.isAdded() && oVar.a.isAlive()) {
                oVar.a.r.setEnabled(true);
            }
        }
    }

    public o(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        this.a = skyEmailVerifyFrameFragmentV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "331318906")) {
            iSurgeon.surgeon$dispatch("331318906", new Object[]{this, view});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.a;
        skyEmailVerifyFrameFragmentV2.r.setEnabled(false);
        com.aliexpress.sky.user.util.c0.o("Login_Register", "LoginPasskey_Clk", null);
        skyEmailVerifyFrameFragmentV2.postDelayed(new a(), 3000L);
        SkyEmailVerifyFrameFragmentV2.O2(skyEmailVerifyFrameFragmentV2);
    }
}
