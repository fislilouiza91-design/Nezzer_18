package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q0 implements zl.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;
    public final /* synthetic */ PhoneLoginInputParams b;

    public q0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, PhoneLoginInputParams phoneLoginInputParams) {
        this.a = skyLoginOrRegisterFragment;
        this.b = phoneLoginInputParams;
    }

    public static void c(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720077346")) {
            iSurgeon.surgeon$dispatch("-720077346", new Object[]{skyLoginOrRegisterFragment, loginInfo});
            return;
        }
        if (skyLoginOrRegisterFragment.isAdded()) {
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_phone_password_success", null);
            skyLoginOrRegisterFragment.T3(true);
            if (!skyLoginOrRegisterFragment.h) {
                o61.h0 h0Var = o61.h0.a;
                if (h0Var.c() && !h0Var.b()) {
                    Intent intent = new Intent((Context) skyLoginOrRegisterFragment.getActivity(), (Class<?>) SkyCreatePasskeyActivity.class);
                    intent.putExtra("create_passkey_type", "create_passkey_after_login_phone");
                    skyLoginOrRegisterFragment.startActivity(intent);
                }
            }
            m61.d dVarT3 = skyLoginOrRegisterFragment.t3();
            if (dVarT3 != null) {
                dVarT3.onPhoneAliLoginSuccess(loginInfo);
            }
        }
    }

    public static void d(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, int i, String str, PhoneLoginResult phoneLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-461071933")) {
            iSurgeon.surgeon$dispatch("-461071933", new Object[]{skyLoginOrRegisterFragment, Integer.valueOf(i), str, phoneLoginResult});
            return;
        }
        if (skyLoginOrRegisterFragment.isAdded()) {
            HashMap map = new HashMap();
            map.put("errCode", String.valueOf(i));
            if (str != null) {
                map.put("errMsg", str);
            }
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_signin_phone_password_failed", map);
            skyLoginOrRegisterFragment.T3(true);
            SkyLoginOrRegisterFragment.i3(skyLoginOrRegisterFragment, i, str, phoneLoginResult);
        }
    }

    public final void a(@Nullable LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1253292836")) {
            iSurgeon.surgeon$dispatch("-1253292836", new Object[]{this, loginInfo});
            return;
        }
        o61.i iVarS = o61.i.s();
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        FragmentActivity activity = skyLoginOrRegisterFragment.getActivity();
        PhoneLoginInputParams phoneLoginInputParams = this.b;
        iVarS.B(activity, phoneLoginInputParams.loginAccount, phoneLoginInputParams.password);
        skyLoginOrRegisterFragment.a.post(new com.alibaba.aliexpresshd.home.ui.v(skyLoginOrRegisterFragment, loginInfo, 2));
    }

    public final void b(final int i, @Nullable final String str, @Nullable final PhoneLoginResult phoneLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775608418")) {
            iSurgeon.surgeon$dispatch("1775608418", new Object[]{this, Integer.valueOf(i), str, phoneLoginResult});
        } else {
            final SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.a.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.p0
                @Override // java.lang.Runnable
                public final void run() {
                    q0.d(skyLoginOrRegisterFragment, i, str, phoneLoginResult);
                }
            });
        }
    }
}
