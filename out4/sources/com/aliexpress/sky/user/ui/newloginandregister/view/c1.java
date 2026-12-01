package com.aliexpress.sky.user.ui.newloginandregister.view;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PasskeyChallengeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c1 implements m61.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ o61.i a;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment b;

    public class a implements m61.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // m61.d
        public final void autoGetPhoneNumber(n61.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2054181132")) {
                iSurgeon.surgeon$dispatch("-2054181132", new Object[]{this, aVar});
            }
        }

        @Override // m61.d
        public final void onEmailAliLoginSuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1509455436")) {
                iSurgeon.surgeon$dispatch("1509455436", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onLoginRegisterCloseBtnClick() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1076623975")) {
                iSurgeon.surgeon$dispatch("-1076623975", new Object[]{this});
            }
        }

        @Override // m61.d
        public final void onLoginRegisterFragmentSnsLoginSuccess(@NonNull SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1098233072")) {
                iSurgeon.surgeon$dispatch("-1098233072", new Object[]{this, snsLoginInfo});
            }
        }

        @Override // m61.d
        public final void onPasskeyLoginSuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1599567864")) {
                iSurgeon.surgeon$dispatch("-1599567864", new Object[]{this, loginInfo});
                return;
            }
            c1 c1Var = c1.this;
            if (c1Var.b.isAlive() || c1Var.b.isAdded()) {
                c1Var.b.B.setEnabled(true);
                FragmentActivity activity = c1Var.b.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }

        @Override // m61.d
        public final void onPhoneAliLoginSuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1462210846")) {
                iSurgeon.surgeon$dispatch("1462210846", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onPhoneRegisterSuccess(LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1526250326")) {
                iSurgeon.surgeon$dispatch("1526250326", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onRegisterEmailFragmentRegisterSuccess(LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-491480175")) {
                iSurgeon.surgeon$dispatch("-491480175", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onSmsLoginVerifySuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "744603350")) {
                iSurgeon.surgeon$dispatch("744603350", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onSmsRadioClicked(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-478535648")) {
                iSurgeon.surgeon$dispatch("-478535648", new Object[]{this, Boolean.valueOf(z)});
            }
        }
    }

    public c1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment, o61.i iVar) {
        this.b = skyPhoneVerifyFrameFragment;
        this.a = iVar;
    }

    @Override // m61.f
    public final void a(PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2044403591")) {
            iSurgeon.surgeon$dispatch("2044403591", new Object[]{this, passkeyChallengeResult});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.b;
        if (skyPhoneVerifyFrameFragment.isAlive() || skyPhoneVerifyFrameFragment.isAdded()) {
            this.a.o(skyPhoneVerifyFrameFragment.getActivity(), skyPhoneVerifyFrameFragment.getActivity(), passkeyChallengeResult, new a());
        }
    }

    @Override // m61.f
    public final void onFailed(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975928405")) {
            iSurgeon.surgeon$dispatch("975928405", new Object[]{this, str, str2});
            return;
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.b;
        if (skyPhoneVerifyFrameFragment.isAlive() && skyPhoneVerifyFrameFragment.isAdded()) {
            if (!"9999".equals(str)) {
                ToastUtil.g(com.aidc.immortal.a.a, str2, ToastUtil.ToastType.INFO);
            } else {
                AEApp aEApp = com.aidc.immortal.a.a;
                ToastUtil.g(aEApp, aEApp.getString(2131891144), ToastUtil.ToastType.INFO);
            }
        }
    }
}
