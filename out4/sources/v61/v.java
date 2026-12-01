package v61;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.sky.auth.user.pojo.dataobjects.SMSCodeRequestData;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.ASMSBaseResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginSMSCodeReqFragment;
import com.aliexpress.sky.user.util.c0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class v implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginSMSCodeReqFragment a;

    public class a implements zl.k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: v61.v$a$a, reason: collision with other inner class name */
        public class C0134a implements SkyBusinessFragment.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ String a;

            public C0134a(String str) {
                this.a = str;
            }

            @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
            public final void a() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "30814885")) {
                    iSurgeon.surgeon$dispatch("30814885", new Object[]{this});
                } else {
                    v.this.a.H2(this.a);
                }
            }

            @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
            public final void b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-464960791")) {
                    iSurgeon.surgeon$dispatch("-464960791", new Object[]{this});
                }
            }
        }

        public a(String str) {
            this.a = str;
        }

        public final void a(SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1786458595")) {
                iSurgeon.surgeon$dispatch("-1786458595", new Object[]{this, sMSLoginCodeRequestResult});
                return;
            }
            SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment = v.this.a;
            skyReloginSMSCodeReqFragment.l.setEnabled(true);
            skyReloginSMSCodeReqFragment.m.setVisibility(8);
            skyReloginSMSCodeReqFragment.v = sMSLoginCodeRequestResult;
            if (sMSLoginCodeRequestResult == null) {
                skyReloginSMSCodeReqFragment.E2(skyReloginSMSCodeReqFragment.getString(2131890993));
                c0.f("Login_DoSmsSendCodeFailed", null);
                c0.e(skyReloginSMSCodeReqFragment.getPage(), "AEMember_Relogin_SMS_Send_Code_Success", null);
                return;
            }
            boolean z = ((ASMSBaseResult) sMSLoginCodeRequestResult).success;
            String str = this.a;
            if (z) {
                SMSCodeVerificationParam sMSCodeVerificationParam = new SMSCodeVerificationParam();
                sMSCodeVerificationParam.countryNum = skyReloginSMSCodeReqFragment.t.countryNum;
                sMSCodeVerificationParam.cellphone = str;
                SMSCodeRequestData sMSCodeRequestData = sMSLoginCodeRequestResult.returnObject;
                sMSCodeVerificationParam.safeTicket = sMSCodeRequestData != null ? sMSCodeRequestData.safeTicket : "";
                c0.f("Login_DoSmsSendCodeSuccess", null);
                c0.e(skyReloginSMSCodeReqFragment.getPage(), "AEMember_Relogin_SMS_Send_Code_Success", new HashMap());
                SkyReloginFrameFragment skyReloginFrameFragment = skyReloginSMSCodeReqFragment.w;
                if (skyReloginFrameFragment != null) {
                    skyReloginFrameFragment.Q2(sMSCodeVerificationParam);
                    return;
                }
                return;
            }
            int i = ((ASMSBaseResult) sMSLoginCodeRequestResult).code;
            if (i == 200) {
                aj1.j.d("UselessCodeDelete", "reloginUseCaptcha", null);
            } else if (i == 100) {
                SMSCodeVerificationParam sMSCodeVerificationParam2 = new SMSCodeVerificationParam();
                sMSCodeVerificationParam2.cellphone = str;
                skyReloginSMSCodeReqFragment.o.setVisibility(0);
                skyReloginSMSCodeReqFragment.x = false;
                SkyReloginSMSCodeReqFragment.O2(skyReloginSMSCodeReqFragment, sMSCodeVerificationParam2, ((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
            } else {
                skyReloginSMSCodeReqFragment.E2(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
                if (!TextUtils.isEmpty(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo)) {
                    skyReloginSMSCodeReqFragment.j.setErrorEnabled(true);
                    skyReloginSMSCodeReqFragment.j.setError(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
                }
            }
            HashMap map = new HashMap(4);
            map.put("errCode", String.valueOf(((ASMSBaseResult) sMSLoginCodeRequestResult).code));
            map.put("errMsg", ((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
            c0.f("Login_DoSmsSendCodeFailed", map);
            c0.e(skyReloginSMSCodeReqFragment.getPage(), "AEMember_Relogin_SMS_Send_Code_Success", map);
        }

        public final void b(int i, String str, SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-968623360")) {
                iSurgeon.surgeon$dispatch("-968623360", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeRequestResult});
                return;
            }
            SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment = v.this.a;
            skyReloginSMSCodeReqFragment.l.setEnabled(true);
            skyReloginSMSCodeReqFragment.m.setVisibility(8);
            HashMap map = new HashMap(4);
            map.put("errCode", String.valueOf(i));
            if (sMSLoginCodeRequestResult != null) {
                map.put("resultErrCode", String.valueOf(((ASMSBaseResult) sMSLoginCodeRequestResult).code));
            }
            c0.f("Login_DoSmsSendCodeFailed", map);
            map.put("errMsg", str);
            c0.e(skyReloginSMSCodeReqFragment.getPage(), "AEMember_Relogin_SMS_Send_Code_Failed", map);
            if (i == 700005 && x.f(str)) {
                skyReloginSMSCodeReqFragment.K2(2131890969, 2131890970, new C0134a(str));
            }
        }
    }

    public v(SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment) {
        this.a = skyReloginSMSCodeReqFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SMSCodeRequestData sMSCodeRequestData;
        SkyReloginFrameFragment skyReloginFrameFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879924908")) {
            iSurgeon.surgeon$dispatch("-879924908", new Object[]{this, view});
            return;
        }
        SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment = this.a;
        c0.m(skyReloginSMSCodeReqFragment.getPage(), "Login_Sms");
        c0.n(skyReloginSMSCodeReqFragment.getPage(), "AEMember_Relogin_SMS_Send_Code", ke.i.j(skyReloginSMSCodeReqFragment, skyReloginSMSCodeReqFragment.getSPM_B(), "sendcodeclk", ""), new HashMap());
        String string = skyReloginSMSCodeReqFragment.k.getText().toString();
        if (TextUtils.isEmpty(string) && (skyReloginFrameFragment = skyReloginSMSCodeReqFragment.w) != null) {
            skyReloginFrameFragment.S2();
            c0.f("Login_SmsInputError_PhoneIsEmpty", null);
            return;
        }
        if (skyReloginSMSCodeReqFragment.u != null) {
            skyReloginSMSCodeReqFragment.l.setEnabled(false);
            skyReloginSMSCodeReqFragment.m.setVisibility(0);
            SMSCodeRequestParam sMSCodeRequestParam = new SMSCodeRequestParam();
            if (skyReloginSMSCodeReqFragment.t != null) {
                sMSCodeRequestParam.cellphone = b.b.a(skyReloginSMSCodeReqFragment.t.countryNum, "-", string, new StringBuilder());
            } else {
                SkyReloginFrameFragment skyReloginFrameFragment2 = skyReloginSMSCodeReqFragment.w;
                if (skyReloginFrameFragment2 != null) {
                    skyReloginFrameFragment2.S2();
                    return;
                }
            }
            SMSLoginCodeRequestResult sMSLoginCodeRequestResult = skyReloginSMSCodeReqFragment.v;
            sMSCodeRequestParam.safeTicket = (sMSLoginCodeRequestResult == null || (sMSCodeRequestData = sMSLoginCodeRequestResult.returnObject) == null) ? "" : sMSCodeRequestData.safeTicket;
            sMSCodeRequestParam.ncToken = "";
            sMSCodeRequestParam.ncSessionId = "";
            sMSCodeRequestParam.ncSig = "";
            c0.f("Login_DoSmsSendCode", null);
            pl.a.h().x(skyReloginSMSCodeReqFragment.getActivity(), sMSCodeRequestParam, new a(string));
        }
    }
}
