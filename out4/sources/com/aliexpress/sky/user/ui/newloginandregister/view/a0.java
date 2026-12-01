package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 implements zl.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public a0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public final void a(int i, @Nullable String str, @Nullable VerificationCodeInfo verificationCodeInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359000877")) {
            iSurgeon.surgeon$dispatch("-359000877", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
        } else {
            SkyLoginOrRegisterFragment.h3(this.a, Integer.valueOf(i), str, true);
        }
    }

    public final void b(@NotNull LoginInfo loginInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069373265")) {
            iSurgeon.surgeon$dispatch("1069373265", new Object[]{this, loginInfo, serializable});
        } else {
            kotlin.jvm.internal.i.f(loginInfo, "loginInfo");
            SkyLoginOrRegisterFragment.k3(this.a, loginInfo, true);
        }
    }
}
