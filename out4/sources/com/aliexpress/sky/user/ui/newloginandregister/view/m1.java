package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import androidx.core.content.ContextCompat;
import androidx.core.os.BuildCompat;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m1 implements xi1.e<Void> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public m1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    @Override // xi1.e
    public final void onSuccess(Void r8) {
        Void r9 = r8;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681269365")) {
            iSurgeon.surgeon$dispatch("1681269365", new Object[]{this, r9});
            return;
        }
        IntentFilter intentFilterA = androidx.appcompat.app.p.a("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        if (skyPhoneVerifyFrameFragment.getActivity() != null) {
            FragmentActivity activity = skyPhoneVerifyFrameFragment.getActivity();
            SkyPhoneVerifyFrameFragment.AnonymousClass1 anonymousClass1 = skyPhoneVerifyFrameFragment.H;
            if (BuildCompat.c()) {
                ContextCompat.g.a(activity, anonymousClass1, intentFilterA, (String) null, (Handler) null, 2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                ContextCompat.f.a(activity, anonymousClass1, intentFilterA, (String) null, (Handler) null, 2);
            } else {
                activity.registerReceiver(anonymousClass1, intentFilterA, null, null);
            }
        }
    }
}
