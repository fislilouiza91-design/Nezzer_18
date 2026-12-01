package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e1 implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPhoneVerifyFrameFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1090816367")) {
                iSurgeon.surgeon$dispatch("-1090816367", new Object[]{this});
                return;
            }
            EventCenter.b().d(EventBean.build(EventType.build("BindPhoneEvent", CloseFrame.NO_UTF8), (Object) null));
            e1 e1Var = e1.this;
            if (e1Var.a.isAdded() && e1Var.a.isAlive() && e1Var.a.getHostActivity() != null) {
                e1Var.a.getHostActivity().finish();
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1396696466")) {
                iSurgeon.surgeon$dispatch("1396696466", new Object[]{this});
                return;
            }
            EventCenter.b().d(EventBean.build(EventType.build("BindPhoneEvent", CloseFrame.NO_UTF8), (Object) null));
            e1 e1Var = e1.this;
            if (e1Var.a.isAdded() && e1Var.a.isAlive() && e1Var.a.getHostActivity() != null) {
                e1Var.a.getHostActivity().finish();
            }
        }
    }

    public e1(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        this.a = skyPhoneVerifyFrameFragment;
    }

    public final Object run(d61.f.b bVar) {
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "64362987")) {
            return iSurgeon.surgeon$dispatch("64362987", new Object[]{this, bVar});
        }
        bm.q0 q0Var = new bm.q0();
        q0Var.b("app_sns_register");
        try {
            JSONObject jSONObject = (JSONObject) q0Var.request();
            if (jSONObject != null && "true".equals(jSONObject.getString("data"))) {
                HashMap map = new HashMap();
                map.put("Type", "sns_register");
                com.aliexpress.sky.user.util.c0.o("Login_Phone_SMS_Bind", "auth_success", map);
            }
            skyPhoneVerifyFrameFragment.a.post(new a());
            return null;
        } catch (GdmBaseException e) {
            dm.j.a("doAuthorize", e);
            skyPhoneVerifyFrameFragment.a.post(new b());
            return null;
        }
    }
}
