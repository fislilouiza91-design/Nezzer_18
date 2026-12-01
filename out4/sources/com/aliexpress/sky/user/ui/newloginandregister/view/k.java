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
public final class k implements m61.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ o61.i a;
    public final /* synthetic */ SkyEmailVerifyFrameFragmentV2 b;

    public class a implements m61.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // m61.d
        public final void autoGetPhoneNumber(n61.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-751822492")) {
                iSurgeon.surgeon$dispatch("-751822492", new Object[]{this, aVar});
            }
        }

        @Override // m61.d
        public final void onEmailAliLoginSuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1198454596")) {
                iSurgeon.surgeon$dispatch("-1198454596", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onLoginRegisterCloseBtnClick() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1220734967")) {
                iSurgeon.surgeon$dispatch("-1220734967", new Object[]{this});
            }
        }

        @Override // m61.d
        public final void onLoginRegisterFragmentSnsLoginSuccess(@NonNull SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1513908608")) {
                iSurgeon.surgeon$dispatch("1513908608", new Object[]{this, snsLoginInfo});
            }
        }

        @Override // m61.d
        public final void onPasskeyLoginSuccess(@Nullable LoginInfo loginInfo) {
            FragmentActivity activity;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1132730472")) {
                iSurgeon.surgeon$dispatch("-1132730472", new Object[]{this, loginInfo});
                return;
            }
            k kVar = k.this;
            if ((kVar.b.isAlive() || kVar.b.isAdded()) && (activity = kVar.b.getActivity()) != null) {
                activity.finish();
            }
        }

        @Override // m61.d
        public final void onPhoneAliLoginSuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1245699186")) {
                iSurgeon.surgeon$dispatch("-1245699186", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onPhoneRegisterSuccess(LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1181659706")) {
                iSurgeon.surgeon$dispatch("-1181659706", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onRegisterEmailFragmentRegisterSuccess(LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1010454017")) {
                iSurgeon.surgeon$dispatch("1010454017", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onSmsLoginVerifySuccess(@Nullable LoginInfo loginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1596229018")) {
                iSurgeon.surgeon$dispatch("-1596229018", new Object[]{this, loginInfo});
            }
        }

        @Override // m61.d
        public final void onSmsRadioClicked(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "206075536")) {
                iSurgeon.surgeon$dispatch("206075536", new Object[]{this, Boolean.valueOf(z)});
            }
        }
    }

    public k(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2, o61.i iVar) {
        this.b = skyEmailVerifyFrameFragmentV2;
        this.a = iVar;
    }

    @Override // m61.f
    public final void a(PasskeyChallengeResult passkeyChallengeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850031113")) {
            iSurgeon.surgeon$dispatch("-850031113", new Object[]{this, passkeyChallengeResult});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.b;
        if (skyEmailVerifyFrameFragmentV2.isAlive() || skyEmailVerifyFrameFragmentV2.isAdded()) {
            this.a.o(skyEmailVerifyFrameFragmentV2.getActivity(), skyEmailVerifyFrameFragmentV2.getActivity(), passkeyChallengeResult, new a());
        }
    }

    @Override // m61.f
    public final void onFailed(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1744405189")) {
            iSurgeon.surgeon$dispatch("1744405189", new Object[]{this, str, str2});
            return;
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = this.b;
        if (skyEmailVerifyFrameFragmentV2.isAlive() && skyEmailVerifyFrameFragmentV2.isAdded()) {
            if (!"9999".equals(str)) {
                ToastUtil.g(com.aidc.immortal.a.a, str2, ToastUtil.ToastType.INFO);
            } else {
                AEApp aEApp = com.aidc.immortal.a.a;
                ToastUtil.g(aEApp, aEApp.getString(2131891144), ToastUtil.ToastType.INFO);
            }
        }
    }
}
