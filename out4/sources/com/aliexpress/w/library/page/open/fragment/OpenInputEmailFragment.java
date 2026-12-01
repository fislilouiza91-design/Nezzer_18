package com.aliexpress.w.library.page.open.fragment;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.aliexpress.res.widget.dialog.ResultDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.headerimage.k;
import com.aliexpress.android.moduleaidetail.ui.headerimage.m;
import com.aliexpress.module.home.debug.j0;
import com.aliexpress.w.library.page.open.bean.OpenInputEmailPageData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import com.aliexpress.w.library.page.open.vm.SimpleViewModel;
import com.aliexpress.w.library.page.open.vm.v;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import hd1.w;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenInputEmailFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenInputEmailFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a r = new a();

    @Nullable
    public OpenInputEmailPageData n;
    public SimpleViewModel o;
    public w p;

    @NotNull
    public final SimpleRepository q = new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister");

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenInputEmailFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-621336139") ? (OpenInputEmailFragment) iSurgeon.surgeon$dispatch("-621336139", new Object[]{this}) : new OpenInputEmailFragment();
        }
    }

    public static void n3(OpenInputEmailFragment$initObserver$1 openInputEmailFragment$initObserver$1, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-621062594")) {
            iSurgeon.surgeon$dispatch("-621062594", new Object[]{openInputEmailFragment$initObserver$1, obj});
        } else {
            openInputEmailFragment$initObserver$1.invoke(obj);
        }
    }

    public static void o3(OpenInputEmailFragment$initObserver$2 openInputEmailFragment$initObserver$2, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183053091")) {
            iSurgeon.surgeon$dispatch("-183053091", new Object[]{openInputEmailFragment$initObserver$2, obj});
        } else {
            openInputEmailFragment$initObserver$2.invoke(obj);
        }
    }

    public static void p3(OpenInputEmailFragment openInputEmailFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059230020")) {
            iSurgeon.surgeon$dispatch("-1059230020", new Object[]{openInputEmailFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openInputEmailFragment, "this$0");
        w wVar = openInputEmailFragment.p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        if (wVar.d.correct()) {
            kotlin.jvm.internal.i.e(view, "it");
            openInputEmailFragment.m3(view);
            SimpleViewModel simpleViewModel = openInputEmailFragment.o;
            if (simpleViewModel == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            Pair pair = new Pair("currentPage", openInputEmailFragment.f3());
            OpenInputEmailPageData openInputEmailPageData = openInputEmailFragment.n;
            kotlin.jvm.internal.i.c(openInputEmailPageData);
            String countryCode = openInputEmailPageData.getCountryCode();
            if (countryCode == null) {
                countryCode = "";
            }
            Pair pair2 = new Pair("walletCountry", countryCode);
            w wVar2 = openInputEmailFragment.p;
            if (wVar2 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            simpleViewModel.V0(i0.i(new Pair[]{pair, pair2, new Pair("bizParams", new JSONObject(com.alibaba.global.payment.cards.d.a("emailAddress", wVar2.a.getCurrentStr())).toJSONString()), new Pair("extensions", openInputEmailFragment.Y2())}));
            String strJ = ke.i.j(openInputEmailFragment, openInputEmailFragment.getSPM_B(), "page_wallet_set_email_next", "Wallet_Set_Email_Next_click");
            String page = openInputEmailFragment.getPage();
            Map<String, String> kvMap = openInputEmailFragment.getKvMap();
            w wVar3 = openInputEmailFragment.p;
            if (wVar3 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            kvMap.put("Email", wVar3.a.getCurrentStr());
            l lVar = l.a;
            gd1.a.a(page, "Next_click", strJ, kvMap);
        }
    }

    public static void q3(OpenInputEmailFragment$initObserver$3 openInputEmailFragment$initObserver$3, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254956412")) {
            iSurgeon.surgeon$dispatch("254956412", new Object[]{openInputEmailFragment$initObserver$3, obj});
        } else {
            openInputEmailFragment$initObserver$3.invoke(obj);
        }
    }

    public static void r3(OpenInputEmailFragment openInputEmailFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852926520")) {
            iSurgeon.surgeon$dispatch("852926520", new Object[]{openInputEmailFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openInputEmailFragment, "this$0");
        w wVar = openInputEmailFragment.p;
        if (wVar != null) {
            wVar.a.setEnable(true);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }

    public static final void s3(final OpenInputEmailFragment openInputEmailFragment, OpenWalletData openWalletData) {
        openInputEmailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1094750015")) {
            iSurgeon.surgeon$dispatch("-1094750015", new Object[]{openInputEmailFragment, openWalletData});
            return;
        }
        openInputEmailFragment.M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status != 1) {
            if (status != 2) {
                openInputEmailFragment.K2().O0().j(openWalletData);
            }
        } else if (openWalletData.getDialogData() != null) {
            openInputEmailFragment.S2(openWalletData.getDialogData(), ResultDialog.DialogStatus.SUCCESS, new kv1.l<ResultDialog.DialogStatus, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$handleBindEmailResult$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ResultDialog.DialogStatus) obj);
                    return l.a;
                }

                public final void invoke(@NotNull ResultDialog.DialogStatus dialogStatus) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1813460640")) {
                        iSurgeon2.surgeon$dispatch("-1813460640", new Object[]{this, dialogStatus});
                    } else {
                        kotlin.jvm.internal.i.f(dialogStatus, "it");
                        this.this$0.finishActivity();
                    }
                }
            });
        } else {
            openInputEmailFragment.P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1783034716")) {
            iSurgeon.surgeon$dispatch("1783034716", new Object[]{this, view});
            return;
        }
        w wVarA = w.a(view);
        kotlin.jvm.internal.i.e(wVarA, "bind(root)");
        this.p = wVarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084777654")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2084777654", new Object[]{this})).intValue();
        }
        return 2131560054;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093155422")) {
            iSurgeon.surgeon$dispatch("1093155422", new Object[]{this});
            return;
        }
        super.H2();
        if (this.n == null) {
            return;
        }
        this.o = v.a(this, this.q);
        w wVar = this.p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData = this.n;
        kotlin.jvm.internal.i.c(openInputEmailPageData);
        wVar.f.setText(openInputEmailPageData.getTitle());
        w wVar2 = this.p;
        if (wVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData2 = this.n;
        kotlin.jvm.internal.i.c(openInputEmailPageData2);
        wVar2.g.setText(openInputEmailPageData2.getSubTitle());
        w wVar3 = this.p;
        if (wVar3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        String string = getString(2131891580);
        kotlin.jvm.internal.i.e(string, "getString(R.string.w_email_input_hint)");
        wVar3.a.setTopHint(string);
        w wVar4 = this.p;
        if (wVar4 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar4.a.setValidator(new ud1.a(), new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2124134457")) {
                    iSurgeon2.surgeon$dispatch("-2124134457", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                w wVar5 = this.this$0.p;
                if (wVar5 != null) {
                    wVar5.d.setUse(z);
                } else {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
            }
        });
        w wVar5 = this.p;
        if (wVar5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData3 = this.n;
        kotlin.jvm.internal.i.c(openInputEmailPageData3);
        wVar5.a.setMainHint(openInputEmailPageData3.getEmailAddress());
        t3();
        w wVar6 = this.p;
        if (wVar6 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData4 = this.n;
        kotlin.jvm.internal.i.c(openInputEmailPageData4);
        wVar6.d.setText(openInputEmailPageData4.getButtonText());
        w wVar7 = this.p;
        if (wVar7 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar7.d.setOnClickListener(new j0(this, 2));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-671132110")) {
            iSurgeon2.surgeon$dispatch("-671132110", new Object[]{this});
            return;
        }
        SimpleViewModel simpleViewModel = this.o;
        if (simpleViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        simpleViewModel.S0().f(this, new k(new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return l.a;
            }

            public final void invoke(Boolean bool) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1911305044")) {
                    iSurgeon3.surgeon$dispatch("-1911305044", new Object[]{this, bool});
                    return;
                }
                OpenInputEmailFragment openInputEmailFragment = this.this$0;
                kotlin.jvm.internal.i.e(bool, "it");
                openInputEmailFragment.showLoading(bool.booleanValue());
            }
        }, 1));
        SimpleViewModel simpleViewModel2 = this.o;
        if (simpleViewModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        simpleViewModel2.P0().f(this, new com.aliexpress.android.moduleaidetail.ui.headerimage.l(new kv1.l<SimpleViewModel.a, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SimpleViewModel.a) obj);
                return l.a;
            }

            public final void invoke(SimpleViewModel.a aVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1282332196")) {
                    iSurgeon3.surgeon$dispatch("-1282332196", new Object[]{this, aVar});
                    return;
                }
                this.this$0.R2(aVar.c(), null);
                OpenInputEmailFragment openInputEmailFragment = this.this$0;
                String strJ = ke.i.j(openInputEmailFragment, openInputEmailFragment.getSPM_B(), "page_wallet_set_email_error", "Wallet_Set_Email_Error_exp");
                String page = this.this$0.getPage();
                kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
                LinkedHashMap linkedHashMapS = i0.s(this.this$0.getKvMap());
                linkedHashMapS.put("errorCode", aVar.a());
                l lVar = l.a;
                gd1.a.b(page, "Error_exp", strJ, linkedHashMapS);
            }
        }, 2));
        SimpleViewModel simpleViewModel3 = this.o;
        if (simpleViewModel3 != null) {
            simpleViewModel3.T0().f(this, new m(new kv1.l<OpenWalletData, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OpenWalletData) obj);
                    return l.a;
                }

                public final void invoke(OpenWalletData openWalletData) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-912077118")) {
                        iSurgeon3.surgeon$dispatch("-912077118", new Object[]{this, openWalletData});
                        return;
                    }
                    OpenInputEmailFragment openInputEmailFragment = this.this$0;
                    kotlin.jvm.internal.i.e(openWalletData, "it");
                    OpenInputEmailFragment.s3(openInputEmailFragment, openWalletData);
                }
            }, 2));
        } else {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498375932")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("1498375932", new Object[]{this});
        }
        w wVar = this.p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = wVar.b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "binding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307460481")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("1307460481", new Object[]{this});
        }
        w wVar = this.p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = wVar.c;
        kotlin.jvm.internal.i.e(openWalletPageBar, "binding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "805515646") ? (String) iSurgeon.surgeon$dispatch("805515646", new Object[]{this}) : "email_input_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308702385")) {
            return (String) iSurgeon.surgeon$dispatch("-1308702385", new Object[]{this});
        }
        OpenInputEmailPageData openInputEmailPageData = this.n;
        return (openInputEmailPageData == null || (countryCode = openInputEmailPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        String emailAddress;
        String countryCode;
        String countryCode2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1545071406")) {
            return (Map) iSurgeon.surgeon$dispatch("-1545071406", new Object[]{this});
        }
        LinkedHashMap linkedHashMapS = i0.s(X2());
        OpenInputEmailPageData openInputEmailPageData = this.n;
        String str = "";
        if (openInputEmailPageData == null || (emailAddress = openInputEmailPageData.getEmailAddress()) == null) {
            emailAddress = "";
        }
        linkedHashMapS.put("defaultEmail", emailAddress);
        OpenInputEmailPageData openInputEmailPageData2 = this.n;
        if (openInputEmailPageData2 == null || (countryCode = openInputEmailPageData2.getCountryCode()) == null) {
            countryCode = "";
        }
        linkedHashMapS.put("walletCountry", countryCode);
        OpenInputEmailPageData openInputEmailPageData3 = this.n;
        if (openInputEmailPageData3 != null && (countryCode2 = openInputEmailPageData3.getCountryCode()) != null) {
            str = countryCode2;
        }
        linkedHashMapS.put("country", str);
        linkedHashMapS.putAll(super.getKvMap());
        return linkedHashMapS;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868363693") ? (String) iSurgeon.surgeon$dispatch("-1868363693", new Object[]{this}) : "Wallet_Set_Email";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1362342245") ? (String) iSurgeon.surgeon$dispatch("1362342245", new Object[]{this}) : "wallet_set_email";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1157104914")) {
            iSurgeon.surgeon$dispatch("1157104914", new Object[]{this});
            return;
        }
        w wVar = this.p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar.a.hideSoftKeyboard();
        ke.i.F(getPage(), "Back_click", getKvMap());
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483715865")) {
            iSurgeon.surgeon$dispatch("483715865", new Object[]{this});
        } else {
            ke.i.F(getPage(), "Exit_click", getKvMap());
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-793506877")) {
            iSurgeon.surgeon$dispatch("-793506877", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenInputEmailPageData openInputEmailPageData = (OpenInputEmailPageData) JSON.toJavaObject(jSONObject, OpenInputEmailPageData.class);
            if (openInputEmailPageData != null) {
                this.n = openInputEmailPageData;
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710517407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1710517407", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "775015180")) {
            iSurgeon.surgeon$dispatch("775015180", new Object[]{this});
        } else {
            super.onResume();
            t3();
        }
    }

    public final void t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087117543")) {
            iSurgeon.surgeon$dispatch("-1087117543", new Object[]{this});
            return;
        }
        w wVar = this.p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        String currentStr = wVar.a.getCurrentStr();
        if (!TextUtils.isEmpty(currentStr)) {
            OpenInputEmailPageData openInputEmailPageData = this.n;
            if (kotlin.jvm.internal.i.a(currentStr, openInputEmailPageData != null ? openInputEmailPageData.getEmailAddress() : null)) {
                w wVar2 = this.p;
                if (wVar2 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                wVar2.a.setEnable(false);
                w wVar3 = this.p;
                if (wVar3 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                wVar3.a.setFocusListener(new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$setEditText$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Boolean) obj).booleanValue());
                        return l.a;
                    }

                    public final void invoke(boolean z) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "489212310")) {
                            iSurgeon2.surgeon$dispatch("489212310", new Object[]{this, Boolean.valueOf(z)});
                            return;
                        }
                        w wVar4 = this.this$0.p;
                        if (wVar4 != null) {
                            wVar4.e.setVisibility(z ? 8 : 0);
                        } else {
                            kotlin.jvm.internal.i.o("binding");
                            throw null;
                        }
                    }
                });
                w wVar4 = this.p;
                if (wVar4 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                wVar4.e.setVisibility(0);
                w wVar5 = this.p;
                if (wVar5 != null) {
                    wVar5.e.setOnClickListener(new com.aliexpress.android.placeorder.ui.popup.d(this, 5));
                    return;
                } else {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
            }
        }
        w wVar6 = this.p;
        if (wVar6 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar6.e.setVisibility(8);
        w wVar7 = this.p;
        if (wVar7 != null) {
            wVar7.a.setEnable(true);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }
}
