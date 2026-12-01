package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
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
import com.alibaba.sky.auth.user.pojo.CpfVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.EmailVerifyRequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.ui.SkyVerifyCpfActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.util.AEWVPasskey;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.io.Serializable;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyEmailVerifyFrameFragmentV2 extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public EmailVerifyRequestParams h;
    public m i;
    public TextView j;
    public TextView k;
    public MobileNumberVerificationCodeView l;
    public TextView m;
    public TextView n;
    public RelativeLayout o;
    public TextView p;
    public TextView q;
    public TextView r;
    public ProgressBar s;
    public TextView t;
    public LinearLayout u;
    public ImageView v;
    public TextView w;
    public LinearLayout x;
    public TextView y;

    public class a implements SkyBusinessFragment.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-299611866")) {
                iSurgeon.surgeon$dispatch("-299611866", new Object[]{this});
                return;
            }
            SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = SkyEmailVerifyFrameFragmentV2.this;
            if (skyEmailVerifyFrameFragmentV2.getActivity() != null) {
                skyEmailVerifyFrameFragmentV2.getActivity().finish();
            }
            skyEmailVerifyFrameFragmentV2.H2(this.a);
        }

        @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-795387542")) {
                iSurgeon.surgeon$dispatch("-795387542", new Object[]{this});
                return;
            }
            SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = SkyEmailVerifyFrameFragmentV2.this;
            if (skyEmailVerifyFrameFragmentV2.getActivity() != null) {
                skyEmailVerifyFrameFragmentV2.getActivity().finish();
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
            if (InstrumentAPI.support(iSurgeon, "56559292")) {
                iSurgeon.surgeon$dispatch("56559292", new Object[]{this, view});
            } else {
                SkyEmailVerifyFrameFragmentV2.this.R2(null);
            }
        }
    }

    public static void O2(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221444101")) {
            iSurgeon.surgeon$dispatch("1221444101", new Object[]{skyEmailVerifyFrameFragmentV2});
        } else {
            o61.g0.a.b0("webauthn.get", null, new k(skyEmailVerifyFrameFragmentV2, o61.i.s()));
        }
    }

    public static void P2(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288207451")) {
            iSurgeon.surgeon$dispatch("288207451", new Object[]{skyEmailVerifyFrameFragmentV2});
            return;
        }
        String strJ = ke.i.j(skyEmailVerifyFrameFragmentV2, skyEmailVerifyFrameFragmentV2.getSPM_B(), "button", "");
        EmailVerifyRequestParams emailVerifyRequestParams = skyEmailVerifyFrameFragmentV2.h;
        if (emailVerifyRequestParams == null || !emailVerifyRequestParams.isLogin) {
            com.aliexpress.sky.user.util.c0.n(skyEmailVerifyFrameFragmentV2.getPage(), "AEMember_register_email_verifyemail_clk", strJ, null);
        } else {
            com.aliexpress.sky.user.util.c0.n("EmailLoginValidateCode", "signin_email_verifycode_verify", strJ, null);
        }
        String inputContent = skyEmailVerifyFrameFragmentV2.l.getInputContent();
        if (com.aliexpress.service.utils.x.f(inputContent) && inputContent.length() == 4) {
            if (!dm.h.f(skyEmailVerifyFrameFragmentV2.getHostActivity())) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1007476706")) {
                    iSurgeon2.surgeon$dispatch("-1007476706", new Object[]{skyEmailVerifyFrameFragmentV2, inputContent});
                    return;
                }
                EventCenter.b().d(skyEmailVerifyFrameFragmentV2.h.isLogin ? EventBean.build(EventType.build("RegisterVerifyEvent", AEWVPasskey.ERROR_CODE_SYSTEM_CALL_BACK_ERROR), inputContent) : EventBean.build(EventType.build("RegisterVerifyEvent", 10000), inputContent));
                skyEmailVerifyFrameFragmentV2.s.setVisibility(0);
                skyEmailVerifyFrameFragmentV2.t.setVisibility(8);
                skyEmailVerifyFrameFragmentV2.o.setEnabled(false);
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "840054595")) {
                iSurgeon3.surgeon$dispatch("840054595", new Object[]{skyEmailVerifyFrameFragmentV2, inputContent});
                return;
            }
            skyEmailVerifyFrameFragmentV2.s.setVisibility(0);
            skyEmailVerifyFrameFragmentV2.o.setEnabled(false);
            skyEmailVerifyFrameFragmentV2.t.setVisibility(8);
            pl.a aVarH = pl.a.h();
            EmailVerifyRequestParams emailVerifyRequestParams2 = skyEmailVerifyFrameFragmentV2.h;
            aVarH.e(emailVerifyRequestParams2.email, inputContent, emailVerifyRequestParams2.safeTicket, skyEmailVerifyFrameFragmentV2.getSelectedCountryCode(), new u(skyEmailVerifyFrameFragmentV2));
        }
    }

    public static void Q2(SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384203475")) {
            iSurgeon.surgeon$dispatch("1384203475", new Object[]{skyEmailVerifyFrameFragmentV2});
            return;
        }
        bm.c cVar = new bm.c();
        cVar.b(skyEmailVerifyFrameFragmentV2.h.email);
        if (skyEmailVerifyFrameFragmentV2.h.isLogin) {
            cVar.c();
        }
        cVar.asyncRequest(new l(skyEmailVerifyFrameFragmentV2));
    }

    public static SkyEmailVerifyFrameFragmentV2 S2(EmailVerifyRequestParams emailVerifyRequestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "275142153")) {
            return (SkyEmailVerifyFrameFragmentV2) iSurgeon.surgeon$dispatch("275142153", new Object[]{emailVerifyRequestParams});
        }
        SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2 = new SkyEmailVerifyFrameFragmentV2();
        Bundle bundle = new Bundle();
        bundle.putSerializable("emailVerifyCodeParamsKey", emailVerifyRequestParams);
        skyEmailVerifyFrameFragmentV2.setArguments(bundle);
        return skyEmailVerifyFrameFragmentV2;
    }

    public final void R2(EditText editText) {
        InputMethodManager inputMethodManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047202446")) {
            iSurgeon.surgeon$dispatch("-1047202446", new Object[]{this, editText});
            return;
        }
        if (editText == null) {
            try {
                editText = this.l.getEditText();
            } catch (Exception e) {
                com.alibaba.aliexpress.painter.util.k.c("SkyEmailRegisterVerifyFrameFragment", e.getMessage(), new Object[0]);
                dm.j.a("SkyEmailVerifyFrameFragmentV2_hideSoftInputKeyBoard_error", e);
                return;
            }
        }
        if (editText == null || editText.getContext() == null || (inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
    }

    public final void T2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632721625")) {
            iSurgeon.surgeon$dispatch("-632721625", new Object[]{this, str});
            return;
        }
        if (str == null || !isAdded()) {
            return;
        }
        this.o.setEnabled(false);
        this.o.setBackgroundResource(2131234162);
        this.l.changeAllEditTextBackground(getResources().getDrawable(2131234297));
        this.s.setVisibility(8);
        this.t.setVisibility(0);
        K2(2131890969, 2131890970, new a(str));
    }

    public final void U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645684100")) {
            iSurgeon.surgeon$dispatch("-645684100", new Object[]{this});
            return;
        }
        if (getActivity() == null || getActivity().getSupportFragmentManager() == null || !isAdded()) {
            return;
        }
        this.o.setEnabled(false);
        this.o.setBackgroundResource(2131234162);
        this.s.setVisibility(8);
        this.t.setVisibility(0);
        com.aliexpress.sky.user.util.v.b(getActivity().getSupportFragmentManager());
    }

    public final void V2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846473251")) {
            iSurgeon.surgeon$dispatch("1846473251", new Object[]{this, str});
            return;
        }
        if (str == null || !isAdded()) {
            return;
        }
        this.o.setEnabled(false);
        this.o.setBackgroundResource(2131234162);
        this.l.changeAllEditTextBackground(getResources().getDrawable(2131234297));
        this.s.setVisibility(8);
        this.t.setVisibility(0);
        com.aliexpress.sky.user.util.h.f(getActivity(), str);
    }

    public final void W2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1845727693")) {
            iSurgeon.surgeon$dispatch("1845727693", new Object[]{this, str});
            return;
        }
        if (isAdded()) {
            this.o.setEnabled(false);
            this.o.setBackgroundResource(2131234162);
            this.l.changeAllEditTextBackground(getResources().getDrawable(2131234297));
            this.m.setVisibility(0);
            if (com.aliexpress.service.utils.x.c(str)) {
                str = com.aidc.immortal.a.a.getResources().getString(2131890993);
            }
            this.m.setText(str);
            this.s.setVisibility(8);
            this.t.setVisibility(0);
        }
    }

    public final void X2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742980675")) {
            iSurgeon.surgeon$dispatch("1742980675", new Object[]{this, str});
            return;
        }
        if (this.h == null) {
            return;
        }
        Serializable cpfVerifyRequestParams = new CpfVerifyRequestParams();
        cpfVerifyRequestParams.setEmail(this.h.email);
        cpfVerifyRequestParams.setPassword(this.h.password);
        cpfVerifyRequestParams.setSafeTicket(this.h.safeTicket);
        cpfVerifyRequestParams.setRegisterType("EMAIL_WITH_VERIFY_CODE");
        cpfVerifyRequestParams.setCountryCode(getSelectedCountryCode());
        cpfVerifyRequestParams.setVerificationSafeTicket(str);
        cpfVerifyRequestParams.setVerificationSafeTicketType(CommonConstant.RETKEY.EMAIL);
        cpfVerifyRequestParams.setRegisterFrom("email");
        Intent intent = new Intent((Context) getActivity(), (Class<?>) SkyVerifyCpfActivity.class);
        intent.putExtra("verifyCPFIntentParam", cpfVerifyRequestParams);
        startActivity(intent);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "812765587") ? (String) iSurgeon.surgeon$dispatch("812765587", new Object[]{this}) : "Register_Email_Register";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421995995") ? (String) iSurgeon.surgeon$dispatch("-1421995995", new Object[]{this}) : "emailregister";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1143697953")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1143697953", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789854359")) {
            iSurgeon.surgeon$dispatch("789854359", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.h = new EmailVerifyRequestParams();
        if (arguments != null) {
            EmailVerifyRequestParams serializable = arguments.getSerializable("emailVerifyCodeParamsKey");
            if (serializable != null) {
                EmailVerifyRequestParams emailVerifyRequestParams = this.h;
                emailVerifyRequestParams.email = serializable.email;
                emailVerifyRequestParams.safeTicket = serializable.safeTicket;
                emailVerifyRequestParams.password = serializable.password;
                emailVerifyRequestParams.isLogin = serializable.isLogin;
                emailVerifyRequestParams.accountHavePassword = serializable.accountHavePassword;
                emailVerifyRequestParams.accountHavePasskey = serializable.accountHavePasskey;
            }
            EmailVerifyRequestParams emailVerifyRequestParams2 = this.h;
            if (emailVerifyRequestParams2 == null || !emailVerifyRequestParams2.isLogin) {
                return;
            }
            com.aliexpress.sky.user.util.c0.h("EmailLoginValidateCode", "signin_email_verifycode", null);
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785939315")) {
            return (View) iSurgeon.surgeon$dispatch("-1785939315", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131560788, (ViewGroup) null);
        viewInflate.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010907058")) {
            iSurgeon.surgeon$dispatch("1010907058", new Object[]{this});
            return;
        }
        super.onDestroyView();
        m mVar = this.i;
        if (mVar != null) {
            mVar.cancel();
        }
        R2(null);
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        SpannableString spannableString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341525680")) {
            iSurgeon.surgeon$dispatch("1341525680", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.j = (TextView) view.findViewById(2131368117);
        this.k = (TextView) view.findViewById(2131367594);
        this.l = (MobileNumberVerificationCodeView) view.findViewById(2131368268);
        this.n = (TextView) view.findViewById(2131362394);
        this.o = (RelativeLayout) view.findViewById(2131365209);
        this.m = (TextView) view.findViewById(2131367335);
        this.s = (ProgressBar) view.findViewById(2131365366);
        this.t = (TextView) view.findViewById(2131365208);
        this.v = (ImageView) view.findViewById(2131362287);
        this.w = (TextView) view.findViewById(2131362289);
        this.x = (LinearLayout) view.findViewById(2131362288);
        this.y = (TextView) view.findViewById(2131362286);
        this.u = (LinearLayout) view.findViewById(2131366894);
        this.p = (TextView) view.findViewById(2131363231);
        this.q = (TextView) view.findViewById(2131365252);
        this.r = (TextView) view.findViewById(2131366423);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "81981467")) {
            iSurgeon2.surgeon$dispatch("81981467", new Object[]{this});
        } else {
            this.p.setOnClickListener(new n(this));
            this.r.setOnClickListener(new o(this));
            this.u.setOnClickListener(new p(this));
            this.l.setInputCompleteListener(new q(this));
            this.k.setOnClickListener(new r(this));
            this.n.setOnClickListener(new s(this));
            this.o.setOnClickListener(new t(this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1888300750")) {
            iSurgeon3.surgeon$dispatch("-1888300750", new Object[]{this});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1737954260")) {
                iSurgeon4.surgeon$dispatch("1737954260", new Object[]{this});
            } else {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-738589976")) {
                    iSurgeon5.surgeon$dispatch("-738589976", new Object[]{this, 60000L});
                } else {
                    this.i = new m(this);
                }
                this.i.start();
            }
            TextView textView = this.j;
            String string = getResources().getString(2131887822);
            String str = this.h.email;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-662764444")) {
                spannableString = (SpannableString) iSurgeon6.surgeon$dispatch("-662764444", new Object[]{this, string, str});
            } else if (string == null || str == null) {
                spannableString = null;
            } else {
                String str2 = MessageFormat.format(string, str);
                SpannableString spannableString2 = new SpannableString(str2);
                spannableString2.setSpan(new StyleSpan(1), str2.length() - str.length(), str2.length(), 18);
                spannableString = spannableString2;
            }
            textView.setText(spannableString);
            this.m.setVisibility(8);
            this.l.changeAllEditTextBackground(getResources().getDrawable(2131234296));
            this.o.setEnabled(false);
            this.o.setBackgroundResource(2131234162);
            this.l.clearInputContent();
            EditText editText = this.l.getEditText();
            editText.setFocusable(true);
            editText.requestFocus();
            EmailVerifyRequestParams emailVerifyRequestParams = this.h;
            if (emailVerifyRequestParams.isLogin) {
                boolean z = emailVerifyRequestParams.accountHavePasskey;
                o61.h0 h0Var = o61.h0.a;
                if (z && h0Var.c()) {
                    this.r.setVisibility(0);
                } else {
                    this.r.setVisibility(8);
                }
                this.t.setText(com.aidc.immortal.a.a.getString(2131886924));
                if (this.h.accountHavePassword) {
                    this.p.setVisibility(0);
                    if (this.h.accountHavePasskey && h0Var.c()) {
                        this.q.setVisibility(0);
                    } else {
                        this.q.setVisibility(8);
                    }
                }
            } else {
                this.t.setText(com.aidc.immortal.a.a.getString(2131886928));
            }
            if ("KR".equals(tg0.e.q().g())) {
                this.w.setTextColor(getResources().getColor(2131101002));
                this.v.setImageDrawable(getResources().getDrawable(2131234048));
                this.x.setBackgroundColor(getResources().getColor(2131101003));
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1203922564")) {
            iSurgeon7.surgeon$dispatch("1203922564", new Object[]{this});
        } else if (com.aliexpress.sky.user.util.b0.i()) {
            this.y.setText(2131888393);
        }
        com.aliexpress.sky.user.util.c0.g(getPage(), "AEMember_register_email_verify_exp", ke.i.j(this, getSPM_B(), "", ""), null);
        com.aliexpress.sky.user.util.x.c(view);
    }
}
