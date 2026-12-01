package com.aliexpress.w.library.page.open.fragment;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.r0;
import com.aliexpress.android.moduleaidetail.ui.s0;
import com.aliexpress.android.moduleaidetail.ui.t0;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.PasswordVerifyData;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.page.open.vm.v;
import com.aliexpress.w.library.widget.CodeInputView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/PasswordVerifyFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPasswordVerifyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordVerifyFragment.kt\ncom/aliexpress/w/library/page/open/fragment/PasswordVerifyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
public final class PasswordVerifyFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a u = new a();
    public hd1.c p;
    public SimpleViewModel q;

    @Nullable
    public PasswordVerifyData s;
    public int t;
    public final int n = 6;
    public final int o = 3;

    @NotNull
    public final io.reactivex.disposables.a r = new io.reactivex.disposables.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final PasswordVerifyFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-298887803") ? (PasswordVerifyFragment) iSurgeon.surgeon$dispatch("-298887803", new Object[]{this}) : new PasswordVerifyFragment();
        }
    }

    public static void n3(PasswordVerifyFragment passwordVerifyFragment, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-16820746")) {
            iSurgeon.surgeon$dispatch("-16820746", new Object[]{passwordVerifyFragment, num});
            return;
        }
        kotlin.jvm.internal.i.f(passwordVerifyFragment, "this$0");
        if (num != null && num.intValue() == 2) {
            passwordVerifyFragment.showLoading(true);
        } else {
            passwordVerifyFragment.showLoading(false);
        }
    }

    public static void o3(PasswordVerifyFragment passwordVerifyFragment, SimpleViewModel.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430120070")) {
            iSurgeon.surgeon$dispatch("-1430120070", new Object[]{passwordVerifyFragment, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(passwordVerifyFragment, "this$0");
        passwordVerifyFragment.t++;
        hd1.c cVar = passwordVerifyFragment.p;
        if (cVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        cVar.a.clearCode();
        hd1.c cVar2 = passwordVerifyFragment.p;
        if (cVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        cVar2.a.setError(aVar.c());
        passwordVerifyFragment.v3(100, null);
        String strJ = ke.i.j(passwordVerifyFragment, passwordVerifyFragment.getSPM_B(), "page_wallet_risk_pw_challenge_eror", "wallet_risk_pw_challenge_eror_exp");
        String page = passwordVerifyFragment.getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        Map<String, String> kvMap = passwordVerifyFragment.getKvMap();
        kvMap.put("errorCode", "RETRY_LIMIT");
        l lVar = l.a;
        gd1.a.b(page, "error_exp", strJ, kvMap);
    }

    public static void p3(PasswordVerifyFragment passwordVerifyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1120963465")) {
            iSurgeon.surgeon$dispatch("-1120963465", new Object[]{passwordVerifyFragment});
            return;
        }
        kotlin.jvm.internal.i.f(passwordVerifyFragment, "this$0");
        hd1.c cVar = passwordVerifyFragment.p;
        if (cVar != null) {
            cVar.a.showSoftKeyboard();
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static void q3(PasswordVerifyFragment passwordVerifyFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "800584636")) {
            iSurgeon.surgeon$dispatch("800584636", new Object[]{passwordVerifyFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(passwordVerifyFragment, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1229801712")) {
            iSurgeon2.surgeon$dispatch("1229801712", new Object[]{passwordVerifyFragment});
        } else {
            PasswordVerifyData passwordVerifyData = passwordVerifyFragment.s;
            String linkUrl = passwordVerifyData != null ? passwordVerifyData.getLinkUrl() : null;
            if (linkUrl == null) {
                passwordVerifyFragment.finishActivity();
                Nav.d(passwordVerifyFragment.getContext()).z("https://m.aliexpress.com/app/w/update_password.htm?bizScene=forgot_payment_pwd&isForgot=true");
            } else {
                Nav.d(passwordVerifyFragment.getContext()).z(Uri.decode(linkUrl));
            }
        }
        hd1.c cVar = passwordVerifyFragment.p;
        if (cVar != null) {
            cVar.a.clearCode();
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static void r3(PasswordVerifyFragment passwordVerifyFragment, OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-455346237")) {
            iSurgeon.surgeon$dispatch("-455346237", new Object[]{passwordVerifyFragment, openWalletData});
            return;
        }
        kotlin.jvm.internal.i.f(passwordVerifyFragment, "this$0");
        kotlin.jvm.internal.i.e(openWalletData, "it");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1021854549")) {
            iSurgeon2.surgeon$dispatch("1021854549", new Object[]{passwordVerifyFragment, openWalletData});
            return;
        }
        passwordVerifyFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status == 1 || status == 3) {
            HashMap<String, String> map = new HashMap<>();
            JSONObject nextPageData = openWalletData.getNextPageData();
            map.put("token", nextPageData != null ? nextPageData.getString("token") : null);
            l lVar = l.a;
            passwordVerifyFragment.v3(101, map);
            passwordVerifyFragment.K2().O0().j(openWalletData);
        }
    }

    public static final void s3(PasswordVerifyFragment passwordVerifyFragment) {
        passwordVerifyFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200138503")) {
            iSurgeon.surgeon$dispatch("1200138503", new Object[]{passwordVerifyFragment});
            return;
        }
        hd1.c cVar = passwordVerifyFragment.p;
        if (cVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        String code = cVar.a.getCode();
        if (code == null || code.length() == 0) {
            return;
        }
        PasswordVerifyData passwordVerifyData = passwordVerifyFragment.s;
        String publicKey = passwordVerifyData != null ? passwordVerifyData.getPublicKey() : null;
        if (publicKey == null || publicKey.length() == 0) {
            return;
        }
        id1.c cVar2 = id1.c.a;
        PasswordVerifyData passwordVerifyData2 = passwordVerifyFragment.s;
        String publicKey2 = passwordVerifyData2 != null ? passwordVerifyData2.getPublicKey() : null;
        kotlin.jvm.internal.i.c(publicKey2);
        String strB = cVar2.b(code, publicKey2);
        SimpleViewModel simpleViewModel = passwordVerifyFragment.q;
        if (simpleViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        Pair pair = new Pair("currentPage", passwordVerifyFragment.f3());
        Pair pair2 = new Pair("encryptedPassword", strB);
        PasswordVerifyData passwordVerifyData3 = passwordVerifyFragment.s;
        Pair pair3 = new Pair("walletCountry", passwordVerifyData3 != null ? passwordVerifyData3.getCountryCode() : null);
        PasswordVerifyData passwordVerifyData4 = passwordVerifyFragment.s;
        Pair pair4 = new Pair("extendInfo", passwordVerifyData4 != null ? passwordVerifyData4.getExtendInfo() : null);
        PasswordVerifyData passwordVerifyData5 = passwordVerifyFragment.s;
        simpleViewModel.V0(i0.i(new Pair[]{pair, pair2, pair3, pair4, new Pair(FirebaseAnalytics.Param.ITEMS, passwordVerifyData5 != null ? passwordVerifyData5.getItems() : null)}));
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1028519308")) {
            iSurgeon.surgeon$dispatch("-1028519308", new Object[]{this, view});
            return;
        }
        hd1.c cVarA = hd1.c.a(view);
        kotlin.jvm.internal.i.e(cVarA, "bind(root)");
        this.p = cVarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018961310")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2018961310", new Object[]{this})).intValue();
        }
        return 2131558653;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543566778")) {
            iSurgeon.surgeon$dispatch("-1543566778", new Object[]{this});
            return;
        }
        super.H2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.q = InstrumentAPI.support(iSurgeon2, "-1069910450") ? (SimpleViewModel) iSurgeon2.surgeon$dispatch("-1069910450", new Object[]{this}) : v.a(this, new SimpleRepository("mtop.aliexpress.wallet.member.confirm.paymentPasswordVerify"));
        OpenWalletPageBar openWalletPageBarE3 = e3();
        Navigation navigation = new Navigation();
        navigation.setTitle(getResources().getString(2131886782));
        navigation.setCanBack(false);
        openWalletPageBarE3.setTitleBar(navigation);
        hd1.c cVar = this.p;
        if (cVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        CodeInputView.initCount$default(cVar.a, this.n, true, BitmapDescriptorFactory.HUE_RED, 4, null);
        hd1.c cVar2 = this.p;
        if (cVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        cVar2.a.setInputAction(new kv1.l<Integer, l>() { // from class: com.aliexpress.w.library.page.open.fragment.PasswordVerifyFragment$initData$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return l.a;
            }

            public final void invoke(int i2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1693901729")) {
                    iSurgeon3.surgeon$dispatch("-1693901729", new Object[]{this, Integer.valueOf(i2)});
                    return;
                }
                PasswordVerifyFragment passwordVerifyFragment = this.this$0;
                if (passwordVerifyFragment.t < passwordVerifyFragment.u3()) {
                    if (this.this$0.t3() == i2) {
                        PasswordVerifyFragment.s3(this.this$0);
                        PasswordVerifyFragment passwordVerifyFragment2 = this.this$0;
                        String strJ = ke.i.j(passwordVerifyFragment2, passwordVerifyFragment2.getSPM_B(), "page_wallet_risk_pw_challenge_next", "wallet_risk_pw_challenge_Next_click");
                        String page = this.this$0.getPage();
                        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
                        gd1.a.b(page, "Next_click", strJ, this.this$0.getKvMap());
                        return;
                    }
                    return;
                }
                PasswordVerifyFragment passwordVerifyFragment3 = this.this$0;
                hd1.c cVar3 = passwordVerifyFragment3.p;
                if (cVar3 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                cVar3.a.setError(passwordVerifyFragment3.getResources().getString(2131886786));
                PasswordVerifyFragment passwordVerifyFragment4 = this.this$0;
                String strJ2 = ke.i.j(passwordVerifyFragment4, passwordVerifyFragment4.getSPM_B(), "page_wallet_risk_pw_challenge_client_eror", "wallet_risk_pw_challenge_client_eror_exp");
                String page2 = this.this$0.getPage();
                kotlin.jvm.internal.i.e(strJ2, ModelConstant.SPM);
                Map<String, String> kvMap = this.this$0.getKvMap();
                kvMap.put("errorCode", "RETRY_LIMIT");
                l lVar = l.a;
                gd1.a.b(page2, "client_error_exp", strJ2, kvMap);
            }
        });
        hd1.c cVar3 = this.p;
        if (cVar3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        cVar3.a.postDelayed(new Runnable() { // from class: com.aliexpress.w.library.page.open.fragment.i
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        PasswordVerifyFragment.p3((PasswordVerifyFragment) this);
                        break;
                    case 1:
                        SelectCountryFragmentV2 selectCountryFragmentV2 = this;
                        selectCountryFragmentV2.d.requestFocus();
                        selectCountryFragmentV2.d.postDelayed(new ba0.b(selectCountryFragmentV2, 2), 100L);
                        break;
                    default:
                        com.aliexpress.app.launch.a.b(this);
                        break;
                }
            }
        }, 300L);
        hd1.c cVar4 = this.p;
        if (cVar4 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        cVar4.b.setOnClickListener(new com.aliexpress.adc.dev.devtools.pannel.c(this, 4));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1369174554")) {
            iSurgeon3.surgeon$dispatch("1369174554", new Object[]{this});
            return;
        }
        SimpleViewModel simpleViewModel = this.q;
        if (simpleViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        simpleViewModel.H0().f(this, new r0(this, 3));
        SimpleViewModel simpleViewModel2 = this.q;
        if (simpleViewModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        simpleViewModel2.T0().f(this, new s0(this, 2));
        SimpleViewModel simpleViewModel3 = this.q;
        if (simpleViewModel3 != null) {
            simpleViewModel3.P0().f(this, new t0(this, 3));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884958492")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-1884958492", new Object[]{this});
        }
        hd1.c cVar = this.p;
        if (cVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = cVar.c;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "binding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383413095")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-383413095", new Object[]{this});
        }
        hd1.c cVar = this.p;
        if (cVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = cVar.d;
        kotlin.jvm.internal.i.e(openWalletPageBar, "binding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1689439898") ? (String) iSurgeon.surgeon$dispatch("-1689439898", new Object[]{this}) : "password_verify_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment
    public final void finishActivity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "587588894")) {
            iSurgeon.surgeon$dispatch("587588894", new Object[]{this});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1930571367")) {
            return (String) iSurgeon.surgeon$dispatch("1930571367", new Object[]{this});
        }
        PasswordVerifyData passwordVerifyData = this.s;
        return (passwordVerifyData == null || (countryCode = passwordVerifyData.getCountryCode()) == null) ? "" : countryCode;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-68351941") ? (String) iSurgeon.surgeon$dispatch("-68351941", new Object[]{this}) : "wallet_risk_pw_challenge";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1328131709") ? (String) iSurgeon.surgeon$dispatch("1328131709", new Object[]{this}) : "wallet_risk_otp_challenge";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409882886")) {
            iSurgeon.surgeon$dispatch("-409882886", new Object[]{this});
            return;
        }
        ke.i.D(getPage(), "Back_click");
        hd1.c cVar = this.p;
        if (cVar != null) {
            cVar.a.hideSoftKeyboard();
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848265679")) {
            iSurgeon.surgeon$dispatch("-848265679", new Object[]{this});
        } else {
            ke.i.D(getPage(), "Exit_click");
            v3(0, null);
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406643627")) {
            iSurgeon.surgeon$dispatch("1406643627", new Object[]{this, jSONObject});
            return;
        }
        try {
            PasswordVerifyData passwordVerifyData = (PasswordVerifyData) JSON.toJavaObject(jSONObject, PasswordVerifyData.class);
            if (passwordVerifyData != null) {
                this.s = passwordVerifyData;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844526983")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1844526983", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140134383")) {
            iSurgeon.surgeon$dispatch("140134383", new Object[]{this});
        } else {
            super.onDestroy();
            this.r.d();
        }
    }

    public final int t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "996944927") ? ((Integer) iSurgeon.surgeon$dispatch("996944927", new Object[]{this})).intValue() : this.n;
    }

    public final int u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "867629125") ? ((Integer) iSurgeon.surgeon$dispatch("867629125", new Object[]{this})).intValue() : this.o;
    }

    public final void v3(int i, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2123176396")) {
            iSurgeon.surgeon$dispatch("2123176396", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("data", map);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setResult(i, intent);
        }
    }
}
