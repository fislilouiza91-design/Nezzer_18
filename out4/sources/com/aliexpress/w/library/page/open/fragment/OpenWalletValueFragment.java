package com.aliexpress.w.library.page.open.fragment;

import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.lifecycle.e0;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.y0;
import com.aliexpress.w.library.page.open.bean.OpenWalletAds;
import com.aliexpress.w.library.page.open.bean.OpenWalletValuePageData;
import com.aliexpress.w.library.page.open.vm.r;
import com.aliexpress.w.library.widget.IndicatorView;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import hd1.a0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletValueFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "<init>", "()V", "a", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenWalletValueFragment extends OpenWalletCommonPageFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a s = new a();
    public a0 o;

    @Nullable
    public OpenWalletValuePageData q;
    public r r;

    @NotNull
    public final LinkedHashMap n = new LinkedHashMap();

    @NotNull
    public final ie1.a p = new ie1.a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final OpenWalletValueFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1744346391") ? (OpenWalletValueFragment) iSurgeon.surgeon$dispatch("-1744346391", new Object[]{this}) : new OpenWalletValueFragment();
        }
    }

    public static final class b implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onPageScrollStateChanged(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1055780427")) {
                iSurgeon.surgeon$dispatch("1055780427", new Object[]{this, Integer.valueOf(i)});
            }
        }

        public final void onPageScrolled(int i, float f, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1657861610")) {
                iSurgeon.surgeon$dispatch("1657861610", new Object[]{this, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)});
            }
        }

        public final void onPageSelected(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1236656298")) {
                iSurgeon.surgeon$dispatch("-1236656298", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            a0 a0Var = OpenWalletValueFragment.this.o;
            if (a0Var != null) {
                a0Var.g.changeIndicator(i);
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
    }

    public static void n3(OpenWalletValueFragment openWalletValueFragment, View view) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854941484")) {
            iSurgeon.surgeon$dispatch("-854941484", new Object[]{openWalletValueFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletValueFragment, "this$0");
        gd1.a.a(openWalletValueFragment.getPage(), "Next_click", ke.i.j(openWalletValueFragment, openWalletValueFragment.getSPM_B(), "page_wallet_activation_vaule_next", "Wallet_Activation_Vaule_Page_Next_click"), openWalletValueFragment.getKvMap());
        kotlin.jvm.internal.i.e(view, "it");
        openWalletValueFragment.m3(view);
        r rVar = openWalletValueFragment.r;
        if (rVar == null) {
            kotlin.jvm.internal.i.o("mViewModel");
            throw null;
        }
        e0<Map<String, String>> e0VarO0 = rVar.O0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1387482940")) {
            map = (Map) iSurgeon2.surgeon$dispatch("1387482940", new Object[]{openWalletValueFragment});
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("currentPage", openWalletValueFragment.f3());
            String strY2 = openWalletValueFragment.Y2();
            if (strY2 == null) {
                strY2 = "";
            }
            linkedHashMap.put("extensions", strY2);
            map = linkedHashMap;
        }
        e0VarO0.m(map);
    }

    public static void o3(OpenWalletValueFragment openWalletValueFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957067640")) {
            iSurgeon.surgeon$dispatch("-957067640", new Object[]{openWalletValueFragment, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletValueFragment, "this$0");
        if (iVar.a.a()) {
            openWalletValueFragment.showLoading(false);
        } else if (kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.e)) {
            openWalletValueFragment.showLoading(true);
        } else {
            openWalletValueFragment.showLoading(false);
            openWalletValueFragment.K2().O0().j(iVar.b);
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final void E2(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "665687054")) {
            iSurgeon.surgeon$dispatch("665687054", new Object[]{this, view});
            return;
        }
        a0 a0VarA = a0.a(view);
        kotlin.jvm.internal.i.e(a0VarA, "bind(root)");
        this.o = a0VarA;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final int F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-267446788")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-267446788", new Object[]{this})).intValue();
        }
        return 2131560060;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment, com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926135060")) {
            iSurgeon.surgeon$dispatch("-1926135060", new Object[]{this});
            return;
        }
        super.H2();
        if (this.q == null) {
            return;
        }
        this.r = id1.a.f(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-168450112")) {
            iSurgeon2.surgeon$dispatch("-168450112", new Object[]{this});
        } else {
            r rVar = this.r;
            if (rVar == null) {
                kotlin.jvm.internal.i.o("mViewModel");
                throw null;
            }
            rVar.P0().f(this, new com.aliexpress.android.moduleaidetail.ui.toolbar.b(this, 2));
        }
        a0 a0Var = this.o;
        if (a0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        ViewPager viewPager = a0Var.i;
        ie1.a aVar = this.p;
        viewPager.setAdapter(aVar);
        a0 a0Var2 = this.o;
        if (a0Var2 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        a0Var2.f.setOnClickListener(new com.alibaba.aliexpress.android.search.image.presenter.e(this, 6));
        OpenWalletValuePageData openWalletValuePageData = this.q;
        kotlin.jvm.internal.i.c(openWalletValuePageData);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "762883162")) {
            iSurgeon3.surgeon$dispatch("762883162", new Object[]{this, openWalletValuePageData});
        } else {
            if (openWalletValuePageData.getPromotionId() == null) {
                p3(false);
            } else {
                p3(true);
                String promotionIconUrl = openWalletValuePageData.getPromotionIconUrl();
                if (promotionIconUrl != null) {
                    a0 a0Var3 = this.o;
                    if (a0Var3 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    a0Var3.a.load(promotionIconUrl);
                }
                String promotionText = openWalletValuePageData.getPromotionText();
                if (promotionText != null) {
                    try {
                        obj = Result.constructor-impl(Build.VERSION.SDK_INT >= 24 ? y0.a(promotionText) : Html.fromHtml(promotionText));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    Spanned spanned = (Spanned) obj;
                    CharSequence charSequence = promotionText;
                    if (spanned != null) {
                        charSequence = spanned;
                    }
                    a0 a0Var4 = this.o;
                    if (a0Var4 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    a0Var4.e.setText(charSequence);
                    a0 a0Var5 = this.o;
                    if (a0Var5 == null) {
                        kotlin.jvm.internal.i.o("mBinding");
                        throw null;
                    }
                    a0Var5.e.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
            List<OpenWalletAds> welcomeItemList = openWalletValuePageData.getWelcomeItemList();
            if (welcomeItemList != null && !welcomeItemList.isEmpty()) {
                a0 a0Var6 = this.o;
                if (a0Var6 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                IndicatorView.initIndex$default(a0Var6.g, 0, welcomeItemList.size(), 1, null);
                aVar.setData(welcomeItemList);
            }
            String buttonText = openWalletValuePageData.getButtonText();
            if (buttonText != null) {
                a0 a0Var7 = this.o;
                if (a0Var7 == null) {
                    kotlin.jvm.internal.i.o("mBinding");
                    throw null;
                }
                a0Var7.f.setText(buttonText);
            }
        }
        a0 a0Var8 = this.o;
        if (a0Var8 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        a0Var8.i.addOnPageChangeListener(new b());
        pe1.a.a.i();
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "314949430") ? (Map) iSurgeon.surgeon$dispatch("314949430", new Object[]{this}) : this.n;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "381903667") ? (String) iSurgeon.surgeon$dispatch("381903667", new Object[]{this}) : "Wallet_Activation_Vaule_Page_exp";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final ContentLoadingFrameLayout b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033499894")) {
            return (ContentLoadingFrameLayout) iSurgeon.surgeon$dispatch("-1033499894", new Object[]{this});
        }
        a0 a0Var = this.o;
        if (a0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayout = a0Var.c;
        kotlin.jvm.internal.i.e(contentLoadingFrameLayout, "mBinding.llLoading");
        return contentLoadingFrameLayout;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "768544532") ? (String) iSurgeon.surgeon$dispatch("768544532", new Object[]{this}) : "page_wallet_activation_vaule";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final OpenWalletPageBar e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744634291")) {
            return (OpenWalletPageBar) iSurgeon.surgeon$dispatch("744634291", new Object[]{this});
        }
        a0 a0Var = this.o;
        if (a0Var == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        OpenWalletPageBar openWalletPageBar = a0Var.d;
        kotlin.jvm.internal.i.e(openWalletPageBar, "mBinding.titleBar");
        return openWalletPageBar;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String f3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-826958324") ? (String) iSurgeon.surgeon$dispatch("-826958324", new Object[]{this}) : "value_page";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final String g3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-134046591") ? (String) iSurgeon.surgeon$dispatch("-134046591", new Object[]{this}) : "";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "969428192") ? (Map) iSurgeon.surgeon$dispatch("969428192", new Object[]{this}) : h3(this.n);
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "794129633") ? (String) iSurgeon.surgeon$dispatch("794129633", new Object[]{this}) : "Wallet_Activation_Vaule_Page";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1999710569") ? (String) iSurgeon.surgeon$dispatch("-1999710569", new Object[]{this}) : "wallet_activation_vaule";
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150161069")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1150161069", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void j3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748375840")) {
            iSurgeon.surgeon$dispatch("1748375840", new Object[]{this});
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void k3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633245387")) {
            iSurgeon.surgeon$dispatch("1633245387", new Object[]{this});
            return;
        }
        String strJ = ke.i.j(this, getSPM_B(), "page_wallet_activation_vaule_exit", "Wallet_Activation_Vaule_Page_Exit_click");
        String page = getPage();
        LinkedHashMap linkedHashMap = this.n;
        gd1.a.a(page, "Exit_click", strJ, linkedHashMap);
        gd1.a.a("OpenWallet", "Exit_click", strJ, linkedHashMap);
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment
    public final void l3(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1844413999")) {
            iSurgeon.surgeon$dispatch("-1844413999", new Object[]{this, jSONObject});
            return;
        }
        try {
            OpenWalletValuePageData openWalletValuePageData = (OpenWalletValuePageData) JSON.toJavaObject(jSONObject, OpenWalletValuePageData.class);
            l lVar = null;
            if (openWalletValuePageData != null) {
                this.q = openWalletValuePageData;
                String promotionId = openWalletValuePageData.getPromotionId();
                if (promotionId != null) {
                    this.n.put("promotionId", promotionId);
                    lVar = l.a;
                }
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819241837")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-819241837", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void p3(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299458491")) {
            iSurgeon.surgeon$dispatch("299458491", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            a0 a0Var = this.o;
            if (a0Var == null) {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
            a0Var.h.setVisibility(0);
            a0 a0Var2 = this.o;
            if (a0Var2 != null) {
                a0Var2.b.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mBinding");
                throw null;
            }
        }
        a0 a0Var3 = this.o;
        if (a0Var3 == null) {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
        a0Var3.h.setVisibility(8);
        a0 a0Var4 = this.o;
        if (a0Var4 != null) {
            a0Var4.b.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mBinding");
            throw null;
        }
    }
}
