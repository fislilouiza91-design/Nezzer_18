package com.aliexpress.android.moduleaidetail.ui.floor.business;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.cards.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class LittleBusinessTabProvider extends st.a<x60.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailViewModel a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/business/LittleBusinessTabProvider$LittleBusinessTabHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lx60/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class LittleBusinessTabHolder extends AIDetailBaseHolder<x60.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AIProductDetailViewModel e;

        @NotNull
        public final LinearLayout f;

        @NotNull
        public final LinearLayout g;

        @NotNull
        public final AppCompatTextView h;

        @NotNull
        public final AppCompatTextView i;

        @NotNull
        public final AppCompatTextView j;

        @NotNull
        public final View k;

        @NotNull
        public final View l;

        @NotNull
        public final j50.a m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LittleBusinessTabHolder(@NotNull View view, @NotNull AIProductDetailViewModel aIProductDetailViewModel) {
            super(view, null);
            i.f(aIProductDetailViewModel, "detailViewModel");
            this.e = aIProductDetailViewModel;
            View viewFindViewById = view.findViewById(2131364878);
            i.e(viewFindViewById, "itemView.findViewById(R.id.ll_tab_1)");
            this.f = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(2131364879);
            i.e(viewFindViewById2, "itemView.findViewById(R.id.ll_tab_2)");
            this.g = (LinearLayout) viewFindViewById2;
            AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131366656);
            i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.id.tab_1)");
            this.h = appCompatTextViewFindViewById;
            AppCompatTextView appCompatTextViewFindViewById2 = view.findViewById(2131366657);
            i.e(appCompatTextViewFindViewById2, "itemView.findViewById(R.id.tab_2)");
            this.i = appCompatTextViewFindViewById2;
            AppCompatTextView appCompatTextViewFindViewById3 = view.findViewById(2131366658);
            i.e(appCompatTextViewFindViewById3, "itemView.findViewById(R.id.tab_2_offers)");
            this.j = appCompatTextViewFindViewById3;
            View viewFindViewById3 = view.findViewById(2131368385);
            i.e(viewFindViewById3, "itemView.findViewById(R.…ittle_business_tab_1_rec)");
            this.k = viewFindViewById3;
            View viewFindViewById4 = view.findViewById(2131368386);
            i.e(viewFindViewById4, "itemView.findViewById(R.…ittle_business_tab_2_rec)");
            this.l = viewFindViewById4;
            this.m = new j50.a(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.floor.business.LittleBusinessTabProvider$LittleBusinessTabHolder$detailTracker$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final Map<String, String> invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "286709511") ? (Map) iSurgeon.surgeon$dispatch("286709511", new Object[]{this}) : j50.a.g.a(this.this$0.e);
                }
            });
        }

        public static void X(LittleBusinessTabHolder littleBusinessTabHolder, JSONObject jSONObject, boolean z, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1916516512")) {
                iSurgeon.surgeon$dispatch("-1916516512", new Object[]{littleBusinessTabHolder, jSONObject, Boolean.valueOf(z), view});
                return;
            }
            i.f(littleBusinessTabHolder, "this$0");
            littleBusinessTabHolder.c0(jSONObject, z);
            j50.a.f(littleBusinessTabHolder.m, "Page_Detail_BDG_C_tab_Click", "B_tab", InitSecurityBridge.BLANK_STRING, null, 24);
            littleBusinessTabHolder.e.k4();
        }

        public static void Y(LittleBusinessTabHolder littleBusinessTabHolder, JSONObject jSONObject, boolean z, View view) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "653842462")) {
                iSurgeon.surgeon$dispatch("653842462", new Object[]{littleBusinessTabHolder, jSONObject, Boolean.valueOf(z), view});
                return;
            }
            i.f(littleBusinessTabHolder, "this$0");
            littleBusinessTabHolder.c0(jSONObject, z);
            try {
                obj = Result.constructor-impl(JSON.parseObject(jSONObject.getString("queryParam")).getString("productId"));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            j50.a.f(littleBusinessTabHolder.m, "Page_Detail_BDG_B_tab_Click", "B_tab", InitSecurityBridge.BLANK_STRING, d.a("businessProductId", (String) obj), 16);
            littleBusinessTabHolder.e.t4();
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            Object obj;
            x60.a aVar2 = (x60.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-698137934")) {
                iSurgeon.surgeon$dispatch("-698137934", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null) {
                return;
            }
            JSONObject jSONObject = (JSONObject) aVar2.N0().r2().d();
            if (i.a(jSONObject != null ? jSONObject.getString("fromCache") : null, "true")) {
                ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
            JSONArray jSONArrayT0 = aVar2.T0();
            if (jSONArrayT0 != null && jSONArrayT0.size() >= 2) {
                AIProductDetailViewModel aIProductDetailViewModel = this.e;
                aIProductDetailViewModel.p4(jSONArrayT0);
                final JSONObject jSONObject2 = jSONArrayT0.getJSONObject(0);
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                final JSONObject jSONObject3 = jSONArrayT0.getJSONObject(1);
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                boolean zA = i.a(jSONObject3.getString("selected"), "true");
                String string = jSONObject2.getString("title");
                AppCompatTextView appCompatTextView = this.h;
                appCompatTextView.setText(string);
                String string2 = jSONObject3.getString("title");
                AppCompatTextView appCompatTextView2 = this.i;
                appCompatTextView2.setText(string2);
                this.j.setText(jSONObject3.getString("subTitle"));
                String strW2 = aIProductDetailViewModel.w2();
                LinearLayout linearLayout = this.g;
                LinearLayout linearLayout2 = this.f;
                View view = this.k;
                View view2 = this.l;
                if (zA) {
                    Z(appCompatTextView2, view2);
                    a0(appCompatTextView, view);
                    final boolean zA2 = i.a(strW2, "1");
                    linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.floor.business.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            LittleBusinessTabProvider.LittleBusinessTabHolder.X(this.a, jSONObject2, zA2, view3);
                        }
                    });
                    linearLayout.setOnClickListener(null);
                    b0("Page_Detail_skuPriceCos_Btab", "skuPriceCos_Btab");
                    aIProductDetailViewModel.t4();
                } else {
                    Z(appCompatTextView, view);
                    a0(appCompatTextView2, view2);
                    final boolean zA3 = i.a(strW2, "2");
                    linearLayout2.setOnClickListener(null);
                    linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.floor.business.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            LittleBusinessTabProvider.LittleBusinessTabHolder.Y(this.a, jSONObject3, zA3, view3);
                        }
                    });
                    b0("Page_Detail_skuPriceCos", "skuPriceCos");
                    aIProductDetailViewModel.k4();
                }
                if (!zA) {
                    jSONObject2 = jSONObject3;
                }
                try {
                    obj = Result.constructor-impl(JSON.parseObject(jSONObject2.getString("queryParam")).getString("productId"));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                String str = (String) (Result.isFailure-impl(obj) ? null : obj);
                String string3 = jSONObject2.getString("queryParam");
                if (str != null && str.length() != 0 && string3 != null && string3.length() != 0) {
                    aIProductDetailViewModel.L3(str, string3);
                }
                j50.a.b(this.m, "Page_Detail_BDG_C_tab_Exposure", "C_tab", null, d.a("businessProductId", aIProductDetailViewModel.F2()), null, 20);
                j50.a.b(this.m, "Page_Detail_BDG_B_tab_Exposure", "B_tab", null, d.a("businessProductId", aIProductDetailViewModel.F2()), null, 20);
            }
        }

        public final void Z(AppCompatTextView appCompatTextView, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1559824895")) {
                iSurgeon.surgeon$dispatch("1559824895", new Object[]{this, appCompatTextView, view});
                return;
            }
            appCompatTextView.setTextColor(Color.parseColor("#191919"));
            appCompatTextView.setTypeface(Typeface.defaultFromStyle(1));
            view.setVisibility(0);
        }

        public final void a0(AppCompatTextView appCompatTextView, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-412434984")) {
                iSurgeon.surgeon$dispatch("-412434984", new Object[]{this, appCompatTextView, view});
                return;
            }
            appCompatTextView.setTextColor(Color.parseColor("#979797"));
            appCompatTextView.setTypeface(Typeface.defaultFromStyle(0));
            view.setVisibility(8);
        }

        public final void b0(String str, String str2) {
            JSONObject jSONObject;
            JSONObject jSONObject2;
            String string;
            Spannable spannableC;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "318344644")) {
                iSurgeon.surgeon$dispatch("318344644", new Object[]{this, str, str2});
                return;
            }
            try {
                JSONObject jSONObject3 = (JSONObject) this.e.r2().d();
                LinkedHashMap linkedHashMap = null;
                if (jSONObject3 != null && (jSONObject = jSONObject3.getJSONObject("localSyncInfo")) != null && (jSONObject2 = jSONObject.getJSONObject("skuPriceMap")) != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(h0.a(jSONObject2.size()));
                    for (Object obj : jSONObject2.entrySet()) {
                        Object key = ((Map.Entry) obj).getKey();
                        Object value = ((Map.Entry) obj).getValue();
                        JSONObject jSONObject4 = value instanceof JSONObject ? (JSONObject) value : null;
                        JSONObject jSONObject5 = jSONObject4 != null ? jSONObject4.getJSONObject("price") : null;
                        String string2 = jSONObject5 != null ? jSONObject5.getString("priceLocalConfig") : null;
                        String string3 = jSONObject5 != null ? jSONObject5.getString("sellPriceLocal") : null;
                        if (string2 == null || string3 == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        } else {
                            vh0.a aVarE = new vh0.d("detail", string2, string3).e();
                            string = (aVarE == null || (spannableC = aVarE.c()) == null) ? null : spannableC.toString();
                        }
                        linkedHashMap2.put(key, string);
                    }
                    linkedHashMap = linkedHashMap2;
                }
                j50.a.b(this.m, str, str2, null, i0.k(new Pair[]{new Pair(str2, String.valueOf(linkedHashMap))}), null, 20);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        public final void c0(JSONObject jSONObject, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1672716813")) {
                iSurgeon.surgeon$dispatch("-1672716813", new Object[]{this, jSONObject, Boolean.valueOf(z)});
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("switchBack", Boolean.valueOf(z));
                try {
                    Result.constructor-impl(jSONObject2.put("productId", JSON.parseObject(jSONObject.getString("queryParam")).getString("productId")));
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
                jSONObject2.put("queryParam", jSONObject.getString("queryParam"));
                EventCenter eventCenterB = EventCenter.b();
                EventBean eventBeanBuild = EventBean.build(EventType.build("littleBusinessSwitchProduct", SecExceptionCode.SEC_ERROR_INIT_FAILED_GET_ROOTDIR));
                eventBeanBuild.object = jSONObject2;
                eventCenterB.d(eventBeanBuild);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }
    }

    public LittleBusinessTabProvider(@NotNull AIProductDetailViewModel aIProductDetailViewModel) {
        i.f(aIProductDetailViewModel, "detailViewModel");
        this.a = aIProductDetailViewModel;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "988122122")) {
            return (LittleBusinessTabHolder) iSurgeon.surgeon$dispatch("988122122", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559078, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new LittleBusinessTabHolder(viewB, this.a);
    }
}
