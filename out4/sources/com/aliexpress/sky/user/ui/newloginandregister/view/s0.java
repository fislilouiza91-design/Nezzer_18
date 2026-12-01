package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.content.Intent;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.io.Serializable;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class s0 implements zl.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public s0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, String str, String str2) {
        this.a = skyLoginOrRegisterFragment;
        this.b = str;
        this.c = str2;
    }

    public static void c(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, int i, String str, VerificationCodeInfo verificationCodeInfo, Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730166028")) {
            iSurgeon.surgeon$dispatch("1730166028", new Object[]{skyLoginOrRegisterFragment, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            return;
        }
        if (skyLoginOrRegisterFragment.isAdded()) {
            HashMap map = new HashMap();
            map.put("errCode", String.valueOf(i));
            if (str != null) {
                map.put("errMsg", str);
            }
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_email_failed", map);
            skyLoginOrRegisterFragment.T3(true);
            SkyLoginOrRegisterFragment.f3(skyLoginOrRegisterFragment, i, str, verificationCodeInfo, serializable);
        }
    }

    public static void d(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3213087")) {
            iSurgeon.surgeon$dispatch("3213087", new Object[]{skyLoginOrRegisterFragment, loginInfo});
            return;
        }
        if (skyLoginOrRegisterFragment.isAdded()) {
            skyLoginOrRegisterFragment.T3(true);
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_email_success", null);
            if (!skyLoginOrRegisterFragment.h) {
                o61.h0 h0Var = o61.h0.a;
                if (h0Var.c() && !h0Var.b()) {
                    Intent intent = new Intent((Context) skyLoginOrRegisterFragment.getActivity(), (Class<?>) SkyCreatePasskeyActivity.class);
                    intent.putExtra("create_passkey_type", "create_passkey_after_login_email");
                    skyLoginOrRegisterFragment.startActivity(intent);
                }
            }
            m61.d dVarT3 = skyLoginOrRegisterFragment.t3();
            if (dVarT3 != null) {
                dVarT3.onEmailAliLoginSuccess(loginInfo);
            }
        }
    }

    public final void a(final int i, @Nullable final String str, @Nullable final VerificationCodeInfo verificationCodeInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438419891")) {
            iSurgeon.surgeon$dispatch("-438419891", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            return;
        }
        final SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        final Serializable serializable2 = serializable;
        skyLoginOrRegisterFragment.a.post(new Runnable(i, str, verificationCodeInfo, serializable2) { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.r0
            public final /* synthetic */ int b;
            public final /* synthetic */ String c;
            public final /* synthetic */ VerificationCodeInfo d;
            public final /* synthetic */ Serializable e;

            {
                this.e = serializable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                s0.c(this.a, this.b, this.c, this.d, this.e);
            }
        });
    }

    public final void b(@Nullable LoginInfo loginInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1914266729")) {
            iSurgeon.surgeon$dispatch("-1914266729", new Object[]{this, loginInfo, serializable});
            return;
        }
        o61.i iVarS = o61.i.s();
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        iVarS.B(skyLoginOrRegisterFragment.getActivity(), this.b, this.c);
        skyLoginOrRegisterFragment.a.post(new com.aliexpress.adc.sre.white.i(1, loginInfo, skyLoginOrRegisterFragment));
    }
}
