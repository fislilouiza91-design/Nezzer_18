package com.aliexpress.sky.user.ui.fragments.relogin;

import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.util.v;
import tl.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginFrameFragment a;

    public a(SkyReloginFrameFragment skyReloginFrameFragment) {
        this.a = skyReloginFrameFragment;
    }

    public final void a(LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934181851")) {
            iSurgeon.surgeon$dispatch("-934181851", new Object[]{this, loginErrorInfo});
            return;
        }
        if (loginErrorInfo.err_code == 60002) {
            SkyReloginFrameFragment skyReloginFrameFragment = this.a;
            if (skyReloginFrameFragment.getActivity() == null || skyReloginFrameFragment.getActivity().getSupportFragmentManager() == null) {
                return;
            }
            v.b(skyReloginFrameFragment.getActivity().getSupportFragmentManager());
        }
    }

    public final void b(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062391777")) {
            iSurgeon.surgeon$dispatch("1062391777", new Object[]{this, snsLoginInfo});
            return;
        }
        SkyShellActivity skyShellActivity = this.a.i;
        if (skyShellActivity != null) {
            skyShellActivity.onLoginFragmentSnsLoginSuccess(snsLoginInfo);
        }
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "562194753")) {
            iSurgeon.surgeon$dispatch("562194753", new Object[]{this});
        }
    }
}
