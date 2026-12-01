package com.aliexpress.android.moduleaidetail.ui;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;

    public e1(AIProductDetailFragment aIProductDetailFragment) {
        this.a = aIProductDetailFragment;
    }

    public final void A(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795902750")) {
            iSurgeon.surgeon$dispatch("-795902750", new Object[]{this, obj});
            return;
        }
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        AIProductDetailFragment aIProductDetailFragment = this.a;
        if (jSONObject != null) {
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel.l4(jSONObject);
        }
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 != null) {
            aIProductDetailViewModel2.A4();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void B(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629626141")) {
            iSurgeon.surgeon$dispatch("1629626141", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            AIProductDetailViewModel.m1(aIProductDetailViewModel);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void C(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412977523")) {
            iSurgeon.surgeon$dispatch("-1412977523", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return;
        }
        Object obj2 = map.get("productId");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null || str.length() == 0) {
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (kotlin.jvm.internal.i.a(str, aIProductDetailViewModel.F2())) {
            Object obj3 = map.get("selectedShippingInfo");
            SelectedShippingInfo selectedShippingInfo = obj3 instanceof SelectedShippingInfo ? (SelectedShippingInfo) obj3 : null;
            AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel2.d4(selectedShippingInfo);
            AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel3.D3(selectedShippingInfo != null ? selectedShippingInfo.getSelectedShippingCode() : null);
            aIProductDetailFragment.E3();
        }
    }

    public final void D(@Nullable Object obj) {
        String str;
        String str2;
        Context context;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287145512")) {
            iSurgeon.surgeon$dispatch("-287145512", new Object[]{this, obj});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        if (aIProductDetailFragment.isResumed()) {
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null || (str = (String) map.get("title")) == null || (str2 = (String) map.get("content")) == null || (context = aIProductDetailFragment.getContext()) == null) {
                return;
            }
            try {
                new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).create().show();
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void E(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "867162066")) {
            iSurgeon.surgeon$dispatch("867162066", new Object[]{this, obj});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.G3(obj instanceof String ? (String) obj : null, t70.e.a.a(aIProductDetailFragment.D3()));
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void F(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005221174")) {
            iSurgeon.surgeon$dispatch("-1005221174", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.F3();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void G(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117271304")) {
            iSurgeon.surgeon$dispatch("1117271304", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.F3();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void H(@Nullable Object obj) {
        String productId;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839879939")) {
            iSurgeon.surgeon$dispatch("839879939", new Object[]{this, obj});
            return;
        }
        AISkuLinkParamsStub aISkuLinkParamsStub = obj instanceof AISkuLinkParamsStub ? (AISkuLinkParamsStub) obj : null;
        if (aISkuLinkParamsStub == null || (productId = aISkuLinkParamsStub.getProductId()) == null) {
            return;
        }
        if (productId.length() <= 0) {
            productId = null;
        }
        if (productId == null) {
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel.i4(productId);
        com.aliexpress.android.moduleaidetail.ui.event.i.a(aIProductDetailFragment.t, productId);
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel2.D1(productId, aISkuLinkParamsStub);
        com.aliexpress.android.moduleaidetail.ui.event.l lVar = aIProductDetailFragment.z;
        if (lVar != null) {
            lVar.c(productId);
        }
    }

    public final void I(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1647326562")) {
            iSurgeon.surgeon$dispatch("-1647326562", new Object[]{this, obj});
            return;
        }
        try {
            HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
            if (map != null) {
                String str = "&supportSemiDisplay=" + map.get("supportSemiDisplay") + "&enablePreloadSemi=" + map.get("enablePreloadSemi");
                Object obj2 = map.get("RANDOM_CODE");
                if (obj2 != null) {
                    s60.a.a.b(obj2.toString(), str);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void a(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877594151")) {
            iSurgeon.surgeon$dispatch("-877594151", new Object[]{this, obj});
            return;
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.W();
        }
    }

    public final void b(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229993857")) {
            iSurgeon.surgeon$dispatch("1229993857", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel.g1((String) map.get("skuId"), (String) map.get("quantity"));
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void c(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070283648")) {
            iSurgeon.surgeon$dispatch("-2070283648", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.x3(obj);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void d(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147329309")) {
            iSurgeon.surgeon$dispatch("-147329309", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.O3();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void e(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203012341")) {
            iSurgeon.surgeon$dispatch("203012341", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.O3();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void f(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1280215507")) {
            iSurgeon.surgeon$dispatch("-1280215507", new Object[]{this, obj});
            return;
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.T(obj);
        }
    }

    public final void g(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181947266")) {
            iSurgeon.surgeon$dispatch("-1181947266", new Object[]{this, obj});
            return;
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.K(obj);
        }
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137881464")) {
            iSurgeon.surgeon$dispatch("1137881464", new Object[]{this});
            return;
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.a.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.X();
        }
    }

    public final void i(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833817619")) {
            iSurgeon.surgeon$dispatch("1833817619", new Object[]{this, obj});
        }
    }

    public final void j(@Nullable Object obj) {
        kotlin.l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "681763395")) {
            iSurgeon.surgeon$dispatch("681763395", new Object[]{this, obj});
            return;
        }
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        boolean zA = e50.g.a.a();
        AIProductDetailFragment aIProductDetailFragment = this.a;
        if (zA) {
            if (str != null) {
                AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
                if (aIProductDetailViewModel != null) {
                    aIProductDetailViewModel.C4(str);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }
            return;
        }
        if (str != null) {
            AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel2.n4(str);
            lVar = kotlin.l.a;
        } else {
            lVar = null;
        }
        if (lVar == null) {
            AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel3 != null) {
                AIProductDetailViewModel.m1(aIProductDetailViewModel3);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public final void k(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715280912")) {
            iSurgeon.surgeon$dispatch("1715280912", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            AIProductDetailViewModel.m1(aIProductDetailViewModel);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void l(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1265211881")) {
            iSurgeon.surgeon$dispatch("-1265211881", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.A4();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void m(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-435612834")) {
            iSurgeon.surgeon$dispatch("-435612834", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        String str = map != null ? (String) map.get("id") : null;
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.k3(str);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208256121")) {
            iSurgeon.surgeon$dispatch("208256121", new Object[]{this});
            return;
        }
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376508066")) {
            iSurgeon.surgeon$dispatch("1376508066", new Object[]{this});
            return;
        }
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void p(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387800474")) {
            iSurgeon.surgeon$dispatch("-1387800474", new Object[]{this, obj});
        } else {
            AIProductDetailFragment.n3(this.a, obj);
        }
    }

    public final void q(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964202747")) {
            iSurgeon.surgeon$dispatch("964202747", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.z3(obj);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void r(@Nullable Object obj) {
        String str;
        Integer numH;
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-17111501")) {
            iSurgeon.surgeon$dispatch("-17111501", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null && (str = (String) map.get("quantity")) != null && (numH = kotlin.text.s.h(str)) != null) {
            iIntValue = numH.intValue();
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.j3(iIntValue, "from_detail");
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void s(@Nullable Object obj) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343541419")) {
            iSurgeon.surgeon$dispatch("-1343541419", new Object[]{this, obj});
            return;
        }
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null || (string = jSONObject.getString("productId")) == null || string.length() == 0) {
            return;
        }
        Boolean bool = jSONObject.getBoolean("switchBack");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        String string2 = jSONObject.getString("queryParam");
        AIProductDetailFragment aIProductDetailFragment = this.a;
        if (!zBooleanValue) {
            com.aliexpress.android.moduleaidetail.ui.event.i.a(aIProductDetailFragment.t, string);
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (string2 == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            aIProductDetailViewModel.u1(string, string2);
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel2.V3();
        AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strF2 = aIProductDetailViewModel3.F2();
        if (strF2 == null) {
            return;
        }
        com.aliexpress.android.moduleaidetail.ui.event.i.a(aIProductDetailFragment.t, strF2);
        AIProductDetailViewModel aIProductDetailViewModel4 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel4 != null) {
            aIProductDetailViewModel4.t1(string2);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void t(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "983781915")) {
            iSurgeon.surgeon$dispatch("983781915", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel.d1((String) map.get("skuId"), (String) map.get("quantity"));
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void u(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180198508")) {
            iSurgeon.surgeon$dispatch("180198508", new Object[]{this, obj});
            return;
        }
        com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
        AIProductDetailFragment aIProductDetailFragment = this.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String str = zVar.b0((JSONObject) aIProductDetailViewModel.r2().d()) ? "from_group_buy" : "from_detail";
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 != null) {
            aIProductDetailViewModel2.j3(0, str);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "147659162")) {
            iSurgeon.surgeon$dispatch("147659162", new Object[]{this});
            return;
        }
        AIDetailPageSource aIDetailPageSource = this.a.d;
        if (aIDetailPageSource != null) {
            aIDetailPageSource.Q();
        } else {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
    }

    public final void w(@Nullable Object obj) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335957905")) {
            iSurgeon.surgeon$dispatch("1335957905", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        Integer numH = (map == null || (str = (String) map.get("quantity")) == null) ? null : kotlin.text.s.h(str);
        if (numH != null) {
            AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
            if (aIProductDetailViewModel != null) {
                aIProductDetailViewModel.j4(numH.intValue());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public final void x(@Nullable Object obj) {
        int iH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557204267")) {
            iSurgeon.surgeon$dispatch("-557204267", new Object[]{this, obj});
            return;
        }
        AIProductDetailFragment aIProductDetailFragment = this.a;
        try {
            FragmentActivity activity = aIProductDetailFragment.getActivity();
            if (activity != null && (iH = com.aliexpress.service.utils.a.h(activity)) > 0) {
                float f = aIProductDetailFragment.u / iH;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("showScreen", String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)));
                ke.i.t("Page_Detail", "detail_recommend_show_info", linkedHashMap);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void y(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084074603")) {
            iSurgeon.surgeon$dispatch("-1084074603", new Object[]{this, obj});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a.a;
        if (aIProductDetailViewModel != null) {
            AIProductDetailViewModel.m1(aIProductDetailViewModel);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void z(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074572949")) {
            iSurgeon.surgeon$dispatch("1074572949", new Object[]{this, obj});
        }
    }
}
