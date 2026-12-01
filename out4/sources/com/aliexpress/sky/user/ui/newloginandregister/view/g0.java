package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.sky.auth.user.pojo.PhoneVerifyCodeParams;
import com.alibaba.sky.auth.user.pojo.SaasInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.pojo.CountryItem;
import java.util.HashMap;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g0 implements zl.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;
    public final /* synthetic */ Ref.ObjectRef<CountryItem> b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public static final class a implements com.aliexpress.sky.user.util.v.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.sky.user.util.v.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1807614078")) {
                iSurgeon.surgeon$dispatch("1807614078", new Object[]{this});
            }
        }

        @Override // com.aliexpress.sky.user.util.v.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1311838402")) {
                iSurgeon.surgeon$dispatch("1311838402", new Object[]{this});
            }
        }
    }

    public g0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, Ref.ObjectRef<CountryItem> objectRef, String str, String str2, String str3) {
        this.a = skyLoginOrRegisterFragment;
        this.b = objectRef;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public static void b(int i, SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408008670")) {
            iSurgeon.surgeon$dispatch("-1408008670", new Object[]{skyLoginOrRegisterFragment, Integer.valueOf(i), str});
            return;
        }
        kotlin.jvm.internal.i.f(skyLoginOrRegisterFragment, "this$0");
        if (skyLoginOrRegisterFragment.isAdded()) {
            HashMap map = new HashMap();
            map.put("errCode", String.valueOf(i));
            if (str != null) {
                map.put("errMsg", str);
            }
            com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_phone_register_clk_failed", map);
            if (com.aliexpress.service.utils.x.c(str)) {
                str = skyLoginOrRegisterFragment.getString(2131890993);
            }
            skyLoginOrRegisterFragment.b4(str, false, true);
            skyLoginOrRegisterFragment.T3(true);
        }
    }

    public static void c(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult, Ref.ObjectRef objectRef, String str, String str2, String str3) {
        String str4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1153536192")) {
            iSurgeon.surgeon$dispatch("1153536192", new Object[]{skyLoginOrRegisterFragment, phoneRegisterParamsCheckResult, objectRef, str, str2, str3});
            return;
        }
        kotlin.jvm.internal.i.f(skyLoginOrRegisterFragment, "this$0");
        if (skyLoginOrRegisterFragment.isAdded()) {
            if (phoneRegisterParamsCheckResult.success) {
                com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_phone_register_clk_success", null);
                PhoneVerifyCodeParams phoneVerifyCodeParams = new PhoneVerifyCodeParams();
                CountryItem countryItem = (CountryItem) objectRef.element;
                phoneVerifyCodeParams.phoneCountryNum = countryItem != null ? countryItem.countryNumber : null;
                phoneVerifyCodeParams.mobileNum = str;
                phoneVerifyCodeParams.countryCode = str2;
                PhoneRegisterParamsCheckResult.ReturnData returnData = phoneRegisterParamsCheckResult.returnObject;
                if (returnData != null) {
                    str4 = returnData.safeTicket;
                    kotlin.jvm.internal.i.e(str4, "result.returnObject.safeTicket");
                } else {
                    str4 = "";
                }
                phoneVerifyCodeParams.safeTicket = str4;
                phoneVerifyCodeParams.ncToken = "";
                phoneVerifyCodeParams.ncSessionId = "";
                phoneVerifyCodeParams.ncSig = "";
                phoneVerifyCodeParams.password = str3;
                skyLoginOrRegisterFragment.A = phoneVerifyCodeParams;
                skyLoginOrRegisterFragment.d4("PhoneRegister", skyLoginOrRegisterFragment.k);
            } else {
                HashMap map = new HashMap();
                map.put("errCode", String.valueOf(phoneRegisterParamsCheckResult.code));
                String str5 = phoneRegisterParamsCheckResult.codeInfo;
                if (str5 != null) {
                    map.put("errMsg", str5);
                }
                com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_phone_register_clk_failed", map);
                String string = phoneRegisterParamsCheckResult.codeInfo;
                if (com.aliexpress.service.utils.x.c(string)) {
                    string = skyLoginOrRegisterFragment.getString(2131890993);
                }
                skyLoginOrRegisterFragment.b4(string, false, true);
                int i = phoneRegisterParamsCheckResult.code;
                if (i != 200 && i != 220 && i == 60000) {
                    com.aliexpress.sky.user.util.v.c(skyLoginOrRegisterFragment.getActivity(), SaasInfo.from(phoneRegisterParamsCheckResult.codeInfo).getErrMsg(), new a(), SaasInfo.from(phoneRegisterParamsCheckResult.codeInfo).getCountryCode(), skyLoginOrRegisterFragment.getPage());
                }
            }
            ProgressBar progressBar = skyLoginOrRegisterFragment.h1;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            TextView textView = skyLoginOrRegisterFragment.c1;
            if (textView != null) {
                textView.setVisibility(0);
            }
            RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
            if (relativeLayout != null) {
                relativeLayout.setEnabled(true);
            }
            if (skyLoginOrRegisterFragment.i) {
                RelativeLayout relativeLayout2 = skyLoginOrRegisterFragment.d1;
                if (relativeLayout2 != null) {
                    relativeLayout2.setBackgroundResource(2131234149);
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout3 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234173);
            }
        }
    }

    public final void a(@Nullable final PhoneRegisterParamsCheckResult phoneRegisterParamsCheckResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414432534")) {
            iSurgeon.surgeon$dispatch("-1414432534", new Object[]{this, phoneRegisterParamsCheckResult});
            return;
        }
        final SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        Handler handler = skyLoginOrRegisterFragment.u;
        final Ref.ObjectRef<CountryItem> objectRef = this.b;
        final String str = this.c;
        final String str2 = this.d;
        final String str3 = this.e;
        handler.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.f0
            @Override // java.lang.Runnable
            public final void run() {
                String str4 = str2;
                g0.c(skyLoginOrRegisterFragment, phoneRegisterParamsCheckResult, objectRef, str, str4, str3);
            }
        });
    }

    public final void onFailed(final int i, @Nullable final String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1244368423")) {
            iSurgeon.surgeon$dispatch("1244368423", new Object[]{this, Integer.valueOf(i), str, null});
        } else {
            final SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.u.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.e0
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = str;
                    g0.b(i, skyLoginOrRegisterFragment, str2);
                }
            });
        }
    }
}
