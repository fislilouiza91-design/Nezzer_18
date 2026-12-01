package com.aliexpress.sky.user.ui.newloginandregister.view;

import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c2 implements m61.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyVerifyForBindFragment a;

    public class a implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "557324478")) {
                return iSurgeon.surgeon$dispatch("557324478", new Object[]{this, bVar});
            }
            ql.a.e().r(com.aidc.immortal.a.a, c2.this.a.i.account);
            return null;
        }
    }

    public c2(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        this.a = skyVerifyForBindFragment;
    }

    @Override // m61.j
    public final void onFailed(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1294968109")) {
            iSurgeon.surgeon$dispatch("-1294968109", new Object[]{this, str, str2});
            return;
        }
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("errCode", str, "errMsg", str2);
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyVerifyForBindFragment.getPage(), "passkey_register_bind_email_failed", mapA);
        skyVerifyForBindFragment.T2(str2);
    }

    @Override // m61.j
    public final void onSuccess(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-261188779")) {
            iSurgeon.surgeon$dispatch("-261188779", new Object[]{this, str});
            return;
        }
        SkyVerifyForBindFragment skyVerifyForBindFragment = this.a;
        com.aliexpress.sky.user.util.c0.o(skyVerifyForBindFragment.getPage(), "passkey_register_bind_email_success", null);
        if (skyVerifyForBindFragment.isAdded() && skyVerifyForBindFragment.isAlive()) {
            EventCenter.b().d(EventBean.build(EventType.build("AccountEventNew", CloseFrame.TOOBIG)));
            FragmentActivity activity = skyVerifyForBindFragment.getActivity();
            d61.e.b().b(new a());
            if (activity != null) {
                activity.finish();
            }
        }
    }
}
