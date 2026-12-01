package u61;

import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.dataobjects.SMSCodeRequestData;
import com.alibaba.sky.auth.user.pojo.results.ASMSBaseResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.util.c0;
import com.taobao.accs.utl.BaseMonitor;
import java.util.HashMap;
import zl.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySMSLoginVerifyFragment a;

    public class a implements SkyBusinessFragment.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1583404109")) {
                iSurgeon.surgeon$dispatch("1583404109", new Object[]{this});
                return;
            }
            c cVar = c.this;
            if (cVar.a.getActivity() != null) {
                cVar.a.getActivity().onBackPressed();
            }
            cVar.a.H2(this.a);
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1087628433")) {
                iSurgeon.surgeon$dispatch("1087628433", new Object[]{this});
                return;
            }
            c cVar = c.this;
            if (cVar.a.getActivity() != null) {
                cVar.a.getActivity().onBackPressed();
            }
        }
    }

    public c(SkySMSLoginVerifyFragment skySMSLoginVerifyFragment) {
        this.a = skySMSLoginVerifyFragment;
    }

    public final void a(SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
        SMSCodeRequestData sMSCodeRequestData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026254987")) {
            iSurgeon.surgeon$dispatch("-1026254987", new Object[]{this, sMSLoginCodeRequestResult});
            return;
        }
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.a;
        skySMSLoginVerifyFragment.w = sMSLoginCodeRequestResult;
        if (sMSLoginCodeRequestResult != null && (sMSCodeRequestData = sMSLoginCodeRequestResult.returnObject) != null && !TextUtils.isEmpty(sMSCodeRequestData.safeTicket)) {
            skySMSLoginVerifyFragment.j = sMSLoginCodeRequestResult.returnObject.safeTicket;
            skySMSLoginVerifyFragment.l.a(true);
            c0.f("Login_DoSmsResendCode", c0.c(BaseMonitor.COUNT_POINT_RESEND, "true"));
            c0.e(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsResendCodeSuccess", new HashMap());
        }
        if (sMSLoginCodeRequestResult == null || ((ASMSBaseResult) sMSLoginCodeRequestResult).success) {
            return;
        }
        skySMSLoginVerifyFragment.q.setVisibility(0);
        skySMSLoginVerifyFragment.r.setText(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
        if (TextUtils.isEmpty(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo)) {
            skySMSLoginVerifyFragment.F2(2131890993, 1);
        } else {
            skySMSLoginVerifyFragment.E2(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
        }
        c0.f("Login_DoSmsSendCodeFailed", c0.d(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo, String.valueOf(((ASMSBaseResult) sMSLoginCodeRequestResult).code)));
        c0.e(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsResendCodeLogin_DoSmsSendCodeFailed", c0.d(((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo, String.valueOf(((ASMSBaseResult) sMSLoginCodeRequestResult).code)));
    }

    public final void b(int i, String str, SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462050392")) {
            iSurgeon.surgeon$dispatch("1462050392", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeRequestResult});
            return;
        }
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.a;
        if (i == 700005) {
            skySMSLoginVerifyFragment.K2(2131890969, 2131890970, new a(str));
        } else {
            skySMSLoginVerifyFragment.q.setVisibility(0);
            skySMSLoginVerifyFragment.r.setText(str);
            skySMSLoginVerifyFragment.F2(2131890993, 1);
        }
        c0.f("Login_DoSmsSendCodeFailed", c0.d(str, String.valueOf(i)));
        c0.e(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsResendCodeLogin_DoSmsSendCodeFailed", c0.b(str, String.valueOf(i)));
    }
}
