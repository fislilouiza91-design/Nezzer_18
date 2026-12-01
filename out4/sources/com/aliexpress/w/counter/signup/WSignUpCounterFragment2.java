package com.aliexpress.w.counter.signup;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.a1;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventStatus;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.w.counter.CounterActivity;
import com.aliexpress.w.counter.signup.components2.icontext.WIconTextViewHolder;
import com.aliexpress.w.counter.signup.components2.navigationBar.NavigationBarVH;
import com.aliexpress.w.counter.signup.components2.purchaseModeSelector.PurchaseModeSelectorVH;
import com.aliexpress.w.counter.signup.components2.radioitem.WRadioItemViewHolder;
import com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH;
import com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment;
import com.aliexpress.w.library.page.home.vm2.BaseFloorContainerViewModel;
import com.taobao.analysis.v3.Constants;
import dp0.h;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh.g;
import sj.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/w/counter/signup/WSignUpCounterFragment2;", "Lcom/aliexpress/w/library/page/home/fragment2/WalletHomeBaseFragment;", "Lcom/aliexpress/w/library/page/base/d;", "Leg0/e;", "<init>", "()V", "a", "module_counter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WSignUpCounterFragment2 extends WalletHomeBaseFragment implements eg0.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public WSignUpCounterMainViewModel2 f;

    @Nullable
    public vm.b g;

    @NotNull
    public final com.aliexpress.w.library.page.base.c h = new com.aliexpress.w.library.page.base.c();

    public static final class a implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
            return a1.a(this, cls, cVar);
        }

        @NotNull
        public final <T extends v0> T b(@NotNull Class<T> cls) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-316224989")) {
                return (T) iSurgeon.surgeon$dispatch("-316224989", new Object[]{this, cls});
            }
            i.f(cls, "modelClass");
            return new WSignUpCounterMainViewModel2(null);
        }
    }

    public static EventStatus S2(WSignUpCounterFragment2 wSignUpCounterFragment2, xm.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886971036")) {
            return (EventStatus) iSurgeon.surgeon$dispatch("1886971036", new Object[]{wSignUpCounterFragment2, aVar});
        }
        if (aVar != null && "DidBindCardSuccessfulNotification".equals(aVar.a)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-955291505")) {
                iSurgeon2.surgeon$dispatch("-955291505", new Object[]{wSignUpCounterFragment2});
            } else {
                WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = wSignUpCounterFragment2.f;
                if (wSignUpCounterMainViewModel2 != null) {
                    wSignUpCounterMainViewModel2.e();
                }
            }
        }
        return EventStatus.SUCCESS;
    }

    public static void T2(WSignUpCounterFragment2 wSignUpCounterFragment2, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569130085")) {
            iSurgeon.surgeon$dispatch("1569130085", new Object[]{wSignUpCounterFragment2, jSONObject});
            return;
        }
        i.f(wSignUpCounterFragment2, "this$0");
        if (jSONObject != null) {
            nk.a activity = wSignUpCounterFragment2.getActivity();
            nk.a aVar = activity instanceof nk.a ? activity : null;
            if (aVar != null) {
                aVar.setBackground(jSONObject.getString("backgroundImage"));
            }
        }
    }

    public static void U2(WSignUpCounterFragment2 wSignUpCounterFragment2, ed1.a aVar) {
        Context context;
        String strT0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498891412")) {
            iSurgeon.surgeon$dispatch("1498891412", new Object[]{wSignUpCounterFragment2, aVar});
            return;
        }
        i.f(wSignUpCounterFragment2, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1128311276")) {
            iSurgeon2.surgeon$dispatch("-1128311276", new Object[]{wSignUpCounterFragment2, aVar});
            return;
        }
        if (aVar == null || (context = wSignUpCounterFragment2.getContext()) == null || (strT0 = aVar.T0()) == null || !(!w.E(strT0))) {
            return;
        }
        h hVar = yj.a.e;
        if (hVar != null) {
            g.a(hVar, context, aVar.T0(), (Integer) null, (Bundle) null, 16);
        }
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment, com.aliexpress.w.library.page.base.BaseFragment
    public final void H2() {
        LiveData<ed1.a> liveDataM1;
        e0<JSONObject> e0VarI;
        Map linkedHashMap;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1316183949")) {
            iSurgeon.surgeon$dispatch("-1316183949", new Object[]{this});
            return;
        }
        super.H2();
        G2().put(CounterActivity.KEY_PURCHASE_MODE, CounterActivity.MODE_SIGN);
        O2().a.setEnabled(false);
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = this.f;
        e0<Map<String, String>> e0VarJ1 = wSignUpCounterMainViewModel2 != null ? wSignUpCounterMainViewModel2.j1() : null;
        if (e0VarJ1 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1815903290")) {
                linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-1815903290", new Object[]{this});
            } else {
                linkedHashMap = new LinkedHashMap();
                Bundle arguments = getArguments();
                if (arguments != null && (string = arguments.getString("bizScene")) != null) {
                    linkedHashMap.put("bizScene", string);
                }
            }
            e0VarJ1.m(linkedHashMap);
        }
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel3 = this.f;
        if (wSignUpCounterMainViewModel3 != null && (e0VarI = wSignUpCounterMainViewModel3.I()) != null) {
            e0VarI.f(this, new com.aliexpress.android.aesearch.category.module.content.g(this, 5));
        }
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel4 = this.f;
        if (wSignUpCounterMainViewModel4 == null || (liveDataM1 = wSignUpCounterMainViewModel4.m1()) == null) {
            return;
        }
        liveDataM1.f(this, new com.aliexpress.android.aesearch.category.module.content.h(this, 4));
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-551782422") ? (String) iSurgeon.surgeon$dispatch("-551782422", new Object[]{this}) : "WalletCounter";
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    @NotNull
    public final String N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "567897851") ? (String) iSurgeon.surgeon$dispatch("567897851", new Object[]{this}) : getPage();
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final BaseFloorContainerViewModel P2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-240410667")) {
            return (WSignUpCounterMainViewModel2) iSurgeon.surgeon$dispatch("-240410667", new Object[]{this});
        }
        if (this.f == null) {
            WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = (WSignUpCounterMainViewModel2) new z0(this, new a()).a(WSignUpCounterMainViewModel2.class);
            this.f = wSignUpCounterMainViewModel2;
            wSignUpCounterMainViewModel2.setDispatchHandler(this);
            WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel3 = this.f;
            i.c(wSignUpCounterMainViewModel3);
            wSignUpCounterMainViewModel3.f1(this);
        }
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel4 = this.f;
        i.c(wSignUpCounterMainViewModel4);
        return wSignUpCounterMainViewModel4;
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065862540")) {
            iSurgeon.surgeon$dispatch("2065862540", new Object[]{this});
            return;
        }
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = this.f;
        lt.e eVarC1 = wSignUpCounterMainViewModel2 != null ? wSignUpCounterMainViewModel2.c1() : null;
        if (eVarC1 != null) {
            eVarC1.c(new cd1.a.C0003a("icon_text"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.counter.signup.components2.navigationBar.a.C0011a("navigation_bar"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.counter.signup.components2.purchaseModeSelector.a.C0012a());
        }
        if (eVarC1 != null) {
            eVarC1.c(new com.aliexpress.w.counter.signup.components2.submitBtmButton.c.a());
        }
        if (eVarC1 != null) {
            eVarC1.c(new dd1.b.a("radio_item"));
        }
        if (eVarC1 != null) {
            eVarC1.c(new ed1.a.C0068a("signup_result_action"));
        }
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void R2(@NotNull ANCAdapterHelper aNCAdapterHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432638679")) {
            iSurgeon.surgeon$dispatch("1432638679", new Object[]{this, aNCAdapterHelper});
            return;
        }
        i.f(aNCAdapterHelper, "viewHolderFactory");
        aNCAdapterHelper.n(new PurchaseModeSelectorVH.a(this), V2("purchase_mode_selector"));
        aNCAdapterHelper.n(new WIconTextViewHolder.a(this), V2("icon_text"));
        String strV2 = V2("navigation_bar");
        nk.c context = getContext();
        aNCAdapterHelper.n(new NavigationBarVH.a(this, context instanceof nk.c ? context : null), strV2);
        aNCAdapterHelper.n(new SubmitButtonWithCheckVH.a(this, true), V2("submit_btm_button"));
        aNCAdapterHelper.n(new WRadioItemViewHolder.a(this), V2("radio_item"));
    }

    public final String V2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "426807503") ? (String) iSurgeon.surgeon$dispatch("426807503", new Object[]{this, "native", str, ""}) : android.taobao.windvane.extra.uc.i.b("native:", str, Constants.Symbol.COLON);
    }

    public final boolean dispatch(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1191268365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1191268365", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        return this.h.dispatch(aVar);
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90874984") ? (String) iSurgeon.surgeon$dispatch("90874984", new Object[]{this}) : "prime_auto_debit";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1969199088") ? (String) iSurgeon.surgeon$dispatch("1969199088", new Object[]{this}) : getPage();
    }

    public final boolean handleEvent(@NotNull eg0.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2081027307")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2081027307", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "event");
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = this.f;
        if (wSignUpCounterMainViewModel2 == null || true != wSignUpCounterMainViewModel2.handleEvent(aVar)) {
            return this.h.handleEvent(aVar);
        }
        return true;
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909373420")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("909373420", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(@Nullable Bundle bundle) {
        Context applicationContext;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358931759")) {
            iSurgeon.surgeon$dispatch("-1358931759", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            f.b = applicationContext;
        }
        f.c = getPage();
        f.d = getSPM_B();
    }

    @Override // com.aliexpress.w.library.page.base.BaseFragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388123810")) {
            return (View) iSurgeon.surgeon$dispatch("388123810", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1020780434")) {
            iSurgeon2.surgeon$dispatch("-1020780434", new Object[]{this});
        } else if (this.g == null) {
            this.g = new vm.b("DidBindCardSuccessfulNotification", new com.aliexpress.android.aesearch.category.module.content.c(this));
            vm.e.a().b(this.g);
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.aliexpress.w.library.page.home.fragment2.WalletHomeBaseFragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400932510")) {
            iSurgeon.surgeon$dispatch("-1400932510", new Object[]{this});
            return;
        }
        super.onDestroy();
        WSignUpCounterMainViewModel2 wSignUpCounterMainViewModel2 = this.f;
        if (wSignUpCounterMainViewModel2 != null) {
            wSignUpCounterMainViewModel2.n1();
        }
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688924675")) {
            iSurgeon.surgeon$dispatch("-688924675", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-590474187")) {
            iSurgeon2.surgeon$dispatch("-590474187", new Object[]{this});
        } else if (this.g != null) {
            vm.e.a().g(this.g);
            this.g = null;
        }
        super.onDestroyView();
    }

    public final void setDispatchHandler(@NotNull eg0.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215260008")) {
            iSurgeon.surgeon$dispatch("215260008", new Object[]{this, eVar});
        } else {
            this.h.setDispatchHandler(eVar);
        }
    }
}
