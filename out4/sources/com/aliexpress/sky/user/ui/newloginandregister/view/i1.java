package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.content.Intent;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import com.aliexpress.sky.user.ui.SkySetPasswordActivity;
import com.taobao.dp.http.ResCode;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhoneRegisterInputParams a;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment b;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ LoginInfo a;

        public a(LoginInfo loginInfo) {
            this.a = loginInfo;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2108264148")) {
                iSurgeon.surgeon$dispatch("2108264148", new Object[]{this});
                return;
            }
            i1 i1Var = i1.this;
            if (i1Var.b.isAdded()) {
                SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = i1Var.b;
                com.aliexpress.sky.user.util.c0.e(skyPhoneVerifyFrameFragment.getPage(), "AEMember_register_phone_success", null);
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", ResCode.URL_REQUEST_SVS_ERROR), this.a));
                AEApp aEApp = com.aidc.immortal.a.a;
                if (aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getInt("SKY_PASSWORD_MOVE_TO_END", 0) == 1) {
                    o61.h0 h0Var = o61.h0.a;
                    if (!h0Var.c() || h0Var.b()) {
                        Intent intent = new Intent((Context) skyPhoneVerifyFrameFragment.getActivity(), (Class<?>) SkySetPasswordActivity.class);
                        intent.putExtra("setPasswordPageParams", "phone");
                        intent.putExtra("account", i1Var.a.cellphone);
                        skyPhoneVerifyFrameFragment.startActivity(intent);
                    } else {
                        Intent intent2 = new Intent((Context) skyPhoneVerifyFrameFragment.getActivity(), (Class<?>) SkyCreatePasskeyActivity.class);
                        intent2.putExtra("create_passkey_type", "create_passkey_after_register_phone");
                        skyPhoneVerifyFrameFragment.startActivity(intent2);
                    }
                }
                if (skyPhoneVerifyFrameFragment.getActivity() != null) {
                    skyPhoneVerifyFrameFragment.getActivity().finish();
                }
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;

        public b(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "300809685")) {
                iSurgeon.surgeon$dispatch("300809685", new Object[]{this});
                return;
            }
            i1 i1Var = i1.this;
            if (i1Var.b.isAdded()) {
                HashMap map = new HashMap();
                map.put("errCode", String.valueOf(this.a));
                String str = this.b;
                map.put("errMsg", str);
                com.aliexpress.sky.user.util.c0.e(i1Var.b.getPage(), "AEMember_register_phone_failed", map);
                i1Var.b.Z2(str);
            }
        }
    }

    public i1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment, PhoneRegisterInputParams phoneRegisterInputParams) {
        this.b = skyPhoneVerifyFrameFragment;
        this.a = phoneRegisterInputParams;
    }

    public final void a(int i, String str, PhoneRegisterResult phoneRegisterResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212897388")) {
            iSurgeon.surgeon$dispatch("-1212897388", new Object[]{this, Integer.valueOf(i), str, phoneRegisterResult});
        } else {
            this.b.a.post(new b(i, str));
        }
    }

    public final void b(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328213640")) {
            iSurgeon.surgeon$dispatch("1328213640", new Object[]{this, loginInfo});
        } else {
            this.b.a.post(new a(loginInfo));
        }
    }
}
