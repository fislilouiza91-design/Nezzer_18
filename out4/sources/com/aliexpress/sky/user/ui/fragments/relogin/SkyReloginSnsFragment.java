package com.aliexpress.sky.user.ui.fragments.relogin;

import aj1.j;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.api.d;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.k;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.sky.user.util.c0;
import com.aliexpress.sky.user.util.y;
import com.aliexpress.sky.user.widgets.SkyTextView;
import com.facebook.AccessToken;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.text.MessageFormat;
import java.util.HashMap;
import ke.i;
import q61.g;
import q61.h;
import x61.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyReloginSnsFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String i;
    public String j;
    public String k;
    public TextView m;
    public ReloginConfig n;
    public b o;
    public ConstraintLayout p;
    public RoundImageView q;
    public AppCompatTextView r;
    public RelativeLayout s;
    public RelativeLayout t;
    public SkyTextView u;
    public AppCompatTextView v;
    public tl.b h = null;
    public final io.reactivex.disposables.a l = new io.reactivex.disposables.a();

    public class a implements tl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HashMap a;
        public final /* synthetic */ String b;
        public final /* synthetic */ View c;

        public a(HashMap map, String str, View view) {
            this.a = map;
            this.b = str;
            this.c = view;
        }

        public final void a(LoginErrorInfo loginErrorInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1560162864")) {
                iSurgeon.surgeon$dispatch("1560162864", new Object[]{this, loginErrorInfo});
                return;
            }
            HashMap map = new HashMap();
            if (loginErrorInfo != null) {
                map.put("errCode", String.valueOf(loginErrorInfo.err_code));
                map.put("errMsg", loginErrorInfo.err_msg);
            }
            String str = this.b;
            map.put("snsType", str);
            SkyReloginSnsFragment skyReloginSnsFragment = SkyReloginSnsFragment.this;
            c0.e(skyReloginSnsFragment.getPage(), "AEMember_Relogin_Sns_Login_Fail", map);
            this.c.setEnabled(true);
            Fragment parentFragment = skyReloginSnsFragment.getParentFragment();
            if (parentFragment != null) {
                y.f(skyReloginSnsFragment.getActivity(), loginErrorInfo, parentFragment.getTag(), skyReloginSnsFragment.getPage());
            }
            tl.b bVar = skyReloginSnsFragment.h;
            if (bVar != null) {
                bVar.a(loginErrorInfo);
            }
            l.e("ReloginSnsFragment", "SnsAuth Failed, Type: " + str, new Object[0]);
        }

        public final void b(SnsLoginInfo snsLoginInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1419949174")) {
                iSurgeon.surgeon$dispatch("1419949174", new Object[]{this, snsLoginInfo});
                return;
            }
            HashMap map = new HashMap();
            HashMap map2 = this.a;
            String str = this.b;
            map2.put("snsType", str);
            SkyReloginSnsFragment skyReloginSnsFragment = SkyReloginSnsFragment.this;
            c0.e(skyReloginSnsFragment.getPage(), "AEMember_Relogin_Sns_Login_Success", map);
            this.c.setEnabled(true);
            l.a("ReloginSnsFragment", "SnsAuthType: " + str + "onLoginSuccess, Info: " + snsLoginInfo, new Object[0]);
            tl.b bVar = skyReloginSnsFragment.h;
            if (bVar != null) {
                bVar.b(snsLoginInfo);
            }
            skyReloginSnsFragment.getContext().getSharedPreferences("SnsTypeStorage", 0).edit().putString("lastLoginSnsType", str).apply();
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "682622988")) {
                iSurgeon.surgeon$dispatch("682622988", new Object[]{this});
                return;
            }
            HashMap map = new HashMap();
            String str = this.b;
            map.put("snsType", str);
            SkyReloginSnsFragment skyReloginSnsFragment = SkyReloginSnsFragment.this;
            c0.e(skyReloginSnsFragment.getPage(), "AEMember_Relogin_Sns_Login_Cancel", map);
            this.c.setEnabled(true);
            tl.b bVar = skyReloginSnsFragment.h;
            if (bVar != null) {
                bVar.onLoginCancel();
            }
            l.a("ReloginSnsFragment", d.b(str, "onLoginCancel"), new Object[0]);
        }
    }

    public class b implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "920439910")) {
                    iSurgeon.surgeon$dispatch("920439910", new Object[]{this});
                    return;
                }
                String str = this.a;
                if (TextUtils.isEmpty(str) || !str.contains("AEMemberTermAndConditionsWebVCUserConfirmed")) {
                    return;
                }
                z0.d dVarC = z0.d.c();
                b bVar = b.this;
                dVarC.f(SkyReloginSnsFragment.this.o);
                SkyReloginSnsFragment skyReloginSnsFragment = SkyReloginSnsFragment.this;
                if (skyReloginSnsFragment.getActivity() != null) {
                    skyReloginSnsFragment.Q2(skyReloginSnsFragment.t, false, skyReloginSnsFragment.n.snsType);
                    c.a.b(str);
                }
            }
        }

        public b() {
        }

        public final z0.c onEvent(int i, z0.a aVar, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "340100305")) {
                return (z0.c) iSurgeon.surgeon$dispatch("340100305", new Object[]{this, Integer.valueOf(i), aVar, objArr});
            }
            if (i != 3005 || objArr.length <= 0) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            SkyReloginSnsFragment.this.a.post(new a((String) obj));
            return null;
        }
    }

    public static SkyReloginSnsFragment P2(Bundle bundle, tl.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1477218930")) {
            return (SkyReloginSnsFragment) iSurgeon.surgeon$dispatch("1477218930", new Object[]{bundle, bVar});
        }
        SkyReloginSnsFragment skyReloginSnsFragment = new SkyReloginSnsFragment();
        skyReloginSnsFragment.setArguments(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-843496577")) {
            iSurgeon2.surgeon$dispatch("-843496577", new Object[]{skyReloginSnsFragment, bVar});
            return skyReloginSnsFragment;
        }
        skyReloginSnsFragment.h = bVar;
        return skyReloginSnsFragment;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    public final void O2() {
        FragmentActivity activity;
        String string;
        byte b2 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093879814")) {
            iSurgeon.surgeon$dispatch("-1093879814", new Object[]{this});
            return;
        }
        if (getActivity() == null) {
            return;
        }
        this.s.setVisibility(8);
        this.v.setVisibility(8);
        this.m.setVisibility(8);
        this.p.setVisibility(0);
        ReloginConfig reloginConfig = this.n;
        if (reloginConfig != null && !TextUtils.isEmpty(reloginConfig.portraitUrl)) {
            this.q.load(this.n.portraitUrl);
        }
        ReloginConfig reloginConfig2 = this.n;
        this.r.setText((reloginConfig2 == null || TextUtils.isEmpty(reloginConfig2.firstName)) ? getActivity().getString(2131891066) : MessageFormat.format(getActivity().getString(2131891065), this.n.firstName));
        ReloginConfig reloginConfig3 = this.n;
        if (reloginConfig3 != null) {
            String str = reloginConfig3.snsType;
            this.k = str;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1288924046")) {
                string = (String) iSurgeon2.surgeon$dispatch("-1288924046", new Object[]{this, str});
            } else if (str != null && (activity = getActivity()) != null) {
                switch (str.hashCode()) {
                    case -1240244679:
                        if (!str.equals("google")) {
                            b2 = -1;
                        } else {
                            b2 = 0;
                        }
                        break;
                    case -1128905083:
                        if (!str.equals("klarna")) {
                            b2 = -1;
                        } else {
                            b2 = 1;
                        }
                        break;
                    case -916346253:
                        if (!str.equals("twitter")) {
                            b2 = -1;
                        }
                        break;
                    case 103438:
                        if (!str.equals("hms")) {
                            b2 = -1;
                        } else {
                            b2 = 3;
                        }
                        break;
                    case 3321844:
                        if (!str.equals("line")) {
                            b2 = -1;
                        } else {
                            b2 = 4;
                        }
                        break;
                    case 28903346:
                        if (!str.equals("instagram")) {
                            b2 = -1;
                        } else {
                            b2 = 5;
                        }
                        break;
                    case 101812419:
                        if (!str.equals("kakao")) {
                            b2 = -1;
                        } else {
                            b2 = 6;
                        }
                        break;
                    case 104593680:
                        if (!str.equals("naver")) {
                            b2 = -1;
                        } else {
                            b2 = 7;
                        }
                        break;
                    case 497130182:
                        if (!str.equals(AccessToken.DEFAULT_GRAPH_DOMAIN)) {
                            b2 = -1;
                        } else {
                            b2 = 8;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case 0:
                        string = activity.getString(2131891071);
                        break;
                    case 1:
                        string = activity.getString(2131887032);
                        break;
                    case 2:
                        string = activity.getString(2131891075);
                        break;
                    case 3:
                        string = activity.getString(2131891069);
                        break;
                    case 4:
                        string = activity.getString(2131886683);
                        break;
                    case 5:
                        string = activity.getString(2131891072);
                        break;
                    case 6:
                        string = activity.getString(2131886610);
                        break;
                    case 7:
                        string = activity.getString(2131886611);
                        break;
                    case 8:
                        string = activity.getString(2131891070);
                        break;
                    default:
                        string = activity.getString(2131891071);
                        break;
                }
            } else {
                string = null;
            }
            if (string != null) {
                this.u.setText(string);
                this.t.setVisibility(0);
                this.t.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.sku.widget.a(this, 7));
            } else {
                this.t.setVisibility(8);
            }
        } else {
            this.t.setVisibility(8);
        }
        c0.f("Relogin_Sign_In_With_Sns_Exposure", null);
        HashMap map = new HashMap();
        map.put("snsType", this.k);
        j.h(getPage(), "AEMember_Relogin_Sns_Exp", i.j(this, getSPM_B(), "snsexp", ""), map);
    }

    public final void Q2(View view, boolean z, String str) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1672207158")) {
            iSurgeon.surgeon$dispatch("1672207158", new Object[]{this, view, str, Boolean.valueOf(z)});
            return;
        }
        if (str == null) {
            return;
        }
        HashMap mapB = k.b("SnsType", str);
        if (z) {
            g gVarF = com.aliexpress.sky.user.manager.c0.g().f();
            if (gVarF != null) {
                gVarF.l(getPage(), mapB);
            }
            r61.b.p(str, c0.a(getPage()));
            mapB.put("snsType", str);
            c0.n(getPage(), "AEMember_Relogin_Sns_Clk", i.j(this, getSPM_B(), "snsclick", ""), mapB);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-114593249")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-114593249", new Object[]{this})).booleanValue();
            } else {
                try {
                    q61.b bVarA = com.aliexpress.sky.user.manager.c0.g().a();
                    String selectedCountryCode = getSelectedCountryCode();
                    String strB = com.aliexpress.sky.user.util.b.b();
                    String language = bVarA.m().getLanguage();
                    if (TextUtils.isEmpty(selectedCountryCode) || TextUtils.isEmpty(strB) || !strB.contains(selectedCountryCode)) {
                        zBooleanValue = false;
                    } else {
                        z0.d.c().a(this.o);
                        String str2 = "https://www.aliexpress.com/p/app-register-terms-conditions/index.html?countryCode=" + selectedCountryCode + "&locale=" + com.aliexpress.sky.user.util.k.a(language);
                        h hVarH = com.aliexpress.sky.user.manager.c0.g().h();
                        if (hVarH != null) {
                            hVarH.k(getActivity(), str2);
                        } else {
                            Intent intent = new Intent();
                            intent.setAction(CommonConstant.ACTION.HWID_SCHEME_URL);
                            intent.setData(Uri.parse(str2));
                            if (getActivity() != null && getActivity().getPackageManager() != null && intent.resolveActivity(getActivity().getPackageManager()) != null) {
                                getActivity().startActivity(intent);
                            }
                        }
                        zBooleanValue = true;
                    }
                } catch (Exception e) {
                    dm.j.a("SkyReloginSnsFragment_navToAgreement_error", e);
                }
            }
            if (zBooleanValue) {
                view.setEnabled(true);
                return;
            }
        }
        view.setEnabled(false);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            q61.k kVarJ = com.aliexpress.sky.user.manager.c0.g().j();
            HashMap map = new HashMap();
            if (str.equals("instagram") && kVarJ != null && kVarJ.o() != null && kVarJ.o().containsKey("forceShowEnglish")) {
                map.put("forceShowEnglish", (String) kVarJ.o().get("forceShowEnglish"));
            }
            String selectedCountryCode2 = getSelectedCountryCode();
            if (!TextUtils.isEmpty(this.i)) {
                map.put("invitationCode", this.i);
            }
            if (!TextUtils.isEmpty(this.j)) {
                map.put("invitationScenario", this.j);
            }
            if (!TextUtils.isEmpty(selectedCountryCode2)) {
                map.put(com.huawei.hms.support.feature.result.CommonConstant.KEY_COUNTRY_CODE, selectedCountryCode2);
            }
            pl.a.h().z(activity, str, map, new DefaultSnsContextProvider(getPage()), new a(mapB, str, view));
        }
    }

    public final void R2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-935350938")) {
            iSurgeon.surgeon$dispatch("-935350938", new Object[]{this});
        } else {
            z0.d.c().f(this.o);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1684760738") ? (String) iSurgeon.surgeon$dispatch("1684760738", new Object[]{this}) : "Relogin";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-159950090") ? (String) iSurgeon.surgeon$dispatch("-159950090", new Object[]{this}) : "relogin";
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391473653")) {
            iSurgeon.surgeon$dispatch("-391473653", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-282554284")) {
            iSurgeon2.surgeon$dispatch("-282554284", new Object[]{this});
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                TextUtils.isEmpty(intent.getStringExtra("scene"));
                this.i = intent.getStringExtra("invitationCode");
                this.j = intent.getStringExtra("invitationScenario");
            }
        }
        O2();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613648358")) {
            iSurgeon.surgeon$dispatch("613648358", new Object[]{this, configuration});
        } else {
            super.onConfigurationChanged(configuration);
            O2();
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1859775704")) {
            iSurgeon.surgeon$dispatch("-1859775704", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.n = arguments.getSerializable("relogin_key");
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "580866908")) {
            return (View) iSurgeon.surgeon$dispatch("580866908", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131560781, (ViewGroup) null);
        this.o = new b();
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627440024")) {
            iSurgeon.surgeon$dispatch("-627440024", new Object[]{this});
        } else {
            super.onDestroy();
            this.l.dispose();
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1199535107")) {
            iSurgeon.surgeon$dispatch("1199535107", new Object[]{this});
        } else {
            super.onDestroyView();
            z0.d.c().f(this.o);
        }
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805992895")) {
            iSurgeon.surgeon$dispatch("-805992895", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.p = view.findViewById(2131368218);
        this.q = view.findViewById(2131365774);
        this.r = view.findViewById(2131365775);
        this.s = (RelativeLayout) view.findViewById(2131365402);
        this.t = (RelativeLayout) view.findViewById(2131366060);
        this.u = (SkyTextView) view.findViewById(2131367892);
        this.m = (TextView) view.findViewById(2131368059);
        this.v = view.findViewById(2131368076);
    }
}
