package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.content.Intent;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeVerificationResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f1 implements zl.l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public class a implements SkyBusinessFragment.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1677393417")) {
                iSurgeon.surgeon$dispatch("1677393417", new Object[]{this});
            } else {
                f1.this.a.H2(this.a);
            }
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1181617741")) {
                iSurgeon.surgeon$dispatch("1181617741", new Object[]{this});
            }
        }
    }

    public f1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    public final void a(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1559817470")) {
            iSurgeon.surgeon$dispatch("1559817470", new Object[]{this, loginInfo});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (skyPhoneVerifyFrameFragment.isAdded()) {
            com.aliexpress.sky.user.util.c0.e("Login_Phone_SMS_Login", "AEMember_signin_phone_sms_success", null);
            EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", 1005), loginInfo));
            if (skyPhoneVerifyFrameFragment.getActivity() != null) {
                skyPhoneVerifyFrameFragment.getActivity().finish();
            }
            o61.h0 h0Var = o61.h0.a;
            if (!h0Var.c() || skyPhoneVerifyFrameFragment.k.accountHavePasskey || h0Var.b()) {
                return;
            }
            Intent intent = new Intent((Context) skyPhoneVerifyFrameFragment.getActivity(), (Class<?>) SkyCreatePasskeyActivity.class);
            intent.putExtra("create_passkey_type", "create_passkey_after_login_phone");
            skyPhoneVerifyFrameFragment.startActivity(intent);
        }
    }

    public final void b(int i, String str, SMSLoginCodeVerificationResult sMSLoginCodeVerificationResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610266506")) {
            iSurgeon.surgeon$dispatch("610266506", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeVerificationResult});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (skyPhoneVerifyFrameFragment.isAdded()) {
            HashMap map = new HashMap();
            map.put("errCode", String.valueOf(i));
            map.put("errMsg", str);
            com.aliexpress.sky.user.util.c0.e("Login_Phone_SMS_Login", "AEMember_signin_phone_sms_failed", map);
            if (700005 == i || 113 == i) {
                skyPhoneVerifyFrameFragment.K2(2131890969, 2131890970, new a(str));
                return;
            }
            if (i != 60002) {
                skyPhoneVerifyFrameFragment.Z2(str);
                return;
            }
            if (skyPhoneVerifyFrameFragment.getActivity() == null || skyPhoneVerifyFrameFragment.getActivity().getSupportFragmentManager() == null) {
                return;
            }
            com.aliexpress.sky.user.util.v.b(skyPhoneVerifyFrameFragment.getActivity().getSupportFragmentManager());
            skyPhoneVerifyFrameFragment.v.setEnabled(false);
            skyPhoneVerifyFrameFragment.v.setBackgroundResource(2131234162);
            skyPhoneVerifyFrameFragment.w.setVisibility(8);
            skyPhoneVerifyFrameFragment.x.setVisibility(0);
        }
    }
}
