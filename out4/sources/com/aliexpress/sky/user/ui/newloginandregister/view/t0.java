package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;
    public final /* synthetic */ ForgetPasswordV2Fragment b;

    public t0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, ForgetPasswordV2Fragment forgetPasswordV2Fragment) {
        this.a = skyLoginOrRegisterFragment;
        this.b = forgetPasswordV2Fragment;
    }

    public final void a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-429229492")) {
            iSurgeon.surgeon$dispatch("-429229492", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "url");
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyLoginOrRegisterFragment.getPage(), "find_account_clk", null);
        ForgetPasswordV2Fragment forgetPasswordV2Fragment = this.b;
        forgetPasswordV2Fragment.O2(null);
        forgetPasswordV2Fragment.dismissAllowingStateLoss();
        com.aliexpress.sky.user.util.d0.e(skyLoginOrRegisterFragment.getActivity(), str);
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565335814")) {
            iSurgeon.surgeon$dispatch("1565335814", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "url");
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyLoginOrRegisterFragment.getPage(), "reset_password_clk", null);
        ForgetPasswordV2Fragment forgetPasswordV2Fragment = this.b;
        forgetPasswordV2Fragment.O2(null);
        forgetPasswordV2Fragment.dismissAllowingStateLoss();
        com.aliexpress.sky.user.util.d0.e(skyLoginOrRegisterFragment.getActivity(), str);
    }
}
