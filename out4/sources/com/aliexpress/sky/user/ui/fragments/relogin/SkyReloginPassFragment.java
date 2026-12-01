package com.aliexpress.sky.user.ui.fragments.relogin;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.Html;
import android.text.Selection;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.alibaba.fastjson.JSONException;
import com.alibaba.sky.auth.user.bean.VerificationCodeInfo;
import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.sky.auth.user.pojo.EmailVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.auth.user.pojo.PhoneLoginInputParams;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.SaasInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.sky.user.util.SkyToastUtil;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.d0;
import com.aliexpress.sky.user.util.v;
import com.aliexpress.sky.user.widgets.SkyEmailEditText;
import com.aliexpress.sky.user.widgets.SkyPasswordEditTextWithEye;
import com.aliexpress.w.library.widget.CodeInputView;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import com.google.android.material.textfield.TextInputLayout;
import com.huawei.hms.common.internal.RequestManager;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import ke.i;
import v61.e;
import v61.f;
import v61.g;
import v61.h;
import v61.k;
import v61.m;
import v61.n;
import v61.o;
import v61.p;
import v61.q;
import v61.r;
import v61.s;
import v61.t;
import yl.d;
import zl.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyReloginPassFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String A;
    public r61.b B;
    public ReloginConfig E;
    public boolean F;
    public u61.a H;
    public String h;
    public TextInputLayout i;
    public SkyEmailEditText j;
    public RelativeLayout k;
    public SkyPasswordEditTextWithEye l;
    public RelativeLayout m;
    public RelativeLayout q;
    public ProgressBar r;
    public TextView s;
    public TextView t;
    public RoundImageView u;
    public AppCompatTextView v;
    public AppCompatTextView w;
    public ConstraintLayout x;
    public long y;
    public long z;
    public String n = "";
    public String o = "";
    public final String p = "";
    public String C = "";
    public String D = "";
    public final b G = new b();

    public class a implements j<CheckIfAccountExistResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void onFailed(int i, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1930952352")) {
                iSurgeon.surgeon$dispatch("1930952352", new Object[]{this, Integer.valueOf(i), str});
                return;
            }
            SkyReloginPassFragment skyReloginPassFragment = SkyReloginPassFragment.this;
            skyReloginPassFragment.F = false;
            SkyReloginPassFragment.S2(skyReloginPassFragment);
        }

        public final void onSuccess(Object obj) {
            boolean z = true;
            CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "699258655")) {
                iSurgeon.surgeon$dispatch("699258655", new Object[]{this, checkIfAccountExistResult});
                return;
            }
            boolean zF = x.f(checkIfAccountExistResult.getReturnObject());
            SkyReloginPassFragment skyReloginPassFragment = SkyReloginPassFragment.this;
            if (zF) {
                if (!"LOGIN_OR_PSK".equals(checkIfAccountExistResult.getReturnObject()) && !"LOGIN_OR_PSK_NO_PSWD".equals(checkIfAccountExistResult.getReturnObject())) {
                    z = false;
                }
                skyReloginPassFragment.F = z;
            }
            SkyReloginPassFragment.S2(skyReloginPassFragment);
        }
    }

    public class b implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public void onEventHandler(EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1172672106")) {
                iSurgeon.surgeon$dispatch("1172672106", new Object[]{this, eventBean});
                return;
            }
            EventType eventType = eventBean.eventType;
            if (eventType != null && eventType.name.equals("RegisterVerifyEvent") && eventBean.eventType.id == 10001) {
                SkyReloginPassFragment.P2(SkyReloginPassFragment.this, eventBean.getObject().toString());
            }
        }
    }

    public static class c extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public WeakReference<SkyReloginPassFragment> a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2016122543")) {
                iSurgeon.surgeon$dispatch("-2016122543", new Object[]{this, message});
                return;
            }
            if (this.a.get() == null) {
                return;
            }
            int i = message.what;
            if (i == 4097) {
                aj1.j.d("UselessCodeDelete", "reloginneedVerifationCode04", null);
            } else {
                if (i != 4098) {
                    return;
                }
                aj1.j.d("UselessCodeDelete", "reloginneedVerifationCode05", null);
            }
        }
    }

    public SkyReloginPassFragment() {
        new c().a = new WeakReference<>(this);
    }

    public static void O2(SkyReloginPassFragment skyReloginPassFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404250469")) {
            iSurgeon.surgeon$dispatch("404250469", new Object[]{skyReloginPassFragment});
            return;
        }
        if (4 == skyReloginPassFragment.E.loginType) {
            d.c().f(skyReloginPassFragment.n, new e(skyReloginPassFragment));
            return;
        }
        c0.n(skyReloginPassFragment.getPage(), "AEMember_Relogin_Pass_Clk", i.j(skyReloginPassFragment, skyReloginPassFragment.getSPM_B(), "passclk", ""), new HashMap());
        c0.f("Login", new HashMap());
        skyReloginPassFragment.n = skyReloginPassFragment.j.getText().toString().trim();
        skyReloginPassFragment.o = skyReloginPassFragment.l.getText().toString();
        if (x.c(skyReloginPassFragment.n)) {
            skyReloginPassFragment.g3(2131891006, SkyToastUtil.ToastType.FATAL);
            skyReloginPassFragment.j.requestFocus();
            skyReloginPassFragment.B.b("Login_InputError_EmailIsEmpty", new HashMap());
            return;
        }
        if (!x.d(skyReloginPassFragment.n)) {
            HashMap map = new HashMap();
            map.put("email", skyReloginPassFragment.n);
            skyReloginPassFragment.B.b("Login_InputError_EmailFormatIsNotLegal", map);
        }
        if (x.c(skyReloginPassFragment.o)) {
            skyReloginPassFragment.g3(2131891009, SkyToastUtil.ToastType.FATAL);
            skyReloginPassFragment.l.requestFocus();
            skyReloginPassFragment.B.b("Login_InputError_PasswordIsEmpty", new HashMap());
            return;
        }
        skyReloginPassFragment.j.clearFocus();
        skyReloginPassFragment.l.clearFocus();
        b0.h(skyReloginPassFragment.getActivity());
        if (x.d(skyReloginPassFragment.n)) {
            skyReloginPassFragment.e3();
            return;
        }
        if (!d0.c(skyReloginPassFragment.n)) {
            skyReloginPassFragment.B.b("Login_CellPhoneInputError_FormatIsNotLegal", null);
            skyReloginPassFragment.e3();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1363633022")) {
            iSurgeon2.surgeon$dispatch("1363633022", new Object[]{skyReloginPassFragment});
            return;
        }
        skyReloginPassFragment.y = System.currentTimeMillis();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-155706194")) {
            iSurgeon3.surgeon$dispatch("-155706194", new Object[]{skyReloginPassFragment});
        } else {
            skyReloginPassFragment.q.setEnabled(false);
            skyReloginPassFragment.r.setVisibility(0);
        }
        PhoneLoginInputParams phoneLoginInputParams = new PhoneLoginInputParams();
        phoneLoginInputParams.loginAccount = skyReloginPassFragment.n;
        phoneLoginInputParams.password = skyReloginPassFragment.o;
        phoneLoginInputParams.ncToken = "";
        phoneLoginInputParams.ncSessionId = "";
        phoneLoginInputParams.ncSig = "";
        skyReloginPassFragment.B.b("Login_DoCellPhoneLogin", null);
        d.c().f(skyReloginPassFragment.n, new h(skyReloginPassFragment, phoneLoginInputParams));
    }

    public static void P2(SkyReloginPassFragment skyReloginPassFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371597071")) {
            iSurgeon.surgeon$dispatch("371597071", new Object[]{skyReloginPassFragment, str});
        } else {
            pl.a.h().q(skyReloginPassFragment.E.accountName, "", str, ne.a.c(skyReloginPassFragment.getActivity()), new m(skyReloginPassFragment), skyReloginPassFragment.h);
        }
    }

    public static void Q2(SkyReloginPassFragment skyReloginPassFragment, LoginInfo loginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698675822")) {
            iSurgeon.surgeon$dispatch("698675822", new Object[]{skyReloginPassFragment, loginInfo});
            return;
        }
        EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", CloseFrame.ABNORMAL_CLOSE), (Object) null));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1631345776")) {
            iSurgeon2.surgeon$dispatch("-1631345776", new Object[]{skyReloginPassFragment, loginInfo});
            return;
        }
        l.e("ReloginPassFragment", "onAliLoginSuccess loginInfo: " + loginInfo.toString(), new Object[0]);
        loginInfo.isAccountHavaPasskey = skyReloginPassFragment.F;
        u61.a aVar = skyReloginPassFragment.H;
        if (aVar != null) {
            aVar.onLoginFragmentAliLoginSuccess(loginInfo);
        }
    }

    public static void R2(SkyReloginPassFragment skyReloginPassFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962745960")) {
            iSurgeon.surgeon$dispatch("-962745960", new Object[]{skyReloginPassFragment});
            return;
        }
        bm.c cVar = new bm.c();
        cVar.b(skyReloginPassFragment.n);
        cVar.c();
        cVar.asyncRequest(new f(skyReloginPassFragment, new EmailVerifyRequestParams()));
    }

    public static void S2(SkyReloginPassFragment skyReloginPassFragment) {
        skyReloginPassFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "199562043")) {
            iSurgeon.surgeon$dispatch("199562043", new Object[]{skyReloginPassFragment});
        } else {
            pl.a.h().q(skyReloginPassFragment.n, skyReloginPassFragment.o, skyReloginPassFragment.p, skyReloginPassFragment.A, new g(skyReloginPassFragment), skyReloginPassFragment.h);
        }
    }

    public static void T2(SkyReloginPassFragment skyReloginPassFragment, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131609306")) {
            iSurgeon.surgeon$dispatch("131609306", new Object[]{skyReloginPassFragment, Integer.valueOf(i), str});
            return;
        }
        if (i == 10008 || i == 10007) {
            if (str != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "446880340")) {
                    iSurgeon2.surgeon$dispatch("446880340", new Object[]{skyReloginPassFragment, str});
                    return;
                } else {
                    EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", CloseFrame.NO_UTF8), str));
                    return;
                }
            }
            return;
        }
        if (i == 10015) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1717071147")) {
                iSurgeon3.surgeon$dispatch("-1717071147", new Object[]{skyReloginPassFragment});
                return;
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", CloseFrame.POLICY_VALIDATION), (Object) null));
                return;
            }
        }
        if (str != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "387665024")) {
                iSurgeon4.surgeon$dispatch("387665024", new Object[]{skyReloginPassFragment, str});
            } else {
                EventCenter.b().d(EventBean.build(EventType.build("RegisterVerifyEvent", 1001), str));
            }
        }
    }

    public static void U2(SkyReloginPassFragment skyReloginPassFragment) {
        skyReloginPassFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1687091877")) {
            iSurgeon.surgeon$dispatch("-1687091877", new Object[]{skyReloginPassFragment});
        } else {
            skyReloginPassFragment.q.setEnabled(true);
            skyReloginPassFragment.r.setVisibility(8);
        }
    }

    public static void V2(SkyReloginPassFragment skyReloginPassFragment, LoginInfo loginInfo, String str) {
        skyReloginPassFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121782106")) {
            iSurgeon.surgeon$dispatch("1121782106", new Object[]{skyReloginPassFragment, loginInfo, str});
            return;
        }
        l.e("ReloginPassFragment", "onAliLoginSuccess loginInfo: " + loginInfo.toString(), new Object[0]);
        loginInfo.isAccountHavaPasskey = skyReloginPassFragment.F;
        u61.a aVar = skyReloginPassFragment.H;
        if (aVar != null) {
            aVar.onLoginFragmentAliLoginSuccess(loginInfo, str);
        }
    }

    public static void W2(SkyReloginPassFragment skyReloginPassFragment, int i, String str, VerificationCodeInfo verificationCodeInfo, r61.b.a aVar) {
        skyReloginPassFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144402220")) {
            iSurgeon.surgeon$dispatch("144402220", new Object[]{skyReloginPassFragment, Integer.valueOf(i), str, verificationCodeInfo, aVar});
            return;
        }
        l.e("ReloginPassFragment", "handleLoginError  begin", new Object[0]);
        if (skyReloginPassFragment.isAdded()) {
            if (i != 10099) {
                switch (i) {
                    case 10000:
                        l.e("ReloginPassFragment", "handleLoginError  please enter your email account", new Object[0]);
                        skyReloginPassFragment.g3(2131891006, SkyToastUtil.ToastType.FATAL);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_PleaseInputAccount");
                        break;
                    case AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR /* 10001 */:
                        l.e("ReloginPassFragment", "handleLoginError  please enter your account password", new Object[0]);
                        skyReloginPassFragment.g3(2131891009, SkyToastUtil.ToastType.FATAL);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_PleaseInputPassword");
                        break;
                    case AKAbilityErrorCode.ABILITY_ERROR_INPUT_ERROR /* 10002 */:
                        l.e("ReloginPassFragment", "handleLoginError account does not exist", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AccountDoesNotExist");
                        skyReloginPassFragment.g3(2131890963, SkyToastUtil.ToastType.FATAL);
                        break;
                    case CardType.SINGLE_GOOD /* 10003 */:
                        l.e("ReloginPassFragment", "handleLoginError account password is incorrect", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AccountPasswordError");
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon2, "-293274608")) {
                            skyReloginPassFragment.g3(2131890968, SkyToastUtil.ToastType.FATAL);
                            skyReloginPassFragment.l.setText((CharSequence) null);
                            skyReloginPassFragment.l.requestFocus();
                        } else {
                            iSurgeon2.surgeon$dispatch("-293274608", new Object[]{skyReloginPassFragment});
                        }
                        break;
                    case 10004:
                        aj1.j.d("UselessCodeDelete", "reloginneedVerifationCode02", null);
                        break;
                    case AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR /* 10005 */:
                        aj1.j.d("UselessCodeDelete", "reloginneedVerifationCode03", null);
                        break;
                    case 10006:
                        l.e("ReloginPassFragment", "handleLoginError exceed max num of failed retry", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_ExceedMaxNumOfFailRetry");
                        skyReloginPassFragment.g3(2131890992, SkyToastUtil.ToastType.FATAL);
                        break;
                    case 10007:
                        l.e("ReloginPassFragment", "handleLoginError errcode == 700001,account has been stolen", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AccountHasBeenStolen");
                        com.aliexpress.sky.user.util.h.f(skyReloginPassFragment.getActivity(), str);
                        break;
                    case 10008:
                        l.e("ReloginPassFragment", "handleLoginError errcode == 700002, account is garbage account", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AccountIsGarbageAccount");
                        com.aliexpress.sky.user.util.h.f(skyReloginPassFragment.getActivity(), str);
                        break;
                    case 10009:
                        l.e("ReloginPassFragment", "handleLoginError errcode == 700003, exceeds max num of account to login on single device", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_ExceedMaxNumOfAccountAllowedToLoginOnSingleDevice");
                        skyReloginPassFragment.g3(2131891106, SkyToastUtil.ToastType.FATAL);
                        break;
                    case 10010:
                        l.e("ReloginPassFragment", "handleLoginError user use taobao account login in aliexpress,not support", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_TaobaoAccountPasswordError");
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon3, "-1504182590")) {
                            skyReloginPassFragment.g3(2131890963, SkyToastUtil.ToastType.FATAL);
                            skyReloginPassFragment.l.setText((CharSequence) null);
                            skyReloginPassFragment.l.requestFocus();
                        } else {
                            iSurgeon3.surgeon$dispatch("-1504182590", new Object[]{skyReloginPassFragment});
                        }
                        break;
                    case 10011:
                        l.e("ReloginPassFragment", "handleLoginError errcode == 700004, user disable their own account", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_UserDisableTheirOwnAccount");
                        skyReloginPassFragment.K2(2131890971, 2131890972, new v61.j());
                        break;
                    case RequestManager.NOTIFY_CONNECT_FAILED /* 10012 */:
                        l.e("ReloginPassFragment", "handleLoginError errcode == 700005, account disabled by security department", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AccountDisabledBySecurityDepartment");
                        skyReloginPassFragment.K2(2131890969, 2131890970, new k(skyReloginPassFragment, str));
                        break;
                    case 10013:
                        l.e("ReloginPassFragment", "handleLoginError seller account try to login", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AccountSellerTryToLogin");
                        if (!TextUtils.isEmpty(str)) {
                            skyReloginPassFragment.f3(str);
                        } else {
                            skyReloginPassFragment.g3(2131890993, SkyToastUtil.ToastType.FATAL);
                        }
                        break;
                    case AKAbilityErrorCode.ABILITY_ERROR_CODE_SEND_MSG_ABILITY_ERROR /* 10014 */:
                        l.e("ReloginPassFragment", "handleLoginError errcode == 60000, account across saas access", new Object[0]);
                        skyReloginPassFragment.B.m(aVar, "Login_DoLoginFailed_AELoginErrorCodeSAAS_Illegal");
                        v.c(skyReloginPassFragment.getActivity(), SaasInfo.from(str).getErrMsg(), new v61.l(), SaasInfo.from(str).getCountryCode(), skyReloginPassFragment.getPage());
                        break;
                    case AKAbilityErrorCode.ABILITY_ERROR_CODE_INVALID_PARAM_ERROR /* 10015 */:
                        if (skyReloginPassFragment.getActivity() != null && skyReloginPassFragment.getActivity().getSupportFragmentManager() != null) {
                            v.b(skyReloginPassFragment.getActivity().getSupportFragmentManager());
                        }
                        break;
                    default:
                        l.e("ReloginPassFragment", "handleLoginError errcode == " + i + ", err_msg == " + str, new Object[0]);
                        skyReloginPassFragment.B.k(i, "Login_DoLoginFailed_OtherClientException", str, aVar);
                        skyReloginPassFragment.g3(2131890993, SkyToastUtil.ToastType.FATAL);
                        if (i == 500 && x.f(str) && str.contains("[HSF-0002]")) {
                            skyReloginPassFragment.B.l(aVar);
                        }
                        break;
                }
            } else {
                skyReloginPassFragment.B.k(i, "Login_DoLoginFailed_OtherServiceException", str, aVar);
                skyReloginPassFragment.g3(2131890993, SkyToastUtil.ToastType.FATAL);
            }
            l.e("ReloginPassFragment", "handleLoginError  end", new Object[0]);
        }
    }

    public static void X2(SkyReloginPassFragment skyReloginPassFragment, PhoneLoginInputParams phoneLoginInputParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-453877289")) {
            iSurgeon.surgeon$dispatch("-453877289", new Object[]{skyReloginPassFragment, phoneLoginInputParams});
        } else {
            pl.a.h().s(skyReloginPassFragment.getContext(), phoneLoginInputParams, new v61.i(skyReloginPassFragment, phoneLoginInputParams));
        }
    }

    public static void Y2(SkyReloginPassFragment skyReloginPassFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913277074")) {
            iSurgeon.surgeon$dispatch("913277074", new Object[]{skyReloginPassFragment, str});
            return;
        }
        FragmentActivity activity = skyReloginPassFragment.getActivity();
        if (activity != null) {
            if (TextUtils.isEmpty(str)) {
                str = activity.getString(2131890993);
            }
            SkyToastUtil.c(activity, str, SkyToastUtil.ToastType.FATAL);
        }
    }

    public static SkyReloginPassFragment d3(Bundle bundle, SkyShellActivity skyShellActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "574996435")) {
            return (SkyReloginPassFragment) iSurgeon.surgeon$dispatch("574996435", new Object[]{bundle, skyShellActivity});
        }
        SkyReloginPassFragment skyReloginPassFragment = new SkyReloginPassFragment();
        skyReloginPassFragment.setArguments(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-250028812")) {
            iSurgeon2.surgeon$dispatch("-250028812", new Object[]{skyReloginPassFragment, skyShellActivity});
            return skyReloginPassFragment;
        }
        skyReloginPassFragment.H = skyShellActivity;
        return skyReloginPassFragment;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment
    public final boolean I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1086898532")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1086898532", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment
    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453557322")) {
            iSurgeon.surgeon$dispatch("453557322", new Object[]{this});
        } else {
            super.J2();
            b0.k(this);
        }
    }

    public final void Z2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033378348")) {
            iSurgeon.surgeon$dispatch("-1033378348", new Object[]{this, str});
            return;
        }
        if (x.c(str)) {
            this.i.setErrorEnabled(false);
            return;
        }
        if (x.d(str)) {
            this.i.setErrorEnabled(false);
            return;
        }
        if (d0.c(str)) {
            this.i.setErrorEnabled(false);
            return;
        }
        this.i.setErrorEnabled(true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.i.setError(activity.getString(2131891002));
        }
    }

    public final String a3(String str) {
        int length;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203701626")) {
            return (String) iSurgeon.surgeon$dispatch("203701626", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || (length = str.length()) == 1) {
            return str;
        }
        if (length == 2) {
            return str.substring(0, 1) + CodeInputView.MASK_TEXT;
        }
        if (length == 3) {
            return str.substring(0, 1) + CodeInputView.MASK_TEXT + str.substring(2, 3);
        }
        if (length != 4) {
            return str.substring(0, str.length() - 4) + "***" + str.substring(str.length() - 1, str.length());
        }
        return str.substring(0, 1) + "**" + str.substring(3, 4);
    }

    public final void b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145328518")) {
            iSurgeon.surgeon$dispatch("-1145328518", new Object[]{this});
            return;
        }
        this.m.setVisibility(8);
        this.s.setVisibility(8);
        this.t.setText(2131891073);
        if (this.E.accountHavePassword) {
            this.t.setVisibility(0);
        } else {
            this.t.setVisibility(8);
        }
    }

    public final void c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "517062952")) {
            iSurgeon.surgeon$dispatch("517062952", new Object[]{this});
            return;
        }
        this.m.setVisibility(0);
        this.s.setVisibility(0);
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getInt("SKY_PASSWORD_MOVE_TO_END", 0) == 1) {
            this.t.setText(com.aidc.immortal.a.a.getString(2131890893));
            this.t.setVisibility(0);
        }
    }

    public final void e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544315820")) {
            iSurgeon.surgeon$dispatch("1544315820", new Object[]{this});
            return;
        }
        this.y = System.currentTimeMillis();
        l.e("ReloginPassFragment", "doOauth2Login begin", new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-155706194")) {
            iSurgeon2.surgeon$dispatch("-155706194", new Object[]{this});
        } else {
            this.q.setEnabled(false);
            this.r.setVisibility(0);
        }
        this.B.i(this.n, this.A, getPage());
        d.c().f(this.n, new a());
    }

    public final void f3(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "835471403")) {
            iSurgeon.surgeon$dispatch("835471403", new Object[]{this, str});
            return;
        }
        l.e("ReloginPassFragment", android.taobao.windvane.embed.a.c("showLoginFailedDialog dialogMessage: ", str), new Object[0]);
        String string = getString(2131890950);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("");
            builder.setMessage(str);
            builder.setCancelable(true);
            builder.setPositiveButton(string, new v61.b());
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setCanceledOnTouchOutside(true);
            try {
                alertDialogCreate.show();
            } catch (Exception e) {
                dm.j.a("SkyReloginPassFragment_ShowLoginFailedDialog_Error", e);
            }
        }
    }

    public final void g3(int i, SkyToastUtil.ToastType toastType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199120613")) {
            iSurgeon.surgeon$dispatch("-1199120613", new Object[]{this, Integer.valueOf(i), toastType});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            f3(activity.getResources().getString(i));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "552087539") ? (String) iSurgeon.surgeon$dispatch("552087539", new Object[]{this}) : "Relogin";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-913080891") ? (String) iSurgeon.surgeon$dispatch("-913080891", new Object[]{this}) : "relogin";
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ArrayList arrayList;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480898012")) {
            iSurgeon.surgeon$dispatch("480898012", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "367616265")) {
            iSurgeon2.surgeon$dispatch("367616265", new Object[]{this});
            return;
        }
        ReloginConfig reloginConfig = this.E;
        String str2 = "";
        if (reloginConfig != null && (str = reloginConfig.accountName) != null && b0.j(str)) {
            this.k.setVisibility(8);
            this.x.setVisibility(0);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "86590173")) {
                iSurgeon3.surgeon$dispatch("86590173", new Object[]{this});
                return;
            }
            if (!TextUtils.isEmpty(this.E.portraitUrl)) {
                this.u.load(this.E.portraitUrl);
            }
            if (!TextUtils.isEmpty(this.E.firstName) && getActivity() != null) {
                ReloginConfig reloginConfig2 = this.E;
                String str3 = reloginConfig2.firstName;
                if (!TextUtils.isEmpty(reloginConfig2.lastName)) {
                    str2 = " " + this.E.lastName;
                }
                this.v.setText(android.taobao.windvane.jsbridge.api.d.b(str3, str2));
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-8565512")) {
                iSurgeon4.surgeon$dispatch("-8565512", new Object[]{this});
            } else if (getActivity() != null) {
                try {
                    if (!TextUtils.isEmpty(this.E.mobileNum)) {
                        this.w.setText(a3(this.E.mobileNum));
                    } else if (!TextUtils.isEmpty(this.E.accountName)) {
                        String str4 = this.E.accountName;
                        if (str4.contains("@") && str4.split("@").length == 2) {
                            String str5 = str4.split("@")[0];
                            String str6 = str4.split("@")[1];
                            this.w.setText(a3(str5) + "@" + str6);
                        }
                    }
                } catch (Exception e) {
                    l.d("ReloginPassFragment", e, new Object[0]);
                    dm.j.a("SkyReloginPassFragment_SetUserAccountInfoTipArea_Error", e);
                }
            }
            this.j.setText(this.E.accountName);
            return;
        }
        this.x.setVisibility(8);
        this.k.setVisibility(0);
        if (SkyConfigManager.l().j()) {
            this.j.setHint(2131891012);
        } else {
            this.j.setHint(2131891043);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (x.f(this.C) && x.f(this.D)) {
                this.j.setText(this.C);
                this.l.setText(this.D);
                aj1.j.d("UselessCodeDelete", "reloginneedVerifationCode01", null);
            } else {
                if (!TextUtils.isEmpty(this.C)) {
                    this.j.setText(this.C);
                    Z2(this.C);
                } else if (x.f(this.n)) {
                    this.j.setText(this.n);
                    Z2(this.n);
                } else {
                    String string = activity.getSharedPreferences(activity.getPackageName(), 0).getString("loginName", null);
                    if (string != null) {
                        this.j.setText(string);
                        Editable text = this.j.getText();
                        Selection.setSelection(text, text.length());
                    }
                }
                if (x.f(this.o)) {
                    this.l.setText(this.o);
                }
                if (x.c(this.j.getText().toString())) {
                    this.j.requestFocus();
                } else if (x.c(this.l.getText().toString())) {
                    this.l.requestFocus();
                }
            }
            try {
                String string2 = activity.getSharedPreferences(activity.getPackageName(), 0).getString("CACHE_RECENTLY_LOGIN_NAME", "[]");
                if (!string2.equals("[]")) {
                    try {
                        arrayList = (ArrayList) com.alibaba.sky.util.d.a(ArrayList.class, string2);
                    } catch (JSONException e2) {
                        l.d("ReloginPassFragment", e2, new Object[0]);
                        dm.j.a("SkyReloginPassFragment_InitContent_Parse_Error", e2);
                        arrayList = null;
                    }
                    if (arrayList != null && arrayList.size() > 0) {
                        this.j.setAdapter(new ArrayAdapter((Context) activity, 2131560798, (List) arrayList));
                    }
                }
            } catch (Throwable th) {
                l.d("ReloginPassFragment", th, new Object[0]);
                HashMap map = new HashMap();
                androidx.appcompat.view.menu.c.c(th, new StringBuilder(), "", map, "errorMsg");
                aj1.j.g("SkyReloginPassFragment_InitContent_Method_Error", map);
            }
        }
        c0.f("Relogin_Sign_In_Exposure", null);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230997559")) {
            iSurgeon.surgeon$dispatch("230997559", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        l.e("ReloginPassFragment", "onCreate " + this, new Object[0]);
        Bundle arguments = getArguments();
        this.A = ne.a.c(getActivity());
        if (arguments != null) {
            this.C = arguments.getString("email_key");
            this.D = arguments.getString("password_key");
            this.E = arguments.getSerializable("relogin_key");
        }
        String str = this.A;
        r61.b bVar = new r61.b();
        r61.b.a = str;
        this.B = bVar;
        c0.g(getPage(), "AEMember_Relogin_Pass_Exp", i.j(this, getSPM_B(), "passexp", ""), new HashMap());
        EventCenter.b().e(this.G, new EventType[]{EventType.build("RegisterVerifyEvent", AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR)});
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2115276563")) {
            return (View) iSurgeon.surgeon$dispatch("-2115276563", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131560780, (ViewGroup) null);
        this.u = viewInflate.findViewById(2131365774);
        this.v = viewInflate.findViewById(2131365775);
        this.w = viewInflate.findViewById(2131368112);
        this.x = viewInflate.findViewById(2131368218);
        this.j = (SkyEmailEditText) viewInflate.findViewById(2131363280);
        this.i = (TextInputLayout) viewInflate.findViewById(2131366795);
        this.k = (RelativeLayout) viewInflate.findViewById(2131363233);
        SkyPasswordEditTextWithEye skyPasswordEditTextWithEye = (SkyPasswordEditTextWithEye) viewInflate.findViewById(2131363293);
        this.l = skyPasswordEditTextWithEye;
        skyPasswordEditTextWithEye.setTypeface(Typeface.DEFAULT);
        this.m = (RelativeLayout) viewInflate.findViewById(2131365315);
        this.q = (RelativeLayout) viewInflate.findViewById(2131365901);
        this.r = (ProgressBar) viewInflate.findViewById(2131365370);
        this.s = (TextView) viewInflate.findViewById(2131367414);
        this.t = (TextView) viewInflate.findViewById(2131367491);
        this.s.setText(Html.fromHtml(getString(2131891080)));
        int i = this.E.loginType;
        if (4 == i) {
            b3();
            return viewInflate;
        }
        if (i == 0) {
            c3();
        }
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1805362999")) {
            iSurgeon.surgeon$dispatch("1805362999", new Object[]{this});
        } else {
            super.onDestroy();
            EventCenter.b().f(this.G);
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417909246")) {
            iSurgeon.surgeon$dispatch("-1417909246", new Object[]{this, bundle});
            return;
        }
        super.onSaveInstanceState(bundle);
        l.e("ReloginPassFragment", "onSaveInstanceState " + this, new Object[0]);
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-724061104")) {
            iSurgeon.surgeon$dispatch("-724061104", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1613487739")) {
            iSurgeon2.surgeon$dispatch("1613487739", new Object[]{this});
            return;
        }
        this.j.setOnClickListener(new n(this));
        this.j.addFocusChangeListener(new o(this));
        this.j.addTextChangedListener(new p(this));
        this.l.setOnClickListener(new q(this));
        this.l.setOnShowedChangedListener(new r(this));
        this.l.addTextChangedListener(new s(this));
        this.l.setOnFocusChangeListener(new t(this));
        this.q.setOnClickListener(new com.aliexpress.module.cart.biz.components.combine_order.widget.b(this, 4));
        this.t.setOnClickListener(new v61.c(this));
        this.s.setOnClickListener(new v61.d(this));
    }
}
