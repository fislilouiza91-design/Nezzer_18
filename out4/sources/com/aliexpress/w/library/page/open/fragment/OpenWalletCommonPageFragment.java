package com.aliexpress.w.library.page.open.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.alibaba.aliexpress.android.search.core.pop.feedback.n;
import com.alibaba.aliexpress.android.search.core.pop.feedback.o;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.common.ContentLoadingFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.Navigation;
import com.aliexpress.w.library.page.open.bean.OpenSourceData;
import com.aliexpress.w.library.widget.OpenWalletPageBar;
import com.etao.feimagesearch.model.ModelConstant;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/w/library/page/open/fragment/OpenWalletCommonPageFragment;", "Lcom/aliexpress/w/library/page/open/fragment/OpenWalletBaseFragment;", "<init>", "()V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class OpenWalletCommonPageFragment extends OpenWalletBaseFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public View j;

    @Nullable
    public Navigation k;

    @Nullable
    public String l;

    @NotNull
    public final LinkedHashMap m;

    public OpenWalletCommonPageFragment() {
        String source;
        Pair pair = new Pair("shipTo", tg0.e.q().g());
        pe1.a aVar = pe1.a.a;
        String strC = aVar.c();
        String str = "";
        Pair pair2 = new Pair("biz_scene", strC == null ? "" : strC);
        OpenSourceData openSourceDataD = aVar.d();
        if (openSourceDataD != null && (source = openSourceDataD.getSource()) != null) {
            str = source;
        }
        this.m = i0.k(new Pair[]{pair, pair2, new Pair("source", str), new Pair("defaultCountry", tg0.e.q().g())});
    }

    public static void T2(OpenWalletCommonPageFragment openWalletCommonPageFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "798885129")) {
            iSurgeon.surgeon$dispatch("798885129", new Object[]{openWalletCommonPageFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletCommonPageFragment, "this$0");
        openWalletCommonPageFragment.k3();
        openWalletCommonPageFragment.L2();
    }

    public static void U2(OpenWalletCommonPageFragment openWalletCommonPageFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650424")) {
            iSurgeon.surgeon$dispatch("-1650424", new Object[]{openWalletCommonPageFragment, view});
            return;
        }
        kotlin.jvm.internal.i.f(openWalletCommonPageFragment, "this$0");
        openWalletCommonPageFragment.j3();
        openWalletCommonPageFragment.K2().S0().m(openWalletCommonPageFragment.f3());
    }

    public static void V2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033635298")) {
            iSurgeon.surgeon$dispatch("-1033635298", new Object[]{view});
        } else {
            kotlin.jvm.internal.i.f(view, "$view");
            view.setClickable(true);
        }
    }

    @Override // com.aliexpress.w.library.page.open.fragment.OpenWalletBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public void H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1879094909")) {
            iSurgeon.surgeon$dispatch("1879094909", new Object[]{this});
            return;
        }
        super.H2();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1456502548")) {
            iSurgeon2.surgeon$dispatch("-1456502548", new Object[]{this});
            return;
        }
        Navigation navigation = this.k;
        if (navigation != null) {
            O2(navigation.getTitle());
            OpenWalletPageBar openWalletPageBarE3 = e3();
            Navigation navigation2 = this.k;
            kotlin.jvm.internal.i.c(navigation2);
            openWalletPageBarE3.setTitleBar(navigation2);
        }
        e3().getBack().setOnClickListener(new n(this, 4));
        e3().getClose().setOnClickListener(new o(this, 3));
    }

    public final boolean W2() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683765472")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1683765472", new Object[]{this})).booleanValue();
        }
        Navigation navigation = this.k;
        if (navigation != null && !navigation.getCanBack()) {
            z = true;
        }
        return !z;
    }

    @NotNull
    public final Map<String, String> X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "500167312") ? (Map) iSurgeon.surgeon$dispatch("500167312", new Object[]{this}) : this.m;
    }

    @Nullable
    public final String Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2000686424") ? (String) iSurgeon.surgeon$dispatch("2000686424", new Object[]{this}) : this.l;
    }

    @NotNull
    public Map<String, String> Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2089871227") ? (Map) iSurgeon.surgeon$dispatch("-2089871227", new Object[]{this}) : new LinkedHashMap();
    }

    @NotNull
    public String a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1153092668") ? (String) iSurgeon.surgeon$dispatch("-1153092668", new Object[]{this}) : "";
    }

    @Nullable
    public abstract ContentLoadingFrameLayout b3();

    @Nullable
    public final Navigation c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-195448600") ? (Navigation) iSurgeon.surgeon$dispatch("-195448600", new Object[]{this}) : this.k;
    }

    @NotNull
    public String d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "782880805") ? (String) iSurgeon.surgeon$dispatch("782880805", new Object[]{this}) : "";
    }

    @NotNull
    public abstract OpenWalletPageBar e3();

    @NotNull
    public abstract String f3();

    @NotNull
    public abstract String g3();

    @NotNull
    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "566849201") ? (Map) iSurgeon.surgeon$dispatch("566849201", new Object[]{this}) : h3(i0.e());
    }

    @NotNull
    public final Map<String, String> h3(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983208016")) {
            return (Map) iSurgeon.surgeon$dispatch("-983208016", new Object[]{this, map});
        }
        kotlin.jvm.internal.i.f(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        LinkedHashMap linkedHashMap2 = this.m;
        linkedHashMap2.put("country", g3());
        linkedHashMap.putAll(linkedHashMap2);
        return linkedHashMap;
    }

    public boolean i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24702018")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-24702018", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public abstract void j3();

    public abstract void k3();

    public abstract void l3(@NotNull JSONObject jSONObject);

    public final void m3(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978609078")) {
            iSurgeon.surgeon$dispatch("978609078", new Object[]{this, view});
            return;
        }
        kotlin.jvm.internal.i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
        view.setClickable(false);
        view.postDelayed(new a5.b(view, 6), 1000L);
    }

    public final void onCreate(@Nullable Bundle bundle) {
        Serializable serializable;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866628264")) {
            iSurgeon.surgeon$dispatch("-1866628264", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable2 = arguments != null ? arguments.getSerializable("pageData") : null;
        if (serializable2 != null && (serializable2 instanceof JSONObject)) {
            l3((JSONObject) serializable2);
        }
        if (arguments != null && (serializable = arguments.getSerializable("navigation")) != null && (serializable instanceof Navigation)) {
            this.k = (Navigation) serializable;
        }
        this.l = arguments != null ? arguments.getString("extensions") : null;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249193772")) {
            return (View) iSurgeon.surgeon$dispatch("249193772", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View view = this.j;
        if (view != null) {
            ViewParent parent = view != null ? view.getParent() : null;
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.j);
            }
        } else {
            this.j = super.onCreateView(layoutInflater, viewGroup, bundle);
        }
        return this.j;
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1560954667")) {
            iSurgeon.surgeon$dispatch("1560954667", new Object[]{this});
            return;
        }
        super.onResume();
        if (i3()) {
            String strJ = ke.i.j(this, getSPM_B(), d3(), a3());
            if (getPage() != null) {
                String page = getPage();
                String strA3 = a3();
                kotlin.jvm.internal.i.e(strJ, ModelConstant.SPM);
                gd1.a.b(page, strA3, strJ, h3(Z2()));
            }
        }
    }

    public final void showLoading(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146613472")) {
            iSurgeon.surgeon$dispatch("-2146613472", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        ContentLoadingFrameLayout contentLoadingFrameLayoutB3 = b3();
        if (contentLoadingFrameLayoutB3 == null) {
            return;
        }
        contentLoadingFrameLayoutB3.setVisibility(z ? 0 : 8);
    }
}
