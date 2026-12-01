package com.aliexpress.sky.user.ui.newloginandregister.view;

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
import com.alibaba.sky.auth.user.pojo.BindVerifyRequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import java.text.MessageFormat;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyVerifyForBindFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int h = 4;
    public BindVerifyRequestParams i;
    public v1 j;
    public TextView k;
    public TextView l;
    public MobileNumberVerificationCodeView m;
    public TextView n;
    public TextView o;
    public RelativeLayout p;
    public TextView q;
    public TextView r;
    public TextView s;
    public ProgressBar t;
    public TextView u;
    public LinearLayout v;
    public ImageView w;
    public TextView x;
    public LinearLayout y;
    public TextView z;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "225796883")) {
                iSurgeon.surgeon$dispatch("225796883", new Object[]{this, view});
            } else {
                SkyVerifyForBindFragment.this.R2(null);
            }
        }
    }

    public static void O2(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155119396")) {
            iSurgeon.surgeon$dispatch("155119396", new Object[]{skyVerifyForBindFragment});
            return;
        }
        String inputContent = skyVerifyForBindFragment.m.getInputContent();
        if (com.aliexpress.service.utils.x.f(inputContent) && inputContent.length() == skyVerifyForBindFragment.h) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1204987445")) {
                iSurgeon2.surgeon$dispatch("1204987445", new Object[]{skyVerifyForBindFragment, inputContent});
                return;
            }
            skyVerifyForBindFragment.t.setVisibility(0);
            skyVerifyForBindFragment.u.setVisibility(8);
            skyVerifyForBindFragment.p.setEnabled(false);
            int i = skyVerifyForBindFragment.i.bindType;
            com.aliexpress.sky.user.manager.r rVar = com.aliexpress.sky.user.manager.r.a;
            if (i == 1) {
                com.aliexpress.sky.user.util.c0.o(skyVerifyForBindFragment.getPage(), "passkey_register_bind_email_verify_clk", null);
                BindVerifyRequestParams bindVerifyRequestParams = skyVerifyForBindFragment.i;
                rVar.x(bindVerifyRequestParams.safeTicket, inputContent, bindVerifyRequestParams.account, new c2(skyVerifyForBindFragment));
            } else if (i == 2) {
                com.aliexpress.sky.user.util.c0.o(skyVerifyForBindFragment.getPage(), "passkey_register_bind_phone_verify_clk", null);
                BindVerifyRequestParams bindVerifyRequestParams2 = skyVerifyForBindFragment.i;
                rVar.y(bindVerifyRequestParams2.account, bindVerifyRequestParams2.safeTicket, inputContent, new d2(skyVerifyForBindFragment));
            }
        }
    }

    public static void P2(SkyVerifyForBindFragment skyVerifyForBindFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251115420")) {
            iSurgeon.surgeon$dispatch("1251115420", new Object[]{skyVerifyForBindFragment});
            return;
        }
        BindVerifyRequestParams bindVerifyRequestParams = skyVerifyForBindFragment.i;
        int i = bindVerifyRequestParams.bindType;
        com.aliexpress.sky.user.manager.r rVar = com.aliexpress.sky.user.manager.r.a;
        if (i == 1) {
            rVar.w(bindVerifyRequestParams.account, new t1(skyVerifyForBindFragment));
        } else {
            rVar.v(bindVerifyRequestParams.account, new u1(skyVerifyForBindFragment));
        }
    }

    public static SkyVerifyForBindFragment S2(BindVerifyRequestParams bindVerifyRequestParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-254653412")) {
            return (SkyVerifyForBindFragment) iSurgeon.surgeon$dispatch("-254653412", new Object[]{bindVerifyRequestParams});
        }
        SkyVerifyForBindFragment skyVerifyForBindFragment = new SkyVerifyForBindFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("emailVerifyCodeParamsKey", bindVerifyRequestParams);
        skyVerifyForBindFragment.setArguments(bundle);
        return skyVerifyForBindFragment;
    }

    public final SpannableString Q2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362947131")) {
            return (SpannableString) iSurgeon.surgeon$dispatch("1362947131", new Object[]{this, str, str2});
        }
        if (str == null || str2 == null) {
            return null;
        }
        String str3 = MessageFormat.format(str, str2);
        SpannableString spannableString = new SpannableString(str3);
        spannableString.setSpan(new StyleSpan(1), str3.length() - str2.length(), str3.length(), 18);
        return spannableString;
    }

    public final void R2(EditText editText) {
        InputMethodManager inputMethodManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768374263")) {
            iSurgeon.surgeon$dispatch("-768374263", new Object[]{this, editText});
            return;
        }
        if (editText == null) {
            try {
                editText = this.m.getEditText();
            } catch (Exception e) {
                com.alibaba.aliexpress.painter.util.k.c("SkyEmailVerifyForBindFragment", e.getMessage(), new Object[0]);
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
        if (InstrumentAPI.support(iSurgeon, "-1839863132")) {
            iSurgeon.surgeon$dispatch("-1839863132", new Object[]{this, str});
            return;
        }
        if (isAdded()) {
            this.p.setEnabled(false);
            this.p.setBackgroundResource(2131234149);
            this.m.changeAllEditTextBackground(getResources().getDrawable(2131234297));
            this.n.setVisibility(0);
            if (com.aliexpress.service.utils.x.c(str)) {
                str = com.aidc.immortal.a.a.getResources().getString(2131890993);
            }
            this.n.setText(str);
            this.t.setVisibility(8);
            this.u.setVisibility(0);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1842999658") ? (String) iSurgeon.surgeon$dispatch("1842999658", new Object[]{this}) : "passkey_register_bind_verify";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "450489134") ? (String) iSurgeon.surgeon$dispatch("450489134", new Object[]{this}) : "passkeyregisterbindverify";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752662230")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1752662230", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656766304")) {
            iSurgeon.surgeon$dispatch("656766304", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.i = new BindVerifyRequestParams();
        if (arguments != null) {
            BindVerifyRequestParams serializable = arguments.getSerializable("emailVerifyCodeParamsKey");
            if (serializable != null) {
                BindVerifyRequestParams bindVerifyRequestParams = this.i;
                bindVerifyRequestParams.account = serializable.account;
                bindVerifyRequestParams.safeTicket = serializable.safeTicket;
                bindVerifyRequestParams.countryCode = serializable.countryCode;
                bindVerifyRequestParams.bindType = serializable.bindType;
                bindVerifyRequestParams.isBind = serializable.isBind;
            }
            String strJ = ke.i.j(this, getSPM_B(), "", "");
            if (this.i.bindType == 1) {
                com.aliexpress.sky.user.util.c0.g(getPage(), "passkey_register_bind_email_verify", strJ, null);
            } else {
                com.aliexpress.sky.user.util.c0.g(getPage(), "passkey_register_bind_phone_verify", strJ, null);
            }
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206528988")) {
            return (View) iSurgeon.surgeon$dispatch("-206528988", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131560787, (ViewGroup) null);
        viewInflate.setOnClickListener(new a());
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355716667")) {
            iSurgeon.surgeon$dispatch("1355716667", new Object[]{this});
            return;
        }
        super.onDestroyView();
        v1 v1Var = this.j;
        if (v1Var != null) {
            v1Var.cancel();
        }
        R2(null);
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2130722695")) {
            iSurgeon.surgeon$dispatch("-2130722695", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.k = (TextView) view.findViewById(2131368117);
        this.l = (TextView) view.findViewById(2131367594);
        this.m = (MobileNumberVerificationCodeView) view.findViewById(2131368268);
        this.o = (TextView) view.findViewById(2131362394);
        this.p = (RelativeLayout) view.findViewById(2131365209);
        this.n = (TextView) view.findViewById(2131367335);
        this.t = (ProgressBar) view.findViewById(2131365366);
        this.u = (TextView) view.findViewById(2131365208);
        this.w = (ImageView) view.findViewById(2131362287);
        this.x = (TextView) view.findViewById(2131362289);
        this.y = (LinearLayout) view.findViewById(2131362288);
        this.z = (TextView) view.findViewById(2131362286);
        this.v = (LinearLayout) view.findViewById(2131366894);
        this.q = (TextView) view.findViewById(2131368120);
        this.r = (TextView) view.findViewById(2131368121);
        this.s = (TextView) view.findViewById(2131367595);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "508746354")) {
            iSurgeon2.surgeon$dispatch("508746354", new Object[]{this});
        } else {
            this.v.setOnClickListener(new w1(this));
            this.m.setInputCompleteListener(new x1(this));
            this.l.setOnClickListener(new y1(this));
            this.s.setOnClickListener(new z1(this));
            this.o.setOnClickListener(new a2(this));
            this.p.setOnClickListener(new b2(this));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2143338491")) {
            iSurgeon3.surgeon$dispatch("2143338491", new Object[]{this});
        } else {
            if (this.i.bindType == 1) {
                this.h = 4;
                this.k.setVisibility(0);
                this.q.setVisibility(8);
                this.r.setVisibility(8);
                this.s.setVisibility(8);
                this.l.setVisibility(0);
                this.k.setText(Q2(getResources().getString(2131887822), this.i.account));
            } else {
                this.h = 6;
                this.k.setVisibility(8);
                this.q.setVisibility(0);
                this.r.setVisibility(0);
                this.s.setVisibility(0);
                this.l.setVisibility(8);
                this.q.setText(Q2(com.aidc.immortal.a.a.getString(2131891044) + " {0}", this.i.account));
            }
            this.m.setEditNumber(this.h);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-567435029")) {
                iSurgeon4.surgeon$dispatch("-567435029", new Object[]{this});
            } else {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1250988031")) {
                    iSurgeon5.surgeon$dispatch("1250988031", new Object[]{this, 60000L});
                } else {
                    this.j = new v1(this);
                }
                this.j.start();
            }
            this.n.setVisibility(8);
            this.m.changeAllEditTextBackground(getResources().getDrawable(2131234296));
            this.p.setEnabled(false);
            this.p.setBackgroundResource(2131234162);
            this.m.clearInputContent();
            EditText editText = this.m.getEditText();
            editText.setFocusable(true);
            editText.requestFocus();
            this.u.setText(com.aidc.immortal.a.a.getString(2131891133));
            if ("KR".equals(tg0.e.q().g())) {
                this.x.setTextColor(getResources().getColor(2131101002));
                this.w.setImageDrawable(getResources().getDrawable(2131234048));
                this.y.setBackgroundColor(getResources().getColor(2131101003));
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1692437619")) {
            iSurgeon6.surgeon$dispatch("-1692437619", new Object[]{this});
        } else if (com.aliexpress.sky.user.util.b0.i()) {
            this.z.setText(2131888393);
        }
        com.aliexpress.sky.user.util.x.c(view);
    }
}
