package com.aliexpress.w.library.page.open.fragment;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.d1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.global.payment.ui.widgets.s;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.l0;
import com.aliexpress.w.library.page.open.bean.OpenWalletCPFPageData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletCPFRepository;
import com.aliexpress.w.library.page.open.source.OpenWalletCPFDataSource;
import com.aliexpress.w.library.page.open.vm.l;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.aliexpress.w.library.widget.WalletFrameTextInputLayout;
import com.etao.feimagesearch.model.ModelConstant;
import hd1.y;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCPFFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OpenWalletCPFFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a s = new a();
    public y n;
    public l o;

    @Nullable
    public OpenWalletCPFPageData p;
    public final boolean q = true;

    @NotNull
    public final LinkedHashMap r = new LinkedHashMap();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenWalletCPFFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-315709719") ? (OpenWalletCPFFragment) iSurgeon.surgeon$dispatch("-315709719", new Object[]{this}) : new OpenWalletCPFFragment();
        }
    }

    public static void n3(OpenWalletCPFFragment openWalletCPFFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1454535369")) {
            iSurgeon.surgeon$dispatch("-1454535369", new Object[]{openWalletCPFFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletCPFFragment, "this$0");
        boolean zA = iVar.a.a();
        com.alibaba.arch.h hVar = iVar.a;
        if (zA) {
            String message = hVar.b;
            if (message == null) {
                Throwable th = hVar.c;
                message = th != null ? th.getMessage() : null;
            }
            openWalletCPFFragment.R2(message, null);
            openWalletCPFFragment.showLoading(false);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.e)) {
            openWalletCPFFragment.showLoading(true);
            return;
        }
        if (kotlin.jvm.internal.i.a(hVar, com.alibaba.arch.h.d)) {
            openWalletCPFFragment.showLoading(false);
            OpenWalletData openWalletData = (OpenWalletData) iVar.b;
            if (openWalletData != null) {
                openWalletCPFFragment.s3(openWalletData);
            }
        }
    }

    public static void o3(OpenWalletCPFFragment openWalletCPFFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "87520645")) {
            iSurgeon.surgeon$dispatch("87520645", new Object[]{openWalletCPFFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletCPFFragment, "this$0");
        kotlin.jvm.internal.i.e(view, "it");
        openWalletCPFFragment.m3(view);
        openWalletCPFFragment.v3();
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1604889738")) {
            iSurgeon.surgeon$dispatch("-1604889738", new Object[]{this, view});
            return;
        }
        y yVarA = y.a(view);
        kotlin.jvm.internal.i.e(yVarA, "bind(root)");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "393304920")) {
            iSurgeon2.surgeon$dispatch("393304920", new Object[]{this, yVarA});
        } else {
            this.n = yVarA;
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1431001756")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1431001756", new Object[]{this})).intValue();
        }
        return 2131560058;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        ud1.b bVar;
        CharSequence buttonText;
        String description;
        String title;
        String privacyAgreement;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8154244")) {
            iSurgeon.surgeon$dispatch("8154244", new Object[]{this});
            return;
        }
        super.H2();
        if (this.p == null) {
            return;
        }
        l lVarT3 = t3();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1184047319")) {
            iSurgeon2.surgeon$dispatch("1184047319", new Object[]{this, lVarT3});
        } else {
            kotlin.jvm.internal.i.f(lVarT3, "<set-?>");
            this.o = lVarT3;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1878915752")) {
            iSurgeon3.surgeon$dispatch("-1878915752", new Object[]{this});
        } else {
            r3().P0().f(this, new l0(this, 2));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1878019913")) {
            iSurgeon4.surgeon$dispatch("-1878019913", new Object[]{this});
        } else {
            OpenWalletCPFPageData openWalletCPFPageData = this.p;
            if ((openWalletCPFPageData != null ? Integer.valueOf(openWalletCPFPageData.getMaxLen()) : null) == null) {
                bVar = null;
            } else {
                OpenWalletCPFPageData openWalletCPFPageData2 = this.p;
                if ((openWalletCPFPageData2 != null ? Integer.valueOf(openWalletCPFPageData2.getMinLen()) : null) != null) {
                    OpenWalletCPFPageData openWalletCPFPageData3 = this.p;
                    kotlin.jvm.internal.i.c(openWalletCPFPageData3);
                    int maxLen = openWalletCPFPageData3.getMaxLen();
                    OpenWalletCPFPageData openWalletCPFPageData4 = this.p;
                    kotlin.jvm.internal.i.c(openWalletCPFPageData4);
                    bVar = new ud1.b(maxLen, openWalletCPFPageData4.getMinLen());
                } else {
                    bVar = null;
                }
            }
            OpenWalletCPFPageData openWalletCPFPageData5 = this.p;
            String cpfHolder = openWalletCPFPageData5 != null ? openWalletCPFPageData5.getCpfHolder() : null;
            OpenWalletCPFPageData openWalletCPFPageData6 = this.p;
            String cpfValue = openWalletCPFPageData6 != null ? openWalletCPFPageData6.getCpfValue() : null;
            WalletFrameTextInputLayout walletFrameTextInputLayout = p3().a;
            OpenWalletCPFPageData openWalletCPFPageData7 = this.p;
            walletFrameTextInputLayout.setMask(cpfValue, openWalletCPFPageData7 != null ? openWalletCPFPageData7.getSeparatorMap() : null, cpfHolder, bVar);
            OpenWalletCPFPageData openWalletCPFPageData8 = this.p;
            if (TextUtils.isEmpty(openWalletCPFPageData8 != null ? openWalletCPFPageData8.getErrorTips() : null)) {
                u3(false);
            } else {
                TextView textView = p3().e;
                OpenWalletCPFPageData openWalletCPFPageData9 = this.p;
                textView.setText(openWalletCPFPageData9 != null ? openWalletCPFPageData9.getErrorTips() : null);
                u3(true);
            }
            OpenWalletCPFPageData openWalletCPFPageData10 = this.p;
            if (openWalletCPFPageData10 != null && (title = openWalletCPFPageData10.getTitle()) != null) {
                p3().f.setText(title);
            }
            OpenWalletCPFPageData openWalletCPFPageData11 = this.p;
            if (openWalletCPFPageData11 != null && (description = openWalletCPFPageData11.getDescription()) != null) {
                p3().h.setText(description);
            }
            if (TextUtils.isEmpty(cpfValue)) {
                p3().d.setUse(false);
            } else {
                p3().d.setUse(true);
            }
            OpenWalletCPFPageData openWalletCPFPageData12 = this.p;
            if (openWalletCPFPageData12 != null && (buttonText = openWalletCPFPageData12.getButtonText()) != null) {
                p3().d.setText(buttonText);
            }
        }
        p3().d.setOnClickListener(new s(this, 4));
        OpenWalletCPFPageData openWalletCPFPageData13 = this.p;
        if (openWalletCPFPageData13 != null && (privacyAgreement = openWalletCPFPageData13.getPrivacyAgreement()) != null) {
            p3().g.setText(privacyAgreement);
            id1.b.a(p3().g, null, 62);
        }
        p3().a.setErrorAction(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.w.library.page.open.fragment.OpenWalletCPFFragment$initData$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-912617617")) {
                    iSurgeon5.surgeon$dispatch("-912617617", new Object[]{this, Boolean.valueOf(z)});
                    return;
                }
                this.this$0.p3().d.setUse(z);
                this.this$0.u3(false);
                OpenWalletCPFFragment openWalletCPFFragment = this.this$0;
                if (openWalletCPFFragment.q && z) {
                    openWalletCPFFragment.v3();
                }
            }
        });
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1741583714") ? (Map) iSurgeon.surgeon$dispatch("-1741583714", new Object[]{this}) : this.r;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1053885643") ? (String) iSurgeon.surgeon$dispatch("1053885643", new Object[]{this}) : "cpf_enter_exp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824897698")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("1824897698", new Object[]{this});
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = p3().b;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-899859284") ? (String) iSurgeon.surgeon$dispatch("-899859284", new Object[]{this}) : "page_cpf_enter";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175839461")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("-1175839461", new Object[]{this});
        }
        OpenWalletPageBar openWalletPageBar = p3().c;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303409244") ? (String) iSurgeon.surgeon$dispatch("-303409244", new Object[]{this}) : "cpf_verify_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public String g3() {
        String countryCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777441815")) {
            return (String) iSurgeon.surgeon$dispatch("-777441815", new Object[]{this});
        }
        OpenWalletCPFPageData openWalletCPFPageData = this.p;
        return (openWalletCPFPageData == null || (countryCode = openWalletCPFPageData.getCountryCode()) == null) ? "" : countryCode;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1317678713") ? (String) iSurgeon.surgeon$dispatch("1317678713", new Object[]{this}) : "page_cpf_enter";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1345409023") ? (String) iSurgeon.surgeon$dispatch("1345409023", new Object[]{this}) : "page_cpf_enter";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-560304571")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-560304571", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "601786552")) {
            iSurgeon.surgeon$dispatch("601786552", new Object[]{this});
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448715827")) {
            iSurgeon.surgeon$dispatch("448715827", new Object[]{this});
        } else {
            gd1.a.a(getPage(), "exit_click", ke.i.j(this, getSPM_B(), "page_cpf_enter_exit", "cpf_enter_exit_click"), this.r);
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004316521")) {
            iSurgeon.surgeon$dispatch("2004316521", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenWalletCPFPageData openWalletCPFPageData = (OpenWalletCPFPageData) JSON.toJavaObject(jSONObject, OpenWalletCPFPageData.class);
            if (openWalletCPFPageData != null) {
                this.p = openWalletCPFPageData;
                String cpfValue = openWalletCPFPageData.getCpfValue();
                if (cpfValue != null) {
                    this.r.put("defaultCpf", cpfValue);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @NotNull
    public final y p3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168632062")) {
            return (y) iSurgeon.surgeon$dispatch("168632062", new Object[]{this});
        }
        y yVar = this.n;
        if (yVar != null) {
            return yVar;
        }
        kotlin.jvm.internal.i.o("mBinding");
        throw null;
    }

    @Nullable
    public final OpenWalletCPFPageData q3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "994104783") ? (OpenWalletCPFPageData) iSurgeon.surgeon$dispatch("994104783", new Object[]{this}) : this.p;
    }

    @NotNull
    public final l r3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446214875")) {
            return (l) iSurgeon.surgeon$dispatch("446214875", new Object[]{this});
        }
        l lVar = this.o;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.i.o("mViewModel");
        throw null;
    }

    public void s3(@NotNull OpenWalletData openWalletData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1966748207")) {
            iSurgeon.surgeon$dispatch("1966748207", new Object[]{this, openWalletData});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletData, "data");
        M2(openWalletData);
        int status = openWalletData.getStatus();
        if (status == 1) {
            P2(openWalletData.getMessage(), openWalletData.getEvent() == 1);
            return;
        }
        if (status != 2) {
            K2().O0().j(openWalletData);
            return;
        }
        R2(openWalletData.getMessage(), null);
        String strJ = ke.i.j(this, getSPM_B(), "page_cpf_enter_invalid", "cpf_enter_invalid_exp");
        String page = getPage();
        kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.r);
        String errorCode = openWalletData.getErrorCode();
        if (errorCode != null) {
            linkedHashMap.put("errorCode", errorCode);
        }
        kotlin.l lVar = kotlin.l.a;
        gd1.a.b(page, "invalid_exp", strJ, linkedHashMap);
    }

    @NotNull
    public l t3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-134211225") ? (l) iSurgeon.surgeon$dispatch("-134211225", new Object[]{this}) : (l) d1.a(this, new le1.b(new OpenWalletCPFRepository(new OpenWalletCPFDataSource()))).a(l.class);
    }

    public final void u3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-519381135")) {
            iSurgeon.surgeon$dispatch("-519381135", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            p3().e.setVisibility(0);
            p3().a.showError(true);
        } else {
            p3().e.setVisibility(4);
            p3().a.showError(false);
        }
    }

    public final void v3() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-38620474")) {
            iSurgeon.surgeon$dispatch("-38620474", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1919876994")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1919876994", new Object[]{this})).booleanValue();
        } else if (!p3().d.correct()) {
            u3(true);
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            return;
        }
        p3().a.hideSoftKeyboard();
        Map<String, String> mapW3 = w3();
        if (mapW3 != null) {
            r3().O0().m(mapW3);
            String strJ = ke.i.j(this, getSPM_B(), "page_cpf_enter_submit", "cpf_enter_submit_click");
            String page = getPage();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.r);
            linkedHashMap.put("currentCpf", p3().a.getRealText().toString());
            kotlin.l lVar = kotlin.l.a;
            gd1.a.a(page, "submit_click", strJ, linkedHashMap);
        }
    }

    @Nullable
    public Map<String, String> w3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593871869")) {
            return (Map) iSurgeon.surgeon$dispatch("593871869", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CharSequence realText = p3().a.getRealText();
        if (TextUtils.isEmpty(realText)) {
            return null;
        }
        String jSONString = new JSONObject(com.alibaba.global.payment.cards.d.a("cpfNumber", realText.toString())).toJSONString();
        kotlin.jvm.internal.i.e(jSONString, "JSONObject(\n            …        )).toJSONString()");
        linkedHashMap.put("bizParams", jSONString);
        linkedHashMap.put("currentPage", f3());
        String strY2 = Y2();
        if (strY2 == null) {
            strY2 = "";
        }
        linkedHashMap.put("extensions", strY2);
        return linkedHashMap;
    }
}
