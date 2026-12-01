package u61;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.SafeAuthLoginInfo;
import com.alibaba.sky.auth.user.pojo.results.ASMSBaseResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeVerificationResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.login.SkySMSLoginVerifyFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.h;
import com.aliexpress.sky.user.util.v;
import java.util.HashMap;
import zl.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySMSLoginVerifyFragment a;

    public d(SkySMSLoginVerifyFragment skySMSLoginVerifyFragment) {
        this.a = skySMSLoginVerifyFragment;
    }

    public final void a(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "229041083")) {
            iSurgeon.surgeon$dispatch("229041083", new Object[]{this, loginInfo});
            return;
        }
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.a;
        SkyReloginFrameFragment skyReloginFrameFragment = skySMSLoginVerifyFragment.x;
        if (skyReloginFrameFragment != null) {
            loginInfo.isAccountHavaPasskey = skySMSLoginVerifyFragment.y;
            skyReloginFrameFragment.R2(loginInfo);
        }
        c0.e(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsSignInSuccess", null);
    }

    public final void b(int i, String str, SMSLoginCodeVerificationResult sMSLoginCodeVerificationResult) {
        String str2;
        SafeAuthLoginInfo safeAuthLoginInfo;
        SafeAuthLoginInfo safeAuthLoginInfo2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976795949")) {
            iSurgeon.surgeon$dispatch("976795949", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeVerificationResult});
            return;
        }
        HashMap map = new HashMap();
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = this.a;
        if (sMSLoginCodeVerificationResult != null) {
            str2 = ((ASMSBaseResult) sMSLoginCodeVerificationResult).codeInfo;
            map.put("errCode", String.valueOf(((ASMSBaseResult) sMSLoginCodeVerificationResult).code));
            map.put("codeInfo", ((ASMSBaseResult) sMSLoginCodeVerificationResult).codeInfo);
        } else {
            skySMSLoginVerifyFragment.q.setVisibility(0);
            skySMSLoginVerifyFragment.r.setText(str);
            str2 = "";
        }
        c0.e(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsSignInFailed", map);
        String str3 = null;
        if (i == 110) {
            if (sMSLoginCodeVerificationResult != null && (safeAuthLoginInfo = sMSLoginCodeVerificationResult.returnObject) != null) {
                str3 = safeAuthLoginInfo.stolenReopenLink;
            }
            h.f(skySMSLoginVerifyFragment.getActivity(), str3);
            return;
        }
        if (i == 111 || i == 113) {
            if (sMSLoginCodeVerificationResult != null && (safeAuthLoginInfo2 = sMSLoginCodeVerificationResult.returnObject) != null) {
                str3 = safeAuthLoginInfo2.rubbishReopenLink;
            }
            h.f(skySMSLoginVerifyFragment.getActivity(), str3);
            return;
        }
        if (i != 60002) {
            skySMSLoginVerifyFragment.E2(str2);
        } else {
            if (skySMSLoginVerifyFragment.getActivity() == null || skySMSLoginVerifyFragment.getActivity().getSupportFragmentManager() == null) {
                return;
            }
            v.b(skySMSLoginVerifyFragment.getActivity().getSupportFragmentManager());
        }
    }
}
