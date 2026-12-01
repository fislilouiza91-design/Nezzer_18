package com.aliexpress.sky.user.ui.fragments.login;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpresshd.push.x;
import com.alibaba.aliexpresshd.push.y;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.ASMSBaseResult;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.j0;
import com.aliexpress.android.moduleaidetail.ui.bottombar.k0;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginFrameFragment;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.e0;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import dm.j;
import java.util.HashMap;
import ke.i;
import u61.c;
import u61.d;
import u61.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkySMSLoginVerifyFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String h = "";
    public String i = "";
    public String j = "";
    public int k = 0;
    public e l;
    public TextView m;
    public MobileNumberVerificationCodeView n;
    public ViewGroup o;
    public AppCompatTextView p;
    public ViewGroup q;
    public TextView r;
    public TextView s;
    public RelativeLayout t;
    public TextView u;
    public TextView v;
    public SMSLoginCodeRequestResult w;
    public SkyReloginFrameFragment x;
    public boolean y;

    public class a implements MobileNumberVerificationCodeView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
        public final void a() {
            ViewGroup viewGroup;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "217491612")) {
                iSurgeon.surgeon$dispatch("217491612", new Object[]{this});
                return;
            }
            SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = SkySMSLoginVerifyFragment.this;
            skySMSLoginVerifyFragment.getClass();
            skySMSLoginVerifyFragment.t.setEnabled(false);
            if (!TextUtils.isEmpty(skySMSLoginVerifyFragment.n.getInputContent()) || (viewGroup = skySMSLoginVerifyFragment.q) == null) {
                return;
            }
            viewGroup.setVisibility(8);
            TextView textView = skySMSLoginVerifyFragment.r;
            if (textView != null) {
                textView.setText("");
            }
        }

        @Override // com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1136875943")) {
                iSurgeon.surgeon$dispatch("1136875943", new Object[]{this});
                return;
            }
            SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = SkySMSLoginVerifyFragment.this;
            if (skySMSLoginVerifyFragment.n.getInputContent() == null || skySMSLoginVerifyFragment.n.getInputContent().length() != 6) {
                skySMSLoginVerifyFragment.t.setEnabled(false);
            } else {
                skySMSLoginVerifyFragment.t.setEnabled(true);
                b0.h(skySMSLoginVerifyFragment.getActivity());
            }
        }
    }

    public static void O2(SkySMSLoginVerifyFragment skySMSLoginVerifyFragment) {
        c0.n(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsResendCode", i.j(skySMSLoginVerifyFragment, skySMSLoginVerifyFragment.getSPM_B(), "resendcode", ""), new HashMap());
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355019815")) {
            iSurgeon.surgeon$dispatch("355019815", new Object[]{skySMSLoginVerifyFragment});
        } else {
            SMSCodeRequestParam sMSCodeRequestParam = new SMSCodeRequestParam();
            sMSCodeRequestParam.cellphone = skySMSLoginVerifyFragment.h + "-" + skySMSLoginVerifyFragment.i;
            sMSCodeRequestParam.safeTicket = skySMSLoginVerifyFragment.j;
            c0.f("Login_DoSmsResendCode", null);
            pl.a.h().x(skySMSLoginVerifyFragment.getActivity(), sMSCodeRequestParam, new c(skySMSLoginVerifyFragment));
        }
        skySMSLoginVerifyFragment.n.clearInputContent();
        skySMSLoginVerifyFragment.p.setClickable(false);
        skySMSLoginVerifyFragment.q.setVisibility(8);
        EditText editText = skySMSLoginVerifyFragment.n.getEditText();
        editText.setFocusable(true);
        editText.requestFocus();
        int i = skySMSLoginVerifyFragment.k + 1;
        skySMSLoginVerifyFragment.k = i;
        if (i < 2) {
            skySMSLoginVerifyFragment.s.setVisibility(8);
            return;
        }
        skySMSLoginVerifyFragment.s.setText(b0.e(skySMSLoginVerifyFragment.getActivity(), skySMSLoginVerifyFragment.getString(2131891019), skySMSLoginVerifyFragment.getString(2131891020), new k0(skySMSLoginVerifyFragment, 7)));
        skySMSLoginVerifyFragment.s.setMovementMethod(LinkMovementMethod.getInstance());
        skySMSLoginVerifyFragment.s.setVisibility(0);
    }

    public static void P2(SkySMSLoginVerifyFragment skySMSLoginVerifyFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676853992")) {
            iSurgeon.surgeon$dispatch("-1676853992", new Object[]{skySMSLoginVerifyFragment, str});
            return;
        }
        SMSCodeVerificationParam sMSCodeVerificationParam = new SMSCodeVerificationParam();
        sMSCodeVerificationParam.cellphone = skySMSLoginVerifyFragment.h + "-" + skySMSLoginVerifyFragment.i;
        sMSCodeVerificationParam.verificationCode = str;
        sMSCodeVerificationParam.safeTicket = skySMSLoginVerifyFragment.j;
        c0.e(skySMSLoginVerifyFragment.getPage(), "Login_DoSmsSignIn", null);
        pl.a.h().C(skySMSLoginVerifyFragment.getActivity(), sMSCodeVerificationParam, new d(skySMSLoginVerifyFragment));
    }

    public static SkySMSLoginVerifyFragment R2(Bundle bundle, SkyReloginFrameFragment skyReloginFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849693135")) {
            return (SkySMSLoginVerifyFragment) iSurgeon.surgeon$dispatch("1849693135", new Object[]{bundle, skyReloginFrameFragment});
        }
        SkySMSLoginVerifyFragment skySMSLoginVerifyFragment = new SkySMSLoginVerifyFragment();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1637831605")) {
            iSurgeon2.surgeon$dispatch("-1637831605", new Object[]{skySMSLoginVerifyFragment, skyReloginFrameFragment});
        } else {
            skySMSLoginVerifyFragment.x = skyReloginFrameFragment;
        }
        skySMSLoginVerifyFragment.setArguments(bundle);
        return skySMSLoginVerifyFragment;
    }

    public final SpannableString Q2(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96664829")) {
            return (SpannableString) iSurgeon.surgeon$dispatch("-96664829", new Object[]{this, str, str2, str3, str4});
        }
        if (str == null || str2 == null || str3 == null || str4 == null) {
            return null;
        }
        y yVar = new y(this, 5);
        SpannableString spannableString = new SpannableString(str + str2 + str3 + str4);
        int length = str.length();
        int length2 = str2.length() + str.length();
        int length3 = str3.length() + str2.length() + str.length();
        int length4 = spannableString.length();
        spannableString.setSpan(new StyleSpan(1), length, length2, 18);
        spannableString.setSpan(b0.f(getActivity(), yVar), length3, length4, 34);
        return spannableString;
    }

    public final void S2(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902763965")) {
            iSurgeon.surgeon$dispatch("902763965", new Object[]{this, Long.valueOf(j)});
        } else {
            this.l = new e(this, j, j);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1379971240") ? (String) iSurgeon.surgeon$dispatch("1379971240", new Object[]{this}) : "ValidateSMSCode";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1018489936") ? (String) iSurgeon.surgeon$dispatch("-1018489936", new Object[]{this}) : "validatesmscode";
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803603729")) {
            iSurgeon.surgeon$dispatch("803603729", new Object[]{this, bundle});
        } else {
            super.onActivityCreated(bundle);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        SMSCodeVerificationParam serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2012120418")) {
            iSurgeon.surgeon$dispatch("2012120418", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (serializable = arguments.getSerializable("phoneVerifyCodeParamsKey")) == null) {
            return;
        }
        String str = serializable.countryNum;
        if (str != null) {
            this.h = str.replace("+", "");
        }
        this.i = serializable.cellphone;
        this.j = serializable.safeTicket;
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978053346")) {
            return (View) iSurgeon.surgeon$dispatch("978053346", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131560783, (ViewGroup) null);
        this.m = (TextView) viewInflate.findViewById(2131368122);
        this.n = (MobileNumberVerificationCodeView) viewInflate.findViewById(2131368268);
        this.o = (ViewGroup) viewInflate.findViewById(2131368495);
        this.p = viewInflate.findViewById(2131362394);
        this.q = (ViewGroup) viewInflate.findViewById(2131368407);
        this.r = (TextView) viewInflate.findViewById(2131367706);
        this.s = (TextView) viewInflate.findViewById(2131368036);
        this.t = (RelativeLayout) viewInflate.findViewById(2131366008);
        this.u = (TextView) viewInflate.findViewById(2131368267);
        this.v = (TextView) viewInflate.findViewById(2131367819);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-915659095")) {
            iSurgeon2.surgeon$dispatch("-915659095", new Object[]{this});
            return viewInflate;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1532624984")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-1532624984", new Object[]{this})).booleanValue();
        } else {
            if (!e0.b) {
                System.currentTimeMillis();
            }
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            S2(60000L);
            this.l.a(true);
            return viewInflate;
        }
        S2((e0.a + 60000) - System.currentTimeMillis());
        this.l.a(false);
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801909181")) {
            iSurgeon.surgeon$dispatch("1801909181", new Object[]{this});
            return;
        }
        super.onDestroyView();
        e eVar = this.l;
        if (eVar != null) {
            eVar.cancel();
        }
        b0.h(getActivity());
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1408854651")) {
            iSurgeon.surgeon$dispatch("1408854651", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.n.setInputCompleteListener(new a());
        this.p.setOnClickListener(new j0(this, 3));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-668672460")) {
            iSurgeon2.surgeon$dispatch("-668672460", new Object[]{this});
            return;
        }
        try {
            String upperCase = getString(2131891042).toUpperCase();
            this.m.setText(Q2(getString(2131891044) + " ", "+" + this.h + " " + this.i + ". ", "\n" + getString(2131891045) + " ", upperCase));
            this.m.setMovementMethod(LinkMovementMethod.getInstance());
        } catch (Exception e) {
            l.a("SkySMSLoginVerifyFragment", ": Get Code Send Hint", new Object[0]);
            j.a("SkySMSLoginVerifyFragment_initContent_error", e);
        }
        SMSLoginCodeRequestResult sMSLoginCodeRequestResult = this.w;
        if (sMSLoginCodeRequestResult == null || 230 != ((ASMSBaseResult) sMSLoginCodeRequestResult).code) {
            this.o.setVisibility(0);
        } else {
            this.o.setVisibility(8);
        }
        this.q.setVisibility(8);
        SMSLoginCodeRequestResult sMSLoginCodeRequestResult2 = this.w;
        if (sMSLoginCodeRequestResult2 != null && !((ASMSBaseResult) sMSLoginCodeRequestResult2).success && 230 == ((ASMSBaseResult) sMSLoginCodeRequestResult2).code) {
            this.q.setVisibility(0);
            this.r.setText(((ASMSBaseResult) this.w).codeInfo);
        }
        this.u.setText(getString(2131891103).toUpperCase());
        this.t.setEnabled(false);
        this.t.setOnClickListener(new x(this, 3));
        this.n.clearInputContent();
        EditText editText = this.n.getEditText();
        editText.setFocusable(true);
        editText.requestFocus();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-24531154")) {
            iSurgeon3.surgeon$dispatch("-24531154", new Object[]{this});
        } else {
            this.v.setVisibility(4);
        }
    }
}
