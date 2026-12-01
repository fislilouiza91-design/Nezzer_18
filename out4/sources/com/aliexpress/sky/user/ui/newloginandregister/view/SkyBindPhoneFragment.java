package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import com.alibaba.sky.auth.user.pojo.BindPhoneParam;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.pojo.CountryItem;
import com.aliexpress.sky.user.ui.SkyVerifyActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.widgets.SkyEditTextForPhone;
import java.io.Serializable;
import java.text.MessageFormat;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyBindPhoneFragment extends SkyBaseTrackFragment implements AdapterView.OnItemSelectedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public BindPhoneParam h;
    public List<CountryItem> i;
    public RelativeLayout j;
    public ProgressBar k;
    public TextView l;
    public SkyEditTextForPhone m;
    public TextView n;
    public CountryItem o;
    public b71.a p;
    public Spinner q;
    public AppCompatSpinner r;
    public LinearLayout s;
    public TextView t;
    public int u = 0;
    public Handler v = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1505325403")) {
                iSurgeon.surgeon$dispatch("-1505325403", new Object[]{this});
                return;
            }
            SkyBindPhoneFragment skyBindPhoneFragment = SkyBindPhoneFragment.this;
            skyBindPhoneFragment.V2();
            skyBindPhoneFragment.m.onWarning();
            skyBindPhoneFragment.n.setText(this.a);
            skyBindPhoneFragment.n.setVisibility(0);
        }
    }

    public class b implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "815482176")) {
                iSurgeon.surgeon$dispatch("815482176", new Object[]{this, loginConfigs});
                return;
            }
            SkyBindPhoneFragment skyBindPhoneFragment = SkyBindPhoneFragment.this;
            if (skyBindPhoneFragment.isAdded()) {
                skyBindPhoneFragment.i = com.aliexpress.sky.user.manager.b0.e().c();
                skyBindPhoneFragment.U2();
                skyBindPhoneFragment.T2();
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1028760495")) {
                iSurgeon.surgeon$dispatch("1028760495", new Object[]{this});
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1627492536")) {
                iSurgeon.surgeon$dispatch("-1627492536", new Object[]{this});
                return;
            }
            SkyBindPhoneFragment skyBindPhoneFragment = SkyBindPhoneFragment.this;
            if (skyBindPhoneFragment.isAlive() || skyBindPhoneFragment.isAdded()) {
                skyBindPhoneFragment.V2();
                ToastUtil.b(com.aidc.immortal.a.a, 0, skyBindPhoneFragment.getString(2131886172));
            }
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "860020297")) {
                iSurgeon.surgeon$dispatch("860020297", new Object[]{this});
                return;
            }
            SkyBindPhoneFragment skyBindPhoneFragment = SkyBindPhoneFragment.this;
            skyBindPhoneFragment.W2();
            skyBindPhoneFragment.n.setVisibility(8);
            skyBindPhoneFragment.m.onEditing();
        }
    }

    public static void O2(SkyBindPhoneFragment skyBindPhoneFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065176740")) {
            iSurgeon.surgeon$dispatch("1065176740", new Object[]{skyBindPhoneFragment, str});
            return;
        }
        if (skyBindPhoneFragment.isAdded() && skyBindPhoneFragment.isAlive()) {
            try {
                Intent intent = new Intent(skyBindPhoneFragment.getHostActivity(), (Class<?>) SkyVerifyActivity.class);
                SMSCodeRequestParam sMSCodeRequestParam = new SMSCodeRequestParam();
                if (!com.aliexpress.service.utils.x.c(skyBindPhoneFragment.o.countryNumber) && !com.aliexpress.service.utils.x.c(skyBindPhoneFragment.m.getText())) {
                    sMSCodeRequestParam.cellphone = skyBindPhoneFragment.o.countryNumber + "-" + skyBindPhoneFragment.m.getText();
                    sMSCodeRequestParam.safeTicket = str;
                    sMSCodeRequestParam.isBind = true;
                    sMSCodeRequestParam.countryCode = skyBindPhoneFragment.h.countryCode;
                    intent.putExtra("verifyPhoneSMSLoginParam", (Serializable) sMSCodeRequestParam);
                    skyBindPhoneFragment.startActivity(intent);
                }
            } catch (Exception e) {
                dm.j.a("AeUserSdk_jumpToVerifyPage", e);
            }
        }
    }

    public static void P2(SkyBindPhoneFragment skyBindPhoneFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "690893959")) {
            iSurgeon.surgeon$dispatch("690893959", new Object[]{skyBindPhoneFragment});
        } else {
            skyBindPhoneFragment.v.post(new h(skyBindPhoneFragment));
        }
    }

    public static void Q2(SkyBindPhoneFragment skyBindPhoneFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1704133047")) {
            iSurgeon.surgeon$dispatch("-1704133047", new Object[]{skyBindPhoneFragment});
        } else {
            if (skyBindPhoneFragment.S2()) {
                return;
            }
            d61.e.b().b(new i(skyBindPhoneFragment));
        }
    }

    public static void R2(SkyBindPhoneFragment skyBindPhoneFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "739468310")) {
            iSurgeon.surgeon$dispatch("739468310", new Object[]{skyBindPhoneFragment});
        } else {
            if (skyBindPhoneFragment.S2()) {
                return;
            }
            d61.e.b().b(new j(skyBindPhoneFragment));
        }
    }

    public final boolean S2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040873112")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2040873112", new Object[]{this})).booleanValue();
        }
        if (k61.o.c().k()) {
            return false;
        }
        this.v.post(new c());
        return true;
    }

    public final void T2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1811224870")) {
            iSurgeon.surgeon$dispatch("1811224870", new Object[]{this});
            return;
        }
        List<CountryItem> list = this.i;
        if (list == null || list.size() == 0) {
            return;
        }
        BindPhoneParam bindPhoneParam = this.h;
        int iD = (bindPhoneParam == null || !com.aliexpress.service.utils.x.f(bindPhoneParam.countryCode)) ? com.aliexpress.sky.user.manager.b0.e().d(tg0.e.q().g()) : com.aliexpress.sky.user.manager.b0.e().d(bindPhoneParam.countryCode);
        if (iD < 0) {
            this.u = com.aliexpress.sky.user.manager.b0.e().d("US");
        } else {
            this.u = iD;
        }
        if (this.u < 0) {
            this.u = 0;
        }
        if (this.u < this.i.size()) {
            this.o = this.i.get(this.u);
        }
        if (com.aliexpress.sky.user.util.b0.i()) {
            this.r.setSelection(this.u);
        } else {
            this.q.setSelection(this.u);
        }
    }

    public final void U2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451300670")) {
            iSurgeon.surgeon$dispatch("1451300670", new Object[]{this});
            return;
        }
        List<CountryItem> list = this.i;
        if (list == null || list.size() == 0 || getContext() == null) {
            return;
        }
        this.p = new b71.a(getContext(), 2131560805, this.i);
        if (com.aliexpress.sky.user.util.b0.i()) {
            this.r.setAdapter(this.p);
            this.r.setOnItemSelectedListener(this);
        } else {
            this.q.setAdapter((SpinnerAdapter) this.p);
            this.q.setOnItemSelectedListener(this);
        }
    }

    public final void V2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "714189504")) {
            iSurgeon.surgeon$dispatch("714189504", new Object[]{this});
            return;
        }
        this.j.setEnabled(false);
        this.k.setVisibility(8);
        BindPhoneParam bindPhoneParam = this.h;
        if (bindPhoneParam == null || (str = bindPhoneParam.countryCode) == null || "KR".equals(str)) {
            this.j.setBackgroundResource(2131234175);
        } else {
            this.j.setBackgroundResource(2131234162);
        }
        this.l.setVisibility(0);
    }

    public final void W2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1383216511")) {
            iSurgeon.surgeon$dispatch("1383216511", new Object[]{this});
            return;
        }
        this.j.setEnabled(true);
        this.k.setVisibility(8);
        BindPhoneParam bindPhoneParam = this.h;
        if (bindPhoneParam == null || (str = bindPhoneParam.countryCode) == null || "KR".equals(str)) {
            this.j.setBackgroundResource(2131234163);
        } else {
            this.j.setBackgroundResource(2131234149);
        }
        this.l.setVisibility(0);
    }

    public final void X2() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1553703956")) {
            iSurgeon.surgeon$dispatch("-1553703956", new Object[]{this});
            return;
        }
        this.j.setEnabled(false);
        this.k.setVisibility(0);
        BindPhoneParam bindPhoneParam = this.h;
        if (bindPhoneParam == null || (str = bindPhoneParam.countryCode) == null || "KR".equals(str)) {
            this.j.setBackgroundResource(2131234163);
        } else {
            this.j.setBackgroundResource(2131234149);
        }
        this.l.setVisibility(8);
    }

    public final void Y2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073121117")) {
            iSurgeon.surgeon$dispatch("-2073121117", new Object[]{this, str});
        } else if (isAdded() && isAlive()) {
            this.v.post(new a(str));
        }
    }

    public final void Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1970807080")) {
            iSurgeon.surgeon$dispatch("-1970807080", new Object[]{this});
        } else {
            this.v.post(new d());
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1933715802") ? (String) iSurgeon.surgeon$dispatch("-1933715802", new Object[]{this}) : "Login_Phone_SMS_Bind";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416696686")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("416696686", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // s61.e
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1900857952")) {
            return (View) iSurgeon.surgeon$dispatch("1900857952", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131560747, (ViewGroup) null);
        this.q = (Spinner) viewInflate.findViewById(2131365397);
        this.m = (SkyEditTextForPhone) viewInflate.findViewById(2131361902);
        this.j = (RelativeLayout) viewInflate.findViewById(2131365209);
        this.k = (ProgressBar) viewInflate.findViewById(2131365366);
        this.n = (TextView) viewInflate.findViewById(2131365401);
        this.l = (TextView) viewInflate.findViewById(2131365208);
        this.s = (LinearLayout) viewInflate.findViewById(2131366895);
        TextView textView2 = (TextView) viewInflate.findViewById(2131362344);
        TextView textView3 = (TextView) viewInflate.findViewById(2131367092);
        BindPhoneParam bindPhoneParam = this.h;
        if (bindPhoneParam != null && SkyConfigManager.l().h(bindPhoneParam.countryCode)) {
            LinearLayout linearLayout = this.s;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setText(2131887064);
            }
            if (textView3 != null) {
                textView3.setText(2131887065);
            }
        }
        this.t = (TextView) viewInflate.findViewById(2131367091);
        this.i = com.aliexpress.sky.user.manager.b0.e().c();
        this.r = viewInflate.findViewById(2131365398);
        this.l.setText(2131890535);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "476921297")) {
            iSurgeon2.surgeon$dispatch("476921297", new Object[]{this});
        } else if (com.aliexpress.sky.user.util.b0.i()) {
            this.q.setVisibility(8);
            this.r.setVisibility(0);
        } else {
            this.q.setVisibility(0);
            this.r.setVisibility(8);
        }
        List<CountryItem> list = this.i;
        if (list == null || list.isEmpty()) {
            SkyConfigManager.l().r(true, new b());
        } else {
            U2();
            T2();
        }
        V2();
        TextView textView4 = this.t;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "700227435")) {
            iSurgeon3.surgeon$dispatch("700227435", new Object[]{this, textView4});
        } else if (bindPhoneParam == null || (str = bindPhoneParam.countryCode) == null || !"KR".equals(str) || (textView = this.t) == null) {
            String string = getString(2131891130);
            String string2 = getString(2131891131);
            String str2 = MessageFormat.format(string, string2);
            int iIndexOf = str2.indexOf(string2);
            int length = string2.length() + iIndexOf;
            if (iIndexOf == -1) {
                textView4.setText(string);
                com.aliexpress.sky.user.util.c0.o("PasskeySetting", "loadIntroFailed", null);
            } else if (bindPhoneParam != null) {
                String strD = com.aliexpress.sky.user.util.b0.d(bindPhoneParam.countryCode);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
                spannableStringBuilder.setSpan(new com.aliexpress.sky.user.ui.newloginandregister.view.d(this, strD), iIndexOf, length, 34);
                textView4.setText(spannableStringBuilder);
                textView4.setMovementMethod(LinkMovementMethod.getInstance());
            }
        } else {
            textView.setVisibility(8);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-187582096")) {
            iSurgeon4.surgeon$dispatch("-187582096", new Object[]{this});
        } else {
            this.m.setInputListener(new e(this));
            this.j.setOnClickListener(new f(this));
            this.s.setOnClickListener(new g(this));
        }
        com.aliexpress.sky.user.util.c0.h(getPage(), "bind_phone_exp", androidx.appcompat.widget.k.b("Type", "sns_register"));
        com.aliexpress.sky.user.util.x.c(viewInflate);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172009137")) {
            iSurgeon.surgeon$dispatch("-172009137", new Object[]{this, adapterView, view, Integer.valueOf(i), Long.valueOf(j)});
            return;
        }
        List<CountryItem> list = this.i;
        if (list == null || list.size() == 0 || i < 0 || i >= this.i.size()) {
            return;
        }
        this.o = this.i.get(i);
        this.u = i;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2131329372")) {
            iSurgeon.surgeon$dispatch("2131329372", new Object[]{this, adapterView});
        }
    }
}
