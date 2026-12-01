package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.PhoneCheckVerificationCodeInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckInputParams;
import com.alibaba.sky.auth.user.pojo.PhoneVerifyCodeParams;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.ASMSBaseResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.agoo.control.data.RegisterDO;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import xi1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyPhoneVerifyFrameFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public TextView A;
    public TextView B;
    public LinearLayout C;
    public ImageView D;
    public TextView E;
    public LinearLayout F;
    public TextView G;
    public PhoneVerifyCodeParams j;
    public SMSCodeRequestParam k;
    public l1 o;
    public TextView p;
    public TextView q;
    public TextView r;
    public MobileNumberVerificationCodeView s;
    public TextView t;
    public TextView u;
    public RelativeLayout v;
    public ProgressBar w;
    public TextView x;
    public TextView z;
    public String h = "";
    public String i = "";
    public final String l = "";
    public final String m = "";
    public final String n = "";
    public String y = RegisterDO.JSON_CMD_REGISTER;
    public final AnonymousClass1 H = new BroadcastReceiver() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.SkyPhoneVerifyFrameFragment.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Bundle extras;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1020030984")) {
                iSurgeon.surgeon$dispatch("-1020030984", new Object[]{this, context, intent});
                return;
            }
            try {
                if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction()) && (extras = intent.getExtras()) != null) {
                    int statusCode = ((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).getStatusCode();
                    if (statusCode == 0) {
                        SkyPhoneVerifyFrameFragment.O2(SkyPhoneVerifyFrameFragment.this, extras.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE"));
                    } else {
                        if (statusCode != 15) {
                            return;
                        }
                        aj1.j.d("autofill", "autofill_sms_timeout", null);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                dm.j.a("mySMSBroadcastReceiver", e);
            }
        }
    };

    public class a implements zl.k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: com.aliexpress.sky.user.ui.newloginandregister.view.SkyPhoneVerifyFrameFragment$a$a, reason: collision with other inner class name */
        public class RunnableC0006a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ SMSLoginCodeRequestResult a;

            public RunnableC0006a(SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
                this.a = sMSLoginCodeRequestResult;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1485638570")) {
                    iSurgeon.surgeon$dispatch("-1485638570", new Object[]{this});
                    return;
                }
                SMSLoginCodeRequestResult sMSLoginCodeRequestResult = this.a;
                if (sMSLoginCodeRequestResult == null || !((ASMSBaseResult) sMSLoginCodeRequestResult).success) {
                    return;
                }
                a aVar = a.this;
                SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = SkyPhoneVerifyFrameFragment.this;
                String str = sMSLoginCodeRequestResult.returnObject.safeTicket;
                skyPhoneVerifyFrameFragment.h = str;
                skyPhoneVerifyFrameFragment.k.safeTicket = str;
                if (aVar.a) {
                    ToastUtil.b(com.aidc.immortal.a.a, 0, ((ASMSBaseResult) sMSLoginCodeRequestResult).codeInfo);
                }
            }
        }

        public class b implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            /* JADX INFO: renamed from: com.aliexpress.sky.user.ui.newloginandregister.view.SkyPhoneVerifyFrameFragment$a$b$a, reason: collision with other inner class name */
            public class C0007a implements SkyBusinessFragment.b {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public C0007a() {
                }

                @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
                public final void a() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1394356937")) {
                        iSurgeon.surgeon$dispatch("-1394356937", new Object[]{this});
                        return;
                    }
                    b bVar = b.this;
                    if (SkyPhoneVerifyFrameFragment.this.getActivity() != null) {
                        SkyPhoneVerifyFrameFragment.this.getActivity().finish();
                    }
                    SkyPhoneVerifyFrameFragment.this.H2(bVar.b);
                }

                @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
                public final void b() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1890132613")) {
                        iSurgeon.surgeon$dispatch("-1890132613", new Object[]{this});
                        return;
                    }
                    b bVar = b.this;
                    if (SkyPhoneVerifyFrameFragment.this.getActivity() != null) {
                        SkyPhoneVerifyFrameFragment.this.getActivity().finish();
                    }
                }
            }

            public b(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1001874263")) {
                    iSurgeon.surgeon$dispatch("1001874263", new Object[]{this});
                } else if (this.a == 700005) {
                    SkyPhoneVerifyFrameFragment.this.K2(2131890969, 2131890970, new C0007a());
                } else {
                    ToastUtil.b(com.aidc.immortal.a.a, 0, this.b);
                }
            }
        }

        public a(boolean z) {
            this.a = z;
        }

        public final void a(SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1861696061")) {
                iSurgeon.surgeon$dispatch("1861696061", new Object[]{this, sMSLoginCodeRequestResult});
            } else {
                SkyPhoneVerifyFrameFragment.this.a.post(new RunnableC0006a(sMSLoginCodeRequestResult));
            }
        }

        public final void b(int i, String str, SMSLoginCodeRequestResult sMSLoginCodeRequestResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2109710112")) {
                iSurgeon.surgeon$dispatch("2109710112", new Object[]{this, Integer.valueOf(i), str, sMSLoginCodeRequestResult});
            } else {
                SkyPhoneVerifyFrameFragment.this.a.post(new b(i, str));
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-901249465")) {
                iSurgeon.surgeon$dispatch("-901249465", new Object[]{this, view});
            } else {
                SkyPhoneVerifyFrameFragment.this.W2(null);
            }
        }
    }

    public static void O2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment, String str) {
        skyPhoneVerifyFrameFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375946739")) {
            iSurgeon.surgeon$dispatch("-1375946739", new Object[]{skyPhoneVerifyFrameFragment, str});
            return;
        }
        if (str == null || str.isEmpty() || !skyPhoneVerifyFrameFragment.isAlive() || !skyPhoneVerifyFrameFragment.isAdded()) {
            return;
        }
        try {
            Matcher matcher = Pattern.compile("\\b\\d{6}\\b").matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group();
                MobileNumberVerificationCodeView mobileNumberVerificationCodeView = skyPhoneVerifyFrameFragment.s;
                if (mobileNumberVerificationCodeView != null) {
                    mobileNumberVerificationCodeView.updateInputStr(strGroup);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            dm.j.a("filterSMS", e);
        }
    }

    public static void P2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "738216015")) {
            iSurgeon.surgeon$dispatch("738216015", new Object[]{skyPhoneVerifyFrameFragment, Boolean.TRUE});
            return;
        }
        PhoneRegisterParamsCheckInputParams phoneRegisterParamsCheckInputParams = new PhoneRegisterParamsCheckInputParams();
        phoneRegisterParamsCheckInputParams.cellphone = skyPhoneVerifyFrameFragment.j.phoneCountryNum + "-" + skyPhoneVerifyFrameFragment.j.mobileNum;
        PhoneVerifyCodeParams phoneVerifyCodeParams = skyPhoneVerifyFrameFragment.j;
        phoneRegisterParamsCheckInputParams.safeTicket = phoneVerifyCodeParams.safeTicket;
        phoneRegisterParamsCheckInputParams.ncToken = "";
        phoneRegisterParamsCheckInputParams.ncSessionId = "";
        phoneRegisterParamsCheckInputParams.ncSig = "";
        phoneRegisterParamsCheckInputParams.countryCode = phoneVerifyCodeParams.countryCode;
        pl.a.h().b(skyPhoneVerifyFrameFragment.getActivity(), phoneRegisterParamsCheckInputParams, new k1(skyPhoneVerifyFrameFragment));
    }

    public static void Q2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080766312")) {
            iSurgeon.surgeon$dispatch("2080766312", new Object[]{skyPhoneVerifyFrameFragment});
        } else {
            d61.e.b().b(new j1(skyPhoneVerifyFrameFragment));
        }
    }

    public static void R2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034268998")) {
            iSurgeon.surgeon$dispatch("2034268998", new Object[]{skyPhoneVerifyFrameFragment});
            return;
        }
        SMSCodeRequestParam sMSCodeRequestParam = skyPhoneVerifyFrameFragment.k;
        if (sMSCodeRequestParam == null || !"KR".equals(sMSCodeRequestParam.countryCode)) {
            d61.e.b().b(new e1(skyPhoneVerifyFrameFragment));
            return;
        }
        EventCenter.b().d(EventBean.build(EventType.build("BindPhoneEvent", CloseFrame.NO_UTF8), (Object) null));
        if (skyPhoneVerifyFrameFragment.isAdded() && skyPhoneVerifyFrameFragment.isAlive() && skyPhoneVerifyFrameFragment.getHostActivity() != null) {
            skyPhoneVerifyFrameFragment.getHostActivity().finish();
        }
    }

    public static void S2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430849949")) {
            iSurgeon.surgeon$dispatch("-1430849949", new Object[]{skyPhoneVerifyFrameFragment});
            return;
        }
        PhoneRegisterInputParams phoneRegisterInputParams = new PhoneRegisterInputParams();
        phoneRegisterInputParams.cellphone = skyPhoneVerifyFrameFragment.j.phoneCountryNum + "-" + skyPhoneVerifyFrameFragment.j.mobileNum;
        phoneRegisterInputParams.safeTicket = skyPhoneVerifyFrameFragment.h;
        phoneRegisterInputParams.verificationTicket = skyPhoneVerifyFrameFragment.i;
        PhoneVerifyCodeParams phoneVerifyCodeParams = skyPhoneVerifyFrameFragment.j;
        String str = phoneVerifyCodeParams.countryCode;
        phoneRegisterInputParams.countryCode = str;
        phoneRegisterInputParams.registerCountryCode = str;
        phoneRegisterInputParams.password = phoneVerifyCodeParams.password;
        phoneRegisterInputParams.complianceRuleId = skyPhoneVerifyFrameFragment.l;
        phoneRegisterInputParams.complianceRuleType = skyPhoneVerifyFrameFragment.n;
        phoneRegisterInputParams.complianceSafeTicket = skyPhoneVerifyFrameFragment.m;
        pl.a.h().t(skyPhoneVerifyFrameFragment.getActivity(), phoneRegisterInputParams, new HashMap(), new i1(skyPhoneVerifyFrameFragment, phoneRegisterInputParams));
    }

    public static void T2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484354007")) {
            iSurgeon.surgeon$dispatch("1484354007", new Object[]{skyPhoneVerifyFrameFragment});
        } else {
            o61.g0.a.b0("webauthn.get", null, new c1(skyPhoneVerifyFrameFragment, o61.i.s()));
        }
    }

    public static void U2(SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845773940")) {
            iSurgeon.surgeon$dispatch("-845773940", new Object[]{skyPhoneVerifyFrameFragment, str});
            return;
        }
        if (RegisterDO.JSON_CMD_REGISTER.equals(skyPhoneVerifyFrameFragment.y)) {
            com.aliexpress.sky.user.util.c0.n("Register_Phone_SMS_Register", "AEMember_register_phone_verifyphone_clk", skyPhoneVerifyFrameFragment.getSPM_A() + ".phonesmsregister.button.0", null);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "66566690")) {
                iSurgeon2.surgeon$dispatch("66566690", new Object[]{skyPhoneVerifyFrameFragment, str});
                return;
            }
            skyPhoneVerifyFrameFragment.w.setVisibility(0);
            skyPhoneVerifyFrameFragment.x.setVisibility(8);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1336778100")) {
                iSurgeon3.surgeon$dispatch("1336778100", new Object[]{skyPhoneVerifyFrameFragment, str});
                return;
            }
            PhoneCheckVerificationCodeInputParams phoneCheckVerificationCodeInputParams = new PhoneCheckVerificationCodeInputParams();
            if (skyPhoneVerifyFrameFragment.j == null) {
                return;
            }
            phoneCheckVerificationCodeInputParams.cellphone = skyPhoneVerifyFrameFragment.j.phoneCountryNum + "-" + skyPhoneVerifyFrameFragment.j.mobileNum;
            phoneCheckVerificationCodeInputParams.verificationCode = str;
            phoneCheckVerificationCodeInputParams.safeTicket = skyPhoneVerifyFrameFragment.j.safeTicket;
            pl.a.h().B(skyPhoneVerifyFrameFragment.getActivity(), phoneCheckVerificationCodeInputParams, new g1(skyPhoneVerifyFrameFragment));
            return;
        }
        if (!"login".equals(skyPhoneVerifyFrameFragment.y)) {
            com.aliexpress.sky.user.util.c0.n("Login_Phone_SMS_Bind", "verify_sms_clk", skyPhoneVerifyFrameFragment.getSPM_A() + ".phonesmsbind.button.0", null);
            skyPhoneVerifyFrameFragment.w.setVisibility(0);
            skyPhoneVerifyFrameFragment.x.setVisibility(8);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "906479758")) {
                iSurgeon4.surgeon$dispatch("906479758", new Object[]{skyPhoneVerifyFrameFragment, str});
                return;
            } else {
                d61.e.b().b(new d1(skyPhoneVerifyFrameFragment, str));
                return;
            }
        }
        com.aliexpress.sky.user.util.c0.n("Login_Phone_SMS_Login", "AEMember_signin_phone_verifyphone_clk", skyPhoneVerifyFrameFragment.getSPM_A() + ".phonesmslogin.button.0", null);
        skyPhoneVerifyFrameFragment.w.setVisibility(0);
        skyPhoneVerifyFrameFragment.x.setVisibility(8);
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1391933272")) {
            iSurgeon5.surgeon$dispatch("-1391933272", new Object[]{skyPhoneVerifyFrameFragment, str});
            return;
        }
        SMSCodeVerificationParam sMSCodeVerificationParam = new SMSCodeVerificationParam();
        SMSCodeRequestParam sMSCodeRequestParam = skyPhoneVerifyFrameFragment.k;
        sMSCodeVerificationParam.cellphone = sMSCodeRequestParam.cellphone;
        sMSCodeVerificationParam.verificationCode = str;
        sMSCodeVerificationParam.safeTicket = sMSCodeRequestParam.safeTicket;
        sMSCodeVerificationParam.countryNum = skyPhoneVerifyFrameFragment.j.phoneCountryNum;
        pl.a.h().C(skyPhoneVerifyFrameFragment.getActivity(), sMSCodeVerificationParam, new f1(skyPhoneVerifyFrameFragment));
    }

    public static SkyPhoneVerifyFrameFragment X2(PhoneVerifyCodeParams phoneVerifyCodeParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1882032309")) {
            return (SkyPhoneVerifyFrameFragment) iSurgeon.surgeon$dispatch("1882032309", new Object[]{phoneVerifyCodeParams});
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = new SkyPhoneVerifyFrameFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("emailVerifyCodeParamsKey", phoneVerifyCodeParams);
        skyPhoneVerifyFrameFragment.setArguments(bundle);
        return skyPhoneVerifyFrameFragment;
    }

    public static SkyPhoneVerifyFrameFragment Y2(SMSCodeRequestParam sMSCodeRequestParam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1493043510")) {
            return (SkyPhoneVerifyFrameFragment) iSurgeon.surgeon$dispatch("-1493043510", new Object[]{sMSCodeRequestParam});
        }
        SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragment = new SkyPhoneVerifyFrameFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("emailVerifyCodeParamsKey", sMSCodeRequestParam);
        skyPhoneVerifyFrameFragment.setArguments(bundle);
        return skyPhoneVerifyFrameFragment;
    }

    public final SpannableString V2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125593426")) {
            return (SpannableString) iSurgeon.surgeon$dispatch("2125593426", new Object[]{this, str, str2});
        }
        if (str == null || str2 == null) {
            return null;
        }
        String str3 = MessageFormat.format(str, str2);
        SpannableString spannableString = new SpannableString(str3);
        int length = str3.length() - str2.length();
        int length2 = str3.length();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getContext().getResources().getColor(2131101007));
        spannableString.setSpan(new StyleSpan(1), length, length2, 33);
        spannableString.setSpan(foregroundColorSpan, length, length2, 33);
        return spannableString;
    }

    public final void W2(EditText editText) {
        InputMethodManager inputMethodManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744642016")) {
            iSurgeon.surgeon$dispatch("744642016", new Object[]{this, editText});
            return;
        }
        if (editText == null) {
            try {
                editText = this.s.getEditText();
            } catch (Exception e) {
                com.alibaba.aliexpress.painter.util.k.c("SkyPhoneVerifyFrameFragment", e.getMessage(), new Object[0]);
                dm.j.a("HideSoftInputKeyBoard_Error", e);
                return;
            }
        }
        if (editText == null || editText.getContext() == null || (inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
    }

    public final void Z2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "893266619")) {
            iSurgeon.surgeon$dispatch("893266619", new Object[]{this, str});
            return;
        }
        if (isAdded() && isAlive()) {
            this.v.setEnabled(false);
            this.v.setBackgroundResource(2131234162);
            this.s.changeAllEditTextBackground(getResources().getDrawable(2131234297));
            this.t.setVisibility(0);
            if (com.aliexpress.service.utils.x.c(str)) {
                str = com.aidc.immortal.a.a.getResources().getString(2131890993);
            }
            this.t.setText(str);
            this.w.setVisibility(8);
            this.x.setVisibility(0);
        }
    }

    public final void a3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099379892")) {
            iSurgeon.surgeon$dispatch("2099379892", new Object[]{this, Boolean.valueOf(z)});
        } else {
            pl.a.h().x(getContext(), this.k, new a(z));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-858572671") ? (String) iSurgeon.surgeon$dispatch("-858572671", new Object[]{this}) : "register_phone_check";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-23933709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-23933709", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527345302")) {
            iSurgeon.surgeon$dispatch("-1527345302", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507672809")) {
            iSurgeon.surgeon$dispatch("1507672809", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.j = new PhoneVerifyCodeParams();
        if (arguments.getSerializable("emailVerifyCodeParamsKey") instanceof PhoneVerifyCodeParams) {
            this.y = RegisterDO.JSON_CMD_REGISTER;
            PhoneVerifyCodeParams serializable = arguments.getSerializable("emailVerifyCodeParamsKey");
            if (serializable != null) {
                this.j = serializable;
            }
            com.aliexpress.sky.user.util.c0.g("Register_Phone_SMS_Register", "AEMember_register_phone_verify_exp", getSPM_A() + ".phonesmsregister.0.0", null);
        } else {
            SMSCodeRequestParam serializable2 = arguments.getSerializable("emailVerifyCodeParamsKey");
            if (serializable2 != null) {
                this.k = serializable2;
            }
            if (this.k.isBind) {
                this.y = BaseMonitor.ALARM_POINT_BIND;
            } else {
                this.y = "login";
                a3(false);
            }
            com.aliexpress.sky.user.util.c0.g("Login_Phone_SMS_Login", "AEMember_signin_phone_verify_exp", getSPM_A() + ".phonesmslogin.0.0", null);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1214945799")) {
            iSurgeon2.surgeon$dispatch("-1214945799", new Object[]{this});
            return;
        }
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            final com.google.android.gms.internal.p001authapiphone.a aVar = new com.google.android.gms.internal.p001authapiphone.a(activity, activity, zh1.a.k, com.google.android.gms.common.api.a.d.b0, com.google.android.gms.common.api.d.a.c);
            com.google.android.gms.common.api.internal.o.a aVarA = com.google.android.gms.common.api.internal.o.a();
            aVarA.a = new com.google.android.gms.common.api.internal.m() { // from class: com.google.android.gms.internal.auth-api-phone.g
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.android.gms.common.api.internal.m
                public final void a(a.b bVar, h hVar) throws RemoteException {
                    ((zzh) ((f) bVar).s()).zzg(new zzz(aVar, hVar));
                }
            };
            aVarA.c = new Feature[]{com.google.android.gms.internal.p001authapiphone.b.a};
            aVarA.d = 1567;
            xi1.b0 b0VarB = aVar.b(1, aVarA.a());
            b0VarB.g(new m1(this));
            b0VarB.e(new n1());
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564791045")) {
            return (View) iSurgeon.surgeon$dispatch("-564791045", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131560789, (ViewGroup) null);
        viewInflate.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960727657")) {
            iSurgeon.surgeon$dispatch("1960727657", new Object[]{this});
            return;
        }
        super.onDestroy();
        if (getActivity() != null) {
            try {
                getActivity().unregisterReceiver(this.H);
            } catch (IllegalArgumentException e) {
                dm.j.a("mySMSBroadcastReceiver", e);
                com.alibaba.aliexpress.painter.util.k.a("SkyPhoneVerifyFrameFragment", "SMS receiver not registered", new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794824580")) {
            iSurgeon.surgeon$dispatch("1794824580", new Object[]{this});
            return;
        }
        super.onDestroyView();
        l1 l1Var = this.o;
        if (l1Var != null) {
            l1Var.cancel();
        }
        W2(null);
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "708428546")) {
            iSurgeon.surgeon$dispatch("708428546", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.p = (TextView) view.findViewById(2131368119);
        this.q = (TextView) view.findViewById(2131368117);
        this.r = (TextView) view.findViewById(2131367594);
        this.s = (MobileNumberVerificationCodeView) view.findViewById(2131368268);
        this.u = (TextView) view.findViewById(2131362394);
        this.v = (RelativeLayout) view.findViewById(2131365209);
        this.t = (TextView) view.findViewById(2131367335);
        this.w = (ProgressBar) view.findViewById(2131365366);
        this.x = (TextView) view.findViewById(2131365208);
        this.z = (TextView) view.findViewById(2131362424);
        this.A = (TextView) view.findViewById(2131365252);
        this.B = (TextView) view.findViewById(2131366423);
        this.C = (LinearLayout) view.findViewById(2131366894);
        this.D = (ImageView) view.findViewById(2131362287);
        this.E = (TextView) view.findViewById(2131362289);
        this.F = (LinearLayout) view.findViewById(2131362288);
        this.G = (TextView) view.findViewById(2131362286);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "107269129")) {
            iSurgeon2.surgeon$dispatch("107269129", new Object[]{this});
        } else {
            this.B.setOnClickListener(new o1(this));
            this.C.setOnClickListener(new p1(this));
            this.z.setOnClickListener(new q1(this));
            this.s.setInputCompleteListener(new r1(this));
            this.r.setOnClickListener(new s1(this));
            this.u.setOnClickListener(new a1(this));
            this.v.setOnClickListener(new b1(this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1299103620")) {
            iSurgeon3.surgeon$dispatch("1299103620", new Object[]{this});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1491876542")) {
                iSurgeon4.surgeon$dispatch("-1491876542", new Object[]{this});
            } else {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "326546518")) {
                    iSurgeon5.surgeon$dispatch("326546518", new Object[]{this, 60000L});
                } else {
                    this.o = new l1(this);
                }
                this.o.start();
            }
            if ("login".equals(this.y)) {
                boolean z = this.k.accountHavePasskey;
                o61.h0 h0Var = o61.h0.a;
                if (z && h0Var.c()) {
                    this.B.setVisibility(0);
                } else {
                    this.B.setVisibility(8);
                }
                if (this.k.accountHavePassword) {
                    this.z.setVisibility(0);
                    if (this.k.accountHavePasskey && h0Var.c()) {
                        this.A.setVisibility(0);
                    } else {
                        this.A.setVisibility(8);
                    }
                } else {
                    this.z.setVisibility(8);
                }
                this.p.setText(com.aidc.immortal.a.a.getString(2131886924));
                this.x.setText(com.aidc.immortal.a.a.getString(2131886924));
                this.q.setText(V2(com.aidc.immortal.a.a.getString(2131891044) + " {0}", "+" + this.k.cellphone));
            } else if (RegisterDO.JSON_CMD_REGISTER.equals(this.y)) {
                this.z.setVisibility(8);
                this.p.setText(com.aidc.immortal.a.a.getString(2131886927));
                this.x.setText(com.aidc.immortal.a.a.getString(2131891068));
                this.q.setText(V2(com.aidc.immortal.a.a.getString(2131891044) + " {0}", "+" + this.j.phoneCountryNum + " " + this.j.mobileNum));
            } else {
                String strReplace = this.k.cellphone.replace("-", " ");
                this.p.setText(com.aidc.immortal.a.a.getString(2131886927));
                this.x.setText(com.aidc.immortal.a.a.getString(2131891133));
                this.q.setText(V2(com.aidc.immortal.a.a.getString(2131891044) + " {0}", "+" + strReplace));
                this.z.setVisibility(8);
            }
            this.t.setVisibility(8);
            this.s.changeAllEditTextBackground(getResources().getDrawable(2131234296));
            this.v.setEnabled(false);
            this.v.setBackgroundResource(2131234162);
            this.s.clearInputContent();
            EditText editText = this.s.getEditText();
            editText.setFocusable(true);
            editText.requestFocus();
            if ("KR".equals(tg0.e.q().g())) {
                this.E.setTextColor(getResources().getColor(2131101002));
                this.D.setImageDrawable(getResources().getDrawable(2131234048));
                this.F.setBackgroundColor(getResources().getColor(2131101003));
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "36290902")) {
            iSurgeon6.surgeon$dispatch("36290902", new Object[]{this});
        } else if (com.aliexpress.sky.user.util.b0.i()) {
            this.G.setText(2131888393);
        }
        com.aliexpress.sky.user.util.x.c(view);
    }
}
