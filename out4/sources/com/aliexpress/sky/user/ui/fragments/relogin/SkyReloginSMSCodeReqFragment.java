package com.aliexpress.sky.user.ui.fragments.relogin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeVerificationParam;
import com.alibaba.sky.auth.user.pojo.results.SMSLoginCodeRequestResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.manager.b0;
import com.aliexpress.sky.user.pojo.CountryItem;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.d0;
import com.aliexpress.sky.user.widgets.SkyEmailEditText;
import com.aliexpress.sky.user.widgets.SkyTextInputLayout;
import dm.j;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.List;
import ke.i;
import q61.b;
import v61.u;
import v61.v;
import v61.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyReloginSMSCodeReqFragment extends SkyBaseTrackFragment implements AdapterView.OnItemSelectedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Spinner h;
    public int i = 0;
    public SkyTextInputLayout j;
    public SkyEmailEditText k;
    public RelativeLayout l;
    public ProgressBar m;
    public TextView n;
    public RelativeLayout o;
    public AppCompatTextView p;
    public ConstraintLayout q;
    public RoundImageView r;
    public AppCompatTextView s;
    public ReloginConfig t;
    public CountryItem u;
    public SMSLoginCodeRequestResult v;
    public SkyReloginFrameFragment w;
    public boolean x;

    public static class a extends ArrayAdapter<CountryItem> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final LayoutInflater a;

        public a(@NonNull Context context, @NonNull List list) {
            super(context, 2131560805, list);
            this.a = LayoutInflater.from(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
        public final View getDropDownView(int i, @Nullable View view, @NonNull ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-324386715")) {
                return (View) iSurgeon.surgeon$dispatch("-324386715", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            if (view == null) {
                view = this.a.inflate(2131560804, (ViewGroup) null);
            }
            CountryItem item = getItem(i);
            if (item != null) {
                ImageView imageView = (ImageView) view.findViewById(2131364183);
                TextView textView = (TextView) view.findViewById(2131367228);
                imageView.setImageResource(item.countryResId);
                textView.setText("+" + item.countryNumber);
            }
            return view;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        public final View getView(int i, @Nullable View view, @NonNull ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "388775958")) {
                return (View) iSurgeon.surgeon$dispatch("388775958", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            if (view == null) {
                view = this.a.inflate(2131560805, (ViewGroup) null);
            }
            CountryItem item = getItem(i);
            if (item != null) {
                ((TextView) view.findViewById(2131366745)).setText("+" + item.countryNumber + "(" + item.countryCode.toUpperCase() + ")");
            }
            return view;
        }
    }

    public SkyReloginSMSCodeReqFragment() {
        new Handler(Looper.getMainLooper());
    }

    public static void O2(SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment, SMSCodeVerificationParam sMSCodeVerificationParam, String str) {
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966429316")) {
            iSurgeon.surgeon$dispatch("1966429316", new Object[]{skyReloginSMSCodeReqFragment, sMSCodeVerificationParam, str});
            return;
        }
        try {
            String string = skyReloginSMSCodeReqFragment.getString(2131891014);
            if (TextUtils.isEmpty(str)) {
                str2 = MessageFormat.format(skyReloginSMSCodeReqFragment.getString(2131891013), string);
            } else {
                str2 = MessageFormat.format(str + "  {0} >", string);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) str2);
            w wVar = new w(skyReloginSMSCodeReqFragment, sMSCodeVerificationParam);
            int iIndexOf = str2.indexOf(string);
            int length = string.length() + iIndexOf + 2;
            spannableStringBuilder.setSpan(wVar, iIndexOf, length, 34);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(skyReloginSMSCodeReqFragment.getResources().getColor(2131101010)), iIndexOf, length, 34);
            skyReloginSMSCodeReqFragment.j.setError(spannableStringBuilder);
            skyReloginSMSCodeReqFragment.j.setErrorMovementMethod(LinkMovementMethod.getInstance());
        } catch (Exception e) {
            l.d("ReloginSMSCodeReqFragment", e, new Object[0]);
            j.a("SkyReloginSMSCodeReqFragment_setAccountAbscentText_error", e);
        }
    }

    public static SkyReloginSMSCodeReqFragment Q2(Bundle bundle, SkyReloginFrameFragment skyReloginFrameFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693106923")) {
            return (SkyReloginSMSCodeReqFragment) iSurgeon.surgeon$dispatch("693106923", new Object[]{bundle, skyReloginFrameFragment});
        }
        SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment = new SkyReloginSMSCodeReqFragment();
        skyReloginSMSCodeReqFragment.setArguments(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "81478268")) {
            iSurgeon2.surgeon$dispatch("81478268", new Object[]{skyReloginSMSCodeReqFragment, skyReloginFrameFragment});
            return skyReloginSMSCodeReqFragment;
        }
        skyReloginSMSCodeReqFragment.w = skyReloginFrameFragment;
        return skyReloginSMSCodeReqFragment;
    }

    public final void P2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843449747")) {
            iSurgeon.surgeon$dispatch("-1843449747", new Object[]{this, str});
            return;
        }
        if (x.c(str)) {
            this.j.setErrorEnabled(false);
            return;
        }
        if (d0.d(str)) {
            this.j.setErrorEnabled(false);
            return;
        }
        this.j.setErrorEnabled(true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.j.setError(activity.getString(2131891017));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1691891916") ? (String) iSurgeon.surgeon$dispatch("1691891916", new Object[]{this}) : "Relogin";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "61116428") ? (String) iSurgeon.surgeon$dispatch("61116428", new Object[]{this}) : "relogin";
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037989685")) {
            iSurgeon.surgeon$dispatch("1037989685", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        this.h.setAdapter((SpinnerAdapter) new a(getContext(), b0.e().c()));
        this.h.setOnItemSelectedListener(this);
        this.h.setSelection(this.i);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1376232660")) {
            iSurgeon2.surgeon$dispatch("1376232660", new Object[]{this});
        } else {
            this.k.addFocusChangeListener(new u(this));
            this.l.setOnClickListener(new v(this));
            this.p.setOnClickListener(new com.aliexpress.sky.user.ui.newloginandregister.view.v(this, 3));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1052699536")) {
            iSurgeon3.surgeon$dispatch("1052699536", new Object[]{this});
            return;
        }
        if (getActivity() == null) {
            return;
        }
        this.x = false;
        ReloginConfig reloginConfig = this.t;
        if (reloginConfig != null && reloginConfig.loginType == 2 && ((d0.d(reloginConfig.accountName) && !TextUtils.isEmpty(this.t.countryNum)) || d0.c(this.t.accountName))) {
            this.x = true;
        }
        if (this.x) {
            this.o.setVisibility(8);
            this.n.setVisibility(8);
            String str = this.t.accountName;
            if (str != null && str.contains("-")) {
                int iIndexOf = this.t.accountName.indexOf(45) + 1;
                ReloginConfig reloginConfig2 = this.t;
                reloginConfig2.accountName = reloginConfig2.accountName.substring(iIndexOf);
            }
            this.k.setText(this.t.accountName);
            if (!TextUtils.isEmpty(this.t.portraitUrl)) {
                this.r.load(this.t.portraitUrl);
            }
            this.s.setText(!TextUtils.isEmpty(this.t.firstName) ? MessageFormat.format(getActivity().getString(2131891065), this.t.firstName) : getActivity().getString(2131891066));
            this.q.setVisibility(0);
        } else {
            this.q.setVisibility(8);
            this.o.setVisibility(0);
            this.t = null;
        }
        P2(this.k.getText().toString().trim());
        c0.f("Relogin_Sign_In_With_Sms_Code_Exposure", null);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131750590")) {
            iSurgeon.surgeon$dispatch("131750590", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.t = arguments.getSerializable("relogin_key");
        }
        List<CountryItem> listC = b0.e().c();
        b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
        int iD = b0.e().d(bVarA != null ? bVarA.getCountryCode() : "");
        if (iD < 0) {
            this.i = 0;
        } else {
            this.i = iD;
        }
        if (this.i < listC.size()) {
            this.u = listC.get(this.i);
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return;
        }
        TextUtils.isEmpty(intent.getStringExtra("scene"));
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-90881530") ? (View) iSurgeon.surgeon$dispatch("-90881530", new Object[]{this, layoutInflater, viewGroup, bundle}) : layoutInflater.inflate(2131560781, (ViewGroup) null);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116623255")) {
            iSurgeon.surgeon$dispatch("-116623255", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        List<CountryItem> listC = b0.e().c();
        if (i < 0 || i >= listC.size()) {
            return;
        }
        this.u = listC.get(i);
        this.i = i;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998632714")) {
            iSurgeon.surgeon$dispatch("-998632714", new Object[]{this, adapterView});
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424035205")) {
            iSurgeon.surgeon$dispatch("1424035205", new Object[]{this});
        } else {
            super.onResume();
        }
    }

    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1371243803")) {
            iSurgeon.surgeon$dispatch("1371243803", new Object[]{this, bundle});
        } else {
            super.onSaveInstanceState(bundle);
        }
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1146219479")) {
            iSurgeon.surgeon$dispatch("1146219479", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.h = (Spinner) view.findViewById(2131362986);
        this.o = (RelativeLayout) view.findViewById(2131365402);
        this.j = (SkyTextInputLayout) view.findViewById(2131366797);
        this.k = (SkyEmailEditText) view.findViewById(2131363294);
        this.q = view.findViewById(2131368218);
        this.r = view.findViewById(2131365774);
        this.s = view.findViewById(2131365775);
        this.l = (RelativeLayout) view.findViewById(2131366060);
        this.m = (ProgressBar) view.findViewById(2131365369);
        this.n = (TextView) view.findViewById(2131368059);
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131368076);
        this.p = appCompatTextViewFindViewById;
        if (this.t.accountHavePassword) {
            appCompatTextViewFindViewById.setVisibility(0);
        } else {
            appCompatTextViewFindViewById.setVisibility(8);
        }
        c0.g(getPage(), "AEMember_Relogin_SMS_Exp", i.j(this, getSPM_B(), "smsexp", ""), new HashMap());
    }
}
