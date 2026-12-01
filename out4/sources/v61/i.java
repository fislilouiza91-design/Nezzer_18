package v61;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneLoginResult;
import com.alibaba.sky.auth.user.pojo.SaasInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import com.aliexpress.sky.user.util.c0;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements zl.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PhoneLoginInputParams a;
    public final /* synthetic */ SkyReloginPassFragment b;

    public class a implements com.aliexpress.sky.user.util.v.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.sky.user.util.v.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-431819115")) {
                iSurgeon.surgeon$dispatch("-431819115", new Object[]{this});
            }
        }

        @Override // com.aliexpress.sky.user.util.v.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-927594791")) {
                iSurgeon.surgeon$dispatch("-927594791", new Object[]{this});
            }
        }
    }

    public i(SkyReloginPassFragment skyReloginPassFragment, PhoneLoginInputParams phoneLoginInputParams) {
        this.b = skyReloginPassFragment;
        this.a = phoneLoginInputParams;
    }

    public final void a(LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364767836")) {
            iSurgeon.surgeon$dispatch("-364767836", new Object[]{this, loginInfo});
            return;
        }
        o61.i iVarS = o61.i.s();
        SkyReloginPassFragment skyReloginPassFragment = this.b;
        FragmentActivity activity = skyReloginPassFragment.getActivity();
        PhoneLoginInputParams phoneLoginInputParams = this.a;
        iVarS.B(activity, phoneLoginInputParams.loginAccount, phoneLoginInputParams.password);
        SkyReloginPassFragment.U2(skyReloginPassFragment);
        skyReloginPassFragment.z = System.currentTimeMillis();
        String strD = a50.a.d(new StringBuilder(), skyReloginPassFragment.z - skyReloginPassFragment.y, "ms");
        HashMap map = new HashMap(4);
        map.put("apiConsumeTime", strD);
        skyReloginPassFragment.B.b("Login_DoCellPhoneLoginSuccess", map);
        map.put("loginType", "phone");
        c0.e(skyReloginPassFragment.getPage(), "AEMember_Relogin_Success", map);
        SkyReloginPassFragment.V2(skyReloginPassFragment, loginInfo, "mobile");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c4  */
    public final void b(int i, String str, PhoneLoginResult phoneLoginResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204994714")) {
            iSurgeon.surgeon$dispatch("1204994714", new Object[]{this, Integer.valueOf(i), str, phoneLoginResult});
            return;
        }
        SkyReloginPassFragment skyReloginPassFragment = this.b;
        SkyReloginPassFragment.U2(skyReloginPassFragment);
        if (phoneLoginResult != null) {
            int i2 = phoneLoginResult.code;
            if (i2 == 108) {
                aj1.j.d("UselessCodeDelete", "reloginneedVerifationCode02", null);
            } else if (i2 == 113) {
                com.aliexpress.sky.user.util.h.f(skyReloginPassFragment.getActivity(), phoneLoginResult.returnObject.rubbishReopenLink);
            } else if (i2 == 60000) {
                com.aliexpress.service.utils.l.e("ReloginPassFragment", "onLoginFailed errcode == 60000, account across saas access", new Object[0]);
                com.aliexpress.sky.user.util.v.c(skyReloginPassFragment.getActivity(), SaasInfo.from(phoneLoginResult.codeInfo).getErrMsg(), new a(), SaasInfo.from(phoneLoginResult.codeInfo).getCountryCode(), skyReloginPassFragment.getPage());
            } else if (i2 != 60002) {
                if (i2 == 700005) {
                    com.aliexpress.sky.user.util.h.e(skyReloginPassFragment.getActivity(), phoneLoginResult.codeInfo);
                } else if (i2 == 110) {
                    com.aliexpress.sky.user.util.h.f(skyReloginPassFragment.getActivity(), phoneLoginResult.returnObject.stolenReopenLink);
                } else if (i2 != 111) {
                    if (!TextUtils.isEmpty(phoneLoginResult.codeInfo)) {
                        skyReloginPassFragment.i.setErrorEnabled(true);
                        skyReloginPassFragment.i.setError(phoneLoginResult.codeInfo);
                    }
                    SkyReloginPassFragment.Y2(skyReloginPassFragment, phoneLoginResult.codeInfo);
                } else {
                    com.aliexpress.sky.user.util.h.f(skyReloginPassFragment.getActivity(), phoneLoginResult.returnObject.rubbishReopenLink);
                }
            } else if (skyReloginPassFragment.getActivity() != null && skyReloginPassFragment.getActivity().getSupportFragmentManager() != null) {
                com.aliexpress.sky.user.util.v.b(skyReloginPassFragment.getActivity().getSupportFragmentManager());
            }
        } else {
            SkyReloginPassFragment.Y2(skyReloginPassFragment, str);
        }
        skyReloginPassFragment.z = System.currentTimeMillis();
        String strD = a50.a.d(new StringBuilder(), skyReloginPassFragment.z - skyReloginPassFragment.y, "ms");
        HashMap map = new HashMap(4);
        map.put("apiConsumeTime", strD);
        map.put("errCode", String.valueOf(i));
        map.put("errMsg", str);
        skyReloginPassFragment.B.b("Login_DoCellPhoneLoginFailed", map);
        map.put("loginType", "phone");
        c0.e(skyReloginPassFragment.getPage(), "AEMember_Relogin_Failed", map);
    }
}
