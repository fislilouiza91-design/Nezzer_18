package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v0 implements w61.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public static final class a implements m61.f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ SkyLoginOrRegisterFragment a;

        public a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
            this.a = skyLoginOrRegisterFragment;
        }

        @Override // m61.f
        public final void a(@NotNull PasskeyChallengeResult passkeyChallengeResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1540723070")) {
                iSurgeon.surgeon$dispatch("1540723070", new Object[]{this, passkeyChallengeResult});
                return;
            }
            kotlin.jvm.internal.i.f(passkeyChallengeResult, "result");
            o61.i iVarS = o61.i.s();
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            iVarS.o(skyLoginOrRegisterFragment.getActivity(), skyLoginOrRegisterFragment.getActivity(), passkeyChallengeResult, skyLoginOrRegisterFragment.t3());
        }

        @Override // m61.f
        public final void onFailed(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2016628684")) {
                iSurgeon.surgeon$dispatch("2016628684", new Object[]{this, str, str2});
                return;
            }
            kotlin.jvm.internal.i.f(str, "errCode");
            kotlin.jvm.internal.i.f(str2, "errMsg");
            if (com.alibaba.sky.util.a.a.a()) {
                ToastUtil.g(com.aidc.immortal.a.a, str2, ToastUtil.ToastType.INFO);
            }
        }
    }

    public v0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    @Override // w61.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1512034460")) {
            iSurgeon.surgeon$dispatch("-1512034460", new Object[]{this});
        } else {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.d4("PhoneSMSLogin", skyLoginOrRegisterFragment.k);
        }
    }

    @Override // w61.a
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840072458")) {
            iSurgeon.surgeon$dispatch("-840072458", new Object[]{this});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        y61.c cVar = skyLoginOrRegisterFragment.t;
        if (cVar != null) {
            cVar.m(skyLoginOrRegisterFragment.o, skyLoginOrRegisterFragment.k);
        }
    }

    @Override // w61.a
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461867951")) {
            iSurgeon.surgeon$dispatch("-461867951", new Object[]{this});
        } else {
            o61.g0.a.b0("webauthn.get", null, new a(this.a));
        }
    }
}
