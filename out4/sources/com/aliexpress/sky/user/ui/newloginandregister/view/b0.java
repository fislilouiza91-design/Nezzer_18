package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b0 implements zl.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public b0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public final void a(@NotNull LoginInfo loginInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2106459153")) {
            iSurgeon.surgeon$dispatch("2106459153", new Object[]{this, loginInfo, serializable});
            return;
        }
        kotlin.jvm.internal.i.f(loginInfo, "loginInfo");
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        if (skyLoginOrRegisterFragment.isAdded()) {
            SkyLoginOrRegisterFragment.k3(skyLoginOrRegisterFragment, loginInfo, false);
        }
    }

    public final void b(int i, @Nullable String str, @Nullable VerificationCodeInfo verificationCodeInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013342189")) {
            iSurgeon.surgeon$dispatch("-1013342189", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        if (skyLoginOrRegisterFragment.isAdded()) {
            SkyLoginOrRegisterFragment.h3(skyLoginOrRegisterFragment, Integer.valueOf(i), str, false);
        }
    }
}
