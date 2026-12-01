package com.aliexpress.sky.user.ui.newloginandregister.view;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.SkyBindPhoneVerifyCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d2 implements m61.k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment a;

    public d2(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        this.a = skyVerifyForBindFragment;
    }

    @Override // m61.k
    public final void a(SkyBindPhoneVerifyCodeResult skyBindPhoneVerifyCodeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1232450659")) {
            iSurgeon.surgeon$dispatch("1232450659", new Object[]{this, skyBindPhoneVerifyCodeResult});
            return;
        }
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyVerifyForBindFragment.getPage(), "passkey_register_bind_phone_success", null);
        if (skyVerifyForBindFragment.isAdded() && skyVerifyForBindFragment.isAlive()) {
            EventCenter.b().d(EventBean.build(EventType.build("AccountEventNew", CloseFrame.NO_UTF8)));
            FragmentActivity activity = skyVerifyForBindFragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @Override // m61.k
    public final void onFailed(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535508238")) {
            iSurgeon.surgeon$dispatch("-1535508238", new Object[]{this, str, str2});
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("errCode", str, "errMsg", str2);
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyVerifyForBindFragment.getPage(), "passkey_register_bind_phone_failed", mapA);
        skyVerifyForBindFragment.T2(str2);
    }
}
