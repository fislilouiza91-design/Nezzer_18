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

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final a f40641r = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public OpenInputEmailPageData f40642n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SimpleViewModel f40643o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public w f40644p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final SimpleRepository f40645q = new SimpleRepository("mtop.aliexpress.wallet.portal.asyncRegister");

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

    public static void p3(OpenInputEmailFragment this$0, View it) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1059230020")) {
            iSurgeon.surgeon$dispatch("-1059230020", new Object[]{this$0, it});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        w wVar = this$0.f40644p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        if (wVar.f54860d.correct()) {
            kotlin.jvm.internal.i.e(it, "it");
            this$0.m3(it);
            SimpleViewModel simpleViewModel = this$0.f40643o;
            if (simpleViewModel == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            Pair pair = new Pair("currentPage", this$0.f3());
            OpenInputEmailPageData openInputEmailPageData = this$0.f40642n;
            kotlin.jvm.internal.i.c(openInputEmailPageData);
            String countryCode = openInputEmailPageData.getCountryCode();
            if (countryCode == null) {
                countryCode = "";
            }
            Pair pair2 = new Pair("walletCountry", countryCode);
            w wVar2 = this$0.f40644p;
            if (wVar2 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            simpleViewModel.V0(i0.i(pair, pair2, new Pair("bizParams", new JSONObject((Map<String, Object>) com.alibaba.global.payment.cards.d.a("emailAddress", wVar2.f54857a.getCurrentStr())).toJSONString()), new Pair("extensions", this$0.Y2())));
            String strJ = ke.i.j(this$0, this$0.getSPM_B(), "page_wallet_set_email_next", "Wallet_Set_Email_Next_click");
            String page = this$0.getPage();
            Map<String, String> kvMap = this$0.getKvMap();
            w wVar3 = this$0.f40644p;
            if (wVar3 == null) {
                kotlin.jvm.internal.i.o("binding");
                throw null;
            }
            kvMap.put("Email", wVar3.f54857a.getCurrentStr());
            l lVar = l.f58020a;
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

    public static void r3(OpenInputEmailFragment this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "852926520")) {
            iSurgeon.surgeon$dispatch("852926520", new Object[]{this$0, view});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        w wVar = this$0.f40644p;
        if (wVar != null) {
            wVar.f54857a.setEnable(true);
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

                @Override // kv1.l
                public /* bridge */ /* synthetic */ l invoke(ResultDialog.DialogStatus dialogStatus) {
                    invoke2(dialogStatus);
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull ResultDialog.DialogStatus it) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1813460640")) {
                        iSurgeon2.surgeon$dispatch("-1813460640", new Object[]{this, it});
                    } else {
                        kotlin.jvm.internal.i.f(it, "it");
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
        this.f40644p = wVarA;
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
        int i12 = 2;
        int i13 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093155422")) {
            iSurgeon.surgeon$dispatch("1093155422", new Object[]{this});
            return;
        }
        super.H2();
        if (this.f40642n == null) {
            return;
        }
        this.f40643o = v.a(this, this.f40645q);
        w wVar = this.f40644p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData = this.f40642n;
        kotlin.jvm.internal.i.c(openInputEmailPageData);
        wVar.f54862f.setText(openInputEmailPageData.getTitle());
        w wVar2 = this.f40644p;
        if (wVar2 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData2 = this.f40642n;
        kotlin.jvm.internal.i.c(openInputEmailPageData2);
        wVar2.f54863g.setText(openInputEmailPageData2.getSubTitle());
        w wVar3 = this.f40644p;
        if (wVar3 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        String string = getString(2131891580);
        kotlin.jvm.internal.i.e(string, "getString(R.string.w_email_input_hint)");
        wVar3.f54857a.setTopHint(string);
        w wVar4 = this.f40644p;
        if (wVar4 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar4.f54857a.setValidator(new ud1.a(), new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initData$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return l.f58020a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2124134457")) {
                    iSurgeon2.surgeon$dispatch("-2124134457", new Object[]{this, Boolean.valueOf(z12)});
                    return;
                }
                w wVar5 = this.this$0.f40644p;
                if (wVar5 != null) {
                    wVar5.f54860d.setUse(z12);
                } else {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
            }
        });
        w wVar5 = this.f40644p;
        if (wVar5 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData3 = this.f40642n;
        kotlin.jvm.internal.i.c(openInputEmailPageData3);
        wVar5.f54857a.setMainHint(openInputEmailPageData3.getEmailAddress());
        t3();
        w wVar6 = this.f40644p;
        if (wVar6 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenInputEmailPageData openInputEmailPageData4 = this.f40642n;
        kotlin.jvm.internal.i.c(openInputEmailPageData4);
        wVar6.f54860d.setText(openInputEmailPageData4.getButtonText());
        w wVar7 = this.f40644p;
        if (wVar7 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar7.f54860d.setOnClickListener(new j0(this, 2));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-671132110")) {
            iSurgeon2.surgeon$dispatch("-671132110", new Object[]{this});
            return;
        }
        SimpleViewModel simpleViewModel = this.f40643o;
        if (simpleViewModel == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        simpleViewModel.S0().f(this, new k(new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(Boolean bool) {
                invoke2(bool);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1911305044")) {
                    iSurgeon3.surgeon$dispatch("-1911305044", new Object[]{this, it});
                    return;
                }
                OpenInputEmailFragment openInputEmailFragment = this.this$0;
                kotlin.jvm.internal.i.e(it, "it");
                openInputEmailFragment.showLoading(it.booleanValue());
            }
        }, i13));
        SimpleViewModel simpleViewModel2 = this.f40643o;
        if (simpleViewModel2 == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        simpleViewModel2.P0().f(this, new com.aliexpress.android.moduleaidetail.ui.headerimage.l(new kv1.l<SimpleViewModel.a, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ l invoke(SimpleViewModel.a aVar) {
                invoke2(aVar);
                return l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SimpleViewModel.a aVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1282332196")) {
                    iSurgeon3.surgeon$dispatch("-1282332196", new Object[]{this, aVar});
                    return;
                }
                this.this$0.R2(aVar.c(), null);
                OpenInputEmailFragment openInputEmailFragment = this.this$0;
                String spm = ke.i.j(openInputEmailFragment, openInputEmailFragment.getSPM_B(), "page_wallet_set_email_error", "Wallet_Set_Email_Error_exp");
                String page = this.this$0.getPage();
                kotlin.jvm.internal.i.e(spm, "spm");
                LinkedHashMap linkedHashMapS = i0.s(this.this$0.getKvMap());
                linkedHashMapS.put("errorCode", aVar.a());
                l lVar = l.f58020a;
                gd1.a.b(page, "Error_exp", spm, linkedHashMapS);
            }
        }, i12));
        SimpleViewModel simpleViewModel3 = this.f40643o;
        if (simpleViewModel3 != null) {
            simpleViewModel3.T0().f(this, new m(new kv1.l<OpenWalletData, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$initObserver$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ l invoke(OpenWalletData openWalletData) {
                    invoke2(openWalletData);
                    return l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(OpenWalletData it) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-912077118")) {
                        iSurgeon3.surgeon$dispatch("-912077118", new Object[]{this, it});
                        return;
                    }
                    OpenInputEmailFragment openInputEmailFragment = this.this$0;
                    kotlin.jvm.internal.i.e(it, "it");
                    OpenInputEmailFragment.s3(openInputEmailFragment, it);
                }
            }, i12));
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
        w wVar = this.f40644p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = wVar.f54858b;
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
        w wVar = this.f40644p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = wVar.f54859c;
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
        OpenInputEmailPageData openInputEmailPageData = this.f40642n;
        return (openInputEmailPageData == null || (countryCode = openInputEmailPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.framework.base.AEBasicFragment, tf0.b, ke.e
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
        OpenInputEmailPageData openInputEmailPageData = this.f40642n;
        String str = "";
        if (openInputEmailPageData == null || (emailAddress = openInputEmailPageData.getEmailAddress()) == null) {
            emailAddress = "";
        }
        linkedHashMapS.put("defaultEmail", emailAddress);
        OpenInputEmailPageData openInputEmailPageData2 = this.f40642n;
        if (openInputEmailPageData2 == null || (countryCode = openInputEmailPageData2.getCountryCode()) == null) {
            countryCode = "";
        }
        linkedHashMapS.put("walletCountry", countryCode);
        OpenInputEmailPageData openInputEmailPageData3 = this.f40642n;
        if (openInputEmailPageData3 != null && (countryCode2 = openInputEmailPageData3.getCountryCode()) != null) {
            str = countryCode2;
        }
        linkedHashMapS.put("country", str);
        linkedHashMapS.putAll(super.getKvMap());
        return linkedHashMapS;
    }

    @Override // tf0.b, ke.e
    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868363693") ? (String) iSurgeon.surgeon$dispatch("-1868363693", new Object[]{this}) : "Wallet_Set_Email";
    }

    @Override // tf0.b, ke.f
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
        w wVar = this.f40644p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar.f54857a.hideSoftKeyboard();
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
                this.f40642n = openInputEmailPageData;
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment, tf0.b, ke.e
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710517407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1710517407", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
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
        w wVar = this.f40644p;
        if (wVar == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        String currentStr = wVar.f54857a.getCurrentStr();
        if (!TextUtils.isEmpty(currentStr)) {
            OpenInputEmailPageData openInputEmailPageData = this.f40642n;
            if (kotlin.jvm.internal.i.a(currentStr, openInputEmailPageData != null ? openInputEmailPageData.getEmailAddress() : null)) {
                w wVar2 = this.f40644p;
                if (wVar2 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                wVar2.f54857a.setEnable(false);
                w wVar3 = this.f40644p;
                if (wVar3 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                wVar3.f54857a.setFocusListener(new kv1.l<Boolean, l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenInputEmailFragment$setEditText$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    @Override // kv1.l
                    public /* bridge */ /* synthetic */ l invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return l.f58020a;
                    }

                    public final void invoke(boolean z12) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "489212310")) {
                            iSurgeon2.surgeon$dispatch("489212310", new Object[]{this, Boolean.valueOf(z12)});
                            return;
                        }
                        w wVar4 = this.this$0.f40644p;
                        if (wVar4 != null) {
                            wVar4.f54861e.setVisibility(z12 ? 8 : 0);
                        } else {
                            kotlin.jvm.internal.i.o("binding");
                            throw null;
                        }
                    }
                });
                w wVar4 = this.f40644p;
                if (wVar4 == null) {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
                wVar4.f54861e.setVisibility(0);
                w wVar5 = this.f40644p;
                if (wVar5 != null) {
                    wVar5.f54861e.setOnClickListener(new com.aliexpress.android.placeorder.ui.popup.d(this, 5));
                    return;
                } else {
                    kotlin.jvm.internal.i.o("binding");
                    throw null;
                }
            }
        }
        w wVar6 = this.f40644p;
        if (wVar6 == null) {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
        wVar6.f54861e.setVisibility(8);
        w wVar7 = this.f40644p;
        if (wVar7 != null) {
            wVar7.f54857a.setEnable(true);
        } else {
            kotlin.jvm.internal.i.o("binding");
            throw null;
        }
    }
}
