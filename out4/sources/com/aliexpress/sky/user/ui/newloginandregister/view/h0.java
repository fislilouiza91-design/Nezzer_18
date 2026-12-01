package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 implements zl.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public h0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public final void a(@Nullable LoginInfo loginInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147595007")) {
            iSurgeon.surgeon$dispatch("-147595007", new Object[]{this, loginInfo, serializable});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        if (skyLoginOrRegisterFragment.isAdded()) {
            if (skyLoginOrRegisterFragment.i) {
                RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
                if (relativeLayout != null) {
                    relativeLayout.setBackgroundResource(2131234149);
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout2 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234173);
            }
        }
    }

    public final void b(int i, @Nullable String str, @Nullable VerificationCodeInfo verificationCodeInfo, @Nullable Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921898205")) {
            iSurgeon.surgeon$dispatch("-1921898205", new Object[]{this, Integer.valueOf(i), str, verificationCodeInfo, serializable});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        if (skyLoginOrRegisterFragment.isAdded()) {
            SkyLoginOrRegisterFragment.g3(skyLoginOrRegisterFragment, Integer.valueOf(i), str, verificationCodeInfo, serializable);
            ProgressBar progressBar = skyLoginOrRegisterFragment.h1;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
            if (relativeLayout != null) {
                relativeLayout.setEnabled(true);
            }
            TextView textView = skyLoginOrRegisterFragment.c1;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
        }
    }
}
