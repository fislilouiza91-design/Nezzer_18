package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o1 implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-234094569")) {
                iSurgeon.surgeon$dispatch("-234094569", new Object[]{this});
                return;
            }
            o1 o1Var = o1.this;
            if (o1Var.a.isAdded() && o1Var.a.isAlive()) {
                o1Var.a.B.setEnabled(true);
            }
        }
    }

    public o1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383613990")) {
            iSurgeon.surgeon$dispatch("1383613990", new Object[]{this, view});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        skyPhoneVerifyFrameFragment.B.setEnabled(false);
        com.aliexpress.sky.user.util.c0.o("Login_Register", "LoginPasskey_Clk", null);
        skyPhoneVerifyFrameFragment.postDelayed(new a(), 3000L);
        SkyPhoneVerifyFrameFragment.T2(skyPhoneVerifyFrameFragment);
    }
}
