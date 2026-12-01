package com.aliexpress.w.library.page.open.fragment;

import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.d1;
import com.alibaba.aliexpress.android.search.core.pop.feedback.k;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.i0;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.page.open.bean.OpenWalletBindPageData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletBindPhoneDataSource;
import com.aliexpress.w.library.page.open.vm.j;
import com.aliexpress.w.library.widget.CountrySelectView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import hd1.x;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletBindPhoneFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OpenWalletBindPhoneFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a u = new a();

    @Nullable
    public k n;
    public j o;
    public x p;

    @Nullable
    public ud1.b r;

    @Nullable
    public OpenWalletBindPageData t;
    public final boolean q = true;

    @NotNull
    public final LinkedHashMap s = new LinkedHashMap();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenWalletBindPhoneFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2038510825") ? (OpenWalletBindPhoneFragment) iSurgeon.surgeon$dispatch("2038510825", new Object[]{this}) : new OpenWalletBindPhoneFragment();
        }
    }

    public static void n3(OpenWalletBindPhoneFragment openWalletBindPhoneFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551885052")) {
            iSurgeon.surgeon$dispatch("-1551885052", new Object[]{openWalletBindPhoneFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletBindPhoneFragment, "this$0");
        boolean zA = iVar.a.a();
        com.alibaba.arch.h hVar = iVar.a;
        if (zA) {
            String message = hVar.b;
            if (message == null) {
                Throwable th = hVar.c;
                message = th != null ? th.getMessage() : null;
            }
            openWalletBindPhoneFragment.R2(message, null);
            openWalletBindPhoneFragment.showLoading(false);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
            openWalletBindPhoneFragment.showLoading(true);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d)) {
            openWalletBindPhoneFragment.showLoading(false);
            OpenWalletData openWalletData = (OpenWalletData) iVar.b;
            if (openWalletData != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2045151071")) {
                    iSurgeon2.surgeon$dispatch("-2045151071", new Object[]{openWalletBindPhoneFragment, openWalletData});
                    return;
                }
                openWalletBindPhoneFragment.M2(openWalletData);
                int status = openWalletData.getStatus();
                if (status != 2) {
                    if (status != 3) {
                        openWalletBindPhoneFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
                        return;
                    } else {
                        openWalletBindPhoneFragment.K2().O0().j(openWalletData);
                        return;
                    }
                }
                openWalletBindPhoneFragment.x3(openWalletData.getMessage(), true);
                String strJ = ke.i.j(openWalletBindPhoneFragment, openWalletBindPhoneFragment.getSPM_B(), "Wallet_Activation_MobileNO_Error", "Wallet_Activation_MobileNO_Error_exp");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(openWalletBindPhoneFragment.s);
                String errorCode = openWalletData.getErrorCode();
                if (errorCode != null) {
                    linkedHashMap.put("errorCode", errorCode);
                }
                l lVar = l.a;
                gd1.a.a("OpenWallet", "Error_exp", strJ, openWalletBindPhoneFragment.h3(linkedHashMap));
            }
        }
    }

    public static void o3(OpenWalletBindPhoneFragment openWalletBindPhoneFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090650353")) {
            iSurgeon.surgeon$dispatch("1090650353", new Object[]{openWalletBindPhoneFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletBindPhoneFragment, "this$0");
        String strJ = ke.i.j(openWalletBindPhoneFragment, openWalletBindPhoneFragment.getSPM_B(), "page_wallet_activation_mobileno_edit", "Wallet_Activation_MobileNO_Page_Edit_click");
        String page = openWalletBindPhoneFragment.getPage();
        LinkedHashMap linkedHashMap = openWalletBindPhoneFragment.s;
        gd1.a.a(page, "Edit_click", strJ, linkedHashMap);
        gd1.a.a("OpenWallet", "Edit_click", strJ, openWalletBindPhoneFragment.h3(linkedHashMap));
        openWalletBindPhoneFragment.r3(false);
    }

    public static void p3(OpenWalletBindPhoneFragment openWalletBindPhoneFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2147381555")) {
            iSurgeon.surgeon$dispatch("2147381555", new Object[]{openWalletBindPhoneFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletBindPhoneFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        openWalletBindPhoneFragment.m3(view);
        openWalletBindPhoneFragment.y3();
    }

    public static final void q3(OpenWalletBindPhoneFragment openWalletBindPhoneFragment) {
        openWalletBindPhoneFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516720971")) {
            iSurgeon.surgeon$dispatch("-1516720971", new Object[]{openWalletBindPhoneFragment});
            return;
        }
        x xVar = openWalletBindPhoneFragment.p;
        if (xVar != null) {
            xVar.a.hideSoftKeyboard();
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637156530")) {
            iSurgeon.surgeon$dispatch("-637156530", new Object[]{this, view});
            return;
        }
        x xVarA = x.a(view);
        kotlin.jvm.internal.i.e(xVarA, "bind(root)");
        this.p = xVarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1429062972")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1429062972", new Object[]{this})).intValue();
        }
        return 2131560056;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        String str;
        String privacyAgreement;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "602086316")) {
            iSurgeon.surgeon$dispatch("602086316", new Object[]{this});
            return;
        }
        super.H2();
        if (this.t == null) {
            return;
        }
        this.o = v3();
        OpenWalletBindPageData openWalletBindPageData = this.t;
        kotlin.jvm.internal.i.c(openWalletBindPageData);
        String title = openWalletBindPageData.getTitle();
        OpenWalletBindPageData openWalletBindPageData2 = this.t;
        kotlin.jvm.internal.i.c(openWalletBindPageData2);
        String description = openWalletBindPageData2.getDescription();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1714552068")) {
            iSurgeon2.surgeon$dispatch("1714552068", new Object[]{this, title, description});
        } else {
            x xVar = this.p;
            if (xVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar.j.setText(title);
            x xVar2 = this.p;
            if (xVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar2.g.setText(description);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1284087841")) {
            iSurgeon3.surgeon$dispatch("-1284087841", new Object[]{this});
        } else {
            OpenWalletBindPageData openWalletBindPageData3 = this.t;
            if (openWalletBindPageData3 != null) {
                List<CountryConfig> countryConfigList = openWalletBindPageData3.getCountryConfigList();
                OpenWalletBindPageData openWalletBindPageData4 = this.t;
                kotlin.jvm.internal.i.c(openWalletBindPageData4);
                Map<String, AreaCodeConfig> phoneConfigMap = openWalletBindPageData4.getPhoneConfigMap();
                OpenWalletBindPageData openWalletBindPageData5 = this.t;
                kotlin.jvm.internal.i.c(openWalletBindPageData5);
                String country = openWalletBindPageData5.getCountry();
                OpenWalletBindPageData openWalletBindPageData6 = this.t;
                kotlin.jvm.internal.i.c(openWalletBindPageData6);
                String phonePrefixCode = openWalletBindPageData6.getPhonePrefixCode();
                OpenWalletBindPageData openWalletBindPageData7 = this.t;
                kotlin.jvm.internal.i.c(openWalletBindPageData7);
                String phone = openWalletBindPageData7.getPhone();
                if (countryConfigList != null && !countryConfigList.isEmpty() && phoneConfigMap != null && !phoneConfigMap.isEmpty()) {
                    CountryConfig countryConfigT3 = t3(country, countryConfigList);
                    if ((countryConfigT3 != null ? countryConfigT3.getAreaCodes() : null) != null) {
                        List<String> areaCodes = countryConfigT3.getAreaCodes();
                        kotlin.jvm.internal.i.c(areaCodes);
                        if (!areaCodes.isEmpty()) {
                            if (phonePrefixCode == null) {
                                List<String> areaCodes2 = countryConfigT3.getAreaCodes();
                                kotlin.jvm.internal.i.c(areaCodes2);
                                str = areaCodes2.get(0);
                            } else {
                                str = phonePrefixCode;
                            }
                            w3(phone, str, phoneConfigMap);
                        }
                    }
                    x xVar3 = this.p;
                    if (xVar3 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    xVar3.b.setData(countryConfigList, country);
                    x xVar4 = this.p;
                    if (xVar4 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    xVar4.d.setData(countryConfigT3 != null ? countryConfigT3.getAreaCodes() : null, phonePrefixCode);
                    x xVar5 = this.p;
                    if (xVar5 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    xVar5.b.setOnItemAction(new e(this, countryConfigList, phoneConfigMap));
                    x xVar6 = this.p;
                    if (xVar6 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    xVar6.d.setOnItemClick(new f(this, phoneConfigMap));
                    OpenWalletBindPageData openWalletBindPageData8 = this.t;
                    kotlin.jvm.internal.i.c(openWalletBindPageData8);
                    CharSequence buttonText = openWalletBindPageData8.getButtonText();
                    if (buttonText != null) {
                        x xVar7 = this.p;
                        if (xVar7 == null) {
                            kotlin.jvm.internal.i.o("mBinding");
                            throw null;
                        }
                        xVar7.f.setText(buttonText);
                    }
                    if (TextUtils.isEmpty(phone)) {
                        x xVar8 = this.p;
                        if (xVar8 == null) {
                            kotlin.jvm.internal.i.o("mBinding");
                            throw null;
                        }
                        xVar8.f.setUse(false);
                    } else {
                        r3(true);
                        x xVar9 = this.p;
                        if (xVar9 == null) {
                            kotlin.jvm.internal.i.o("mBinding");
                            throw null;
                        }
                        xVar9.f.setUse(true);
                    }
                }
            }
        }
        x xVar10 = this.p;
        if (xVar10 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar10.f.setOnClickListener(new com.aliexpress.android.aehome.page.b(this, 3));
        x xVar11 = this.p;
        if (xVar11 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar11.a.setErrorAction(new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment$initData$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$0(OpenWalletBindPhoneFragment openWalletBindPhoneFragment) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "161337229")) {
                    iSurgeon4.surgeon$dispatch("161337229", new Object[]{openWalletBindPhoneFragment});
                } else {
                    kotlin.jvm.internal.i.f(openWalletBindPhoneFragment, "this$0");
                    openWalletBindPhoneFragment.y3();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "283862550")) {
                    iSurgeon4.surgeon$dispatch("283862550", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                x xVar12 = this.this$0.p;
                if (xVar12 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                xVar12.f.setUse(z);
                this.this$0.x3(null, false);
                this.this$0.s3();
                OpenWalletBindPhoneFragment openWalletBindPhoneFragment = this.this$0;
                if (openWalletBindPhoneFragment.q && z) {
                    k kVar = new k(openWalletBindPhoneFragment, 2);
                    openWalletBindPhoneFragment.n = kVar;
                    openWalletBindPhoneFragment.postDelayed(kVar, 5000L);
                }
            }
        });
        OpenWalletBindPageData openWalletBindPageData9 = this.t;
        if (openWalletBindPageData9 != null && (privacyAgreement = openWalletBindPageData9.getPrivacyAgreement()) != null) {
            x xVar12 = this.p;
            if (xVar12 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar12.k.setText(Html.fromHtml(privacyAgreement));
            x xVar13 = this.p;
            if (xVar13 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            id1.b.a(xVar13.k, null, 62);
        }
        x xVar14 = this.p;
        if (xVar14 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar14.k.getText();
        x xVar15 = this.p;
        if (xVar15 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar15.h.setOnClickListener(new com.alibaba.aliexpresshd.home.splash.x(this, 7));
        x xVar16 = this.p;
        if (xVar16 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar16.b.setOnClick(new kv1.a<l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment$initData$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m20invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m20invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1404711781")) {
                    iSurgeon4.surgeon$dispatch("-1404711781", new Object[]{this});
                } else {
                    OpenWalletBindPhoneFragment.q3(this.this$0);
                }
            }
        });
        x xVar17 = this.p;
        if (xVar17 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar17.d.setOnClick(new kv1.a<l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment$initData$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m21invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m21invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1275629062")) {
                    iSurgeon4.surgeon$dispatch("-1275629062", new Object[]{this});
                } else {
                    OpenWalletBindPhoneFragment.q3(this.this$0);
                }
            }
        });
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "883744896")) {
            iSurgeon4.surgeon$dispatch("883744896", new Object[]{this});
            return;
        }
        j jVar = this.o;
        if (jVar != null) {
            jVar.O0().f(this, new i0(this, 1));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1928613494") ? (Map) iSurgeon.surgeon$dispatch("1928613494", new Object[]{this}) : this.s;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1134117901") ? (String) iSurgeon.surgeon$dispatch("-1134117901", new Object[]{this}) : "Wallet_Activation_MobileNO_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729863114")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("729863114", new Object[]{this});
        }
        x xVar = this.p;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = xVar.c;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-964900908") ? (String) iSurgeon.surgeon$dispatch("-964900908", new Object[]{this}) : "page_wallet_activation_mobileno";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903964941")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-903964941", new Object[]{this});
        }
        x xVar = this.p;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = xVar.e;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1050523340") ? (String) iSurgeon.surgeon$dispatch("1050523340", new Object[]{this}) : "phone_input_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113925057")) {
            return (String) iSurgeon.surgeon$dispatch("113925057", new Object[]{this});
        }
        x xVar = this.p;
        if (xVar != null) {
            return xVar.b.getCountry();
        }
        kotlin.jvm.internal.i.o("mBinding");
        throw null;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1918866848") ? (Map) iSurgeon.surgeon$dispatch("1918866848", new Object[]{this}) : h3(this.s);
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1623355999") ? (String) iSurgeon.surgeon$dispatch("-1623355999", new Object[]{this}) : "Wallet_Activation_MobileNO_Page";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "367646167") ? (String) iSurgeon.surgeon$dispatch("367646167", new Object[]{this}) : "wallet_activation_mobileno";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2092611219")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2092611219", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336141856")) {
            iSurgeon.surgeon$dispatch("-336141856", new Object[]{this});
            return;
        }
        x xVar = this.p;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar.a.hideSoftKeyboard();
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_activation_mobileno_page_back", "Wallet_Activation_MobileNO_Page_Back_click");
        gd1.a.a(getPage(), "Back_click", strJ, getKvMap());
        gd1.a.a("OpenWallet", "Back_click", strJ, h3(u3()));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437706251")) {
            iSurgeon.surgeon$dispatch("1437706251", new Object[]{this});
            return;
        }
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_activation_mobileno_page_exit", "Wallet_Activation_MobileNO_Page_Exit_click");
        gd1.a.a(getPage(), "Exit_click", strJ, getKvMap());
        gd1.a.a("OpenWallet", "Exit_click", strJ, h3(u3()));
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        String country;
        String phonePrefixCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276200815")) {
            iSurgeon.surgeon$dispatch("-276200815", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenWalletBindPageData openWalletBindPageData = (OpenWalletBindPageData) JSON.toJavaObject(jSONObject, OpenWalletBindPageData.class);
            if (openWalletBindPageData != null) {
                this.t = openWalletBindPageData;
                String phone = openWalletBindPageData.getPhone();
                LinkedHashMap linkedHashMap = this.s;
                if (phone != null) {
                    linkedHashMap.put("defaultPhoneNum", phone);
                }
                OpenWalletBindPageData openWalletBindPageData2 = this.t;
                if (openWalletBindPageData2 != null && (phonePrefixCode = openWalletBindPageData2.getPhonePrefixCode()) != null) {
                    linkedHashMap.put("defaultAreaCode", phonePrefixCode);
                }
                OpenWalletBindPageData openWalletBindPageData3 = this.t;
                if (openWalletBindPageData3 != null && (country = openWalletBindPageData3.getCountry()) != null) {
                    linkedHashMap.put("defaultCountry", country);
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "246209491")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("246209491", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618573133")) {
            iSurgeon.surgeon$dispatch("1618573133", new Object[]{this});
        } else {
            super.onPause();
            s3();
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283946074")) {
            iSurgeon.surgeon$dispatch("283946074", new Object[]{this});
            return;
        }
        super.onResume();
        x xVar = this.p;
        if (xVar != null) {
            xVar.l.requestFocus();
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void r3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "242741592")) {
            iSurgeon.surgeon$dispatch("242741592", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            x xVar = this.p;
            if (xVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar.h.setVisibility(0);
        } else {
            x xVar2 = this.p;
            if (xVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar2.h.setVisibility(8);
        }
        x xVar3 = this.p;
        if (xVar3 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        boolean z2 = !z;
        xVar3.d.setEnable(z2);
        x xVar4 = this.p;
        if (xVar4 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar4.a.setEnable(z2);
        x xVar5 = this.p;
        if (xVar5 != null) {
            CountrySelectView.setEnable$default(xVar5.b, z2, false, 2, null);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void s3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401649917")) {
            iSurgeon.surgeon$dispatch("-401649917", new Object[]{this});
            return;
        }
        k kVar = this.n;
        if (kVar != null) {
            removeCallbacks(kVar);
            this.n = null;
        }
    }

    public final CountryConfig t3(String str, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1810556305")) {
            return (CountryConfig) iSurgeon.surgeon$dispatch("1810556305", new Object[]{this, list, str});
        }
        if (str == null) {
            return (CountryConfig) list.get(0);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CountryConfig countryConfig = (CountryConfig) it.next();
            if (kotlin.jvm.internal.i.a(countryConfig.getCountryCode(), str)) {
                return countryConfig;
            }
        }
        return null;
    }

    public final Map<String, String> u3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58509102")) {
            return (Map) iSurgeon.surgeon$dispatch("-58509102", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        x xVar = this.p;
        if (xVar == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        linkedHashMap.put("areaCode", xVar.d.getText());
        x xVar2 = this.p;
        if (xVar2 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        linkedHashMap.put("phone", xVar2.a.getRealText().toString());
        linkedHashMap.putAll(this.s);
        return linkedHashMap;
    }

    @NotNull
    public j v3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-715565121") ? (j) iSurgeon.surgeon$dispatch("-715565121", new Object[]{this}) : (j) d1.a(this, new le1.a(new OpenWalletBindPhoneRepository(new OpenWalletBindPhoneDataSource()))).a(j.class);
    }

    public final void w3(String str, String str2, Map<String, AreaCodeConfig> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947149460")) {
            iSurgeon.surgeon$dispatch("947149460", new Object[]{this, str, str2, map});
            return;
        }
        AreaCodeConfig areaCodeConfig = map.get(str2);
        if (areaCodeConfig != null) {
            this.r = new ud1.b(areaCodeConfig.getMaxLen(), areaCodeConfig.getMinLen());
        }
        x xVar = this.p;
        if (xVar != null) {
            xVar.a.setMask(str, areaCodeConfig != null ? areaCodeConfig.getSeparatorMap() : null, areaCodeConfig != null ? areaCodeConfig.getPhonePlaceHolder() : null, this.r);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void x3(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573690579")) {
            iSurgeon.surgeon$dispatch("1573690579", new Object[]{this, Boolean.valueOf(z), str});
            return;
        }
        if (!z) {
            x xVar = this.p;
            if (xVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar.i.setText("");
            x xVar2 = this.p;
            if (xVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar2.i.setVisibility(4);
            x xVar3 = this.p;
            if (xVar3 != null) {
                xVar3.a.showError(false);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        x xVar4 = this.p;
        if (xVar4 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar4.f.setUse(false);
        x xVar5 = this.p;
        if (xVar5 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        if (TextUtils.isEmpty(xVar5.i.getText().toString())) {
            if (str != null) {
                x xVar6 = this.p;
                if (xVar6 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                xVar6.i.setText(str);
            } else {
                x xVar7 = this.p;
                if (xVar7 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                xVar7.i.setText(getResources().getString(2131886700));
            }
        }
        x xVar8 = this.p;
        if (xVar8 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        xVar8.i.setVisibility(0);
        x xVar9 = this.p;
        if (xVar9 != null) {
            xVar9.a.showError(true);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }

    public final void y3() {
        boolean zBooleanValue;
        Map map;
        String registerBizScene;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976548882")) {
            iSurgeon.surgeon$dispatch("-976548882", new Object[]{this});
            return;
        }
        s3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1457947818")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1457947818", new Object[]{this})).booleanValue();
        } else {
            x xVar = this.p;
            if (xVar == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            if (xVar.f.correct()) {
                zBooleanValue = false;
            } else {
                x3(null, true);
                zBooleanValue = true;
            }
        }
        if (zBooleanValue) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1618450971")) {
            map = (Map) iSurgeon3.surgeon$dispatch("-1618450971", new Object[]{this});
        } else {
            x xVar2 = this.p;
            if (xVar2 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            String text = xVar2.d.getText();
            x xVar3 = this.p;
            if (xVar3 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            CharSequence realText = xVar3.a.getRealText();
            x xVar4 = this.p;
            if (xVar4 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            String country = xVar4.b.getCountry();
            if (TextUtils.isEmpty(realText) || TextUtils.isEmpty(text) || TextUtils.isEmpty(country)) {
                map = null;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String jSONString = new JSONObject(kotlin.collections.i0.i(new Pair[]{new Pair("phonePrefixCode", text), new Pair("phone", realText.toString())})).toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "JSONObject(\n            …        )).toJSONString()");
                linkedHashMap.put("bizParams", jSONString);
                linkedHashMap.put("walletCountry", country);
                linkedHashMap.put("currentPage", f3());
                Navigation navigationC3 = c3();
                if (navigationC3 != null && (registerBizScene = navigationC3.getRegisterBizScene()) != null) {
                    linkedHashMap.put(OpenSourceData.BIZ_SCENE_URL, registerBizScene);
                }
                String strY2 = Y2();
                if (strY2 == null) {
                    strY2 = "";
                }
                linkedHashMap.put("extensions", strY2);
                map = linkedHashMap;
            }
        }
        if (map != null) {
            x xVar5 = this.p;
            if (xVar5 == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            xVar5.a.clearFocus();
            j jVar = this.o;
            if (jVar == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            jVar.P0().m(map);
            String strJ = ke.i.j(this, getSPM_B(), "page_wallet_activation_mobileno_next", "Wallet_Activation_MobileNO_Page_Next_click");
            String page = getPage();
            LinkedHashMap linkedHashMap2 = this.s;
            gd1.a.a(page, "Next_click", strJ, h3(linkedHashMap2));
            gd1.a.a("OpenWallet", "Next_click", strJ, h3(linkedHashMap2));
        }
    }
}
