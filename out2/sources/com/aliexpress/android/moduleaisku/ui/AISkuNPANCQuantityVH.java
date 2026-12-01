package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.android.moduleaisku.viewmodel.v2;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.cart.anc.biz.components.bottom_carousel.UniBottomCarouselVH;
import com.aliexpress.module.cart.biz.components.bottom_atmosphere.data.PromotionBlockViewItemBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPANCQuantityVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/v2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuNPANCQuantityVH extends AISkuNativeViewHolder<v2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final /* synthetic */ int n = 0;

    @NotNull
    public final View b;
    public final LinearLayout c;

    @NotNull
    public final LinearLayout d;
    public AppCompatTextView e;
    public View f;
    public AISkuQuantityModifyView g;
    public TextView h;
    public TextView i;
    public v2 j;
    public boolean k;

    @NotNull
    public final com.aliexpress.android.aesearch.common.searchbar.repo.n l;
    public int m;

    public static final class a<T> implements androidx.lifecycle.f0<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final a a = new a();

        public final void onChanged(@Nullable T t) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-433266486")) {
                iSurgeon.surgeon$dispatch("-433266486", new Object[]{this, t});
            }
        }
    }

    public static final class b implements AISkuQuantityModifyView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ v2 b;

        public static final class a<T> implements androidx.lifecycle.f0<T> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public static final a a = new a();

            public final void onChanged(@Nullable T t) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1989661005")) {
                    iSurgeon.surgeon$dispatch("-1989661005", new Object[]{this, t});
                }
            }
        }

        public b(v2 v2Var) {
            this.b = v2Var;
        }

        @Override // com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView.b
        public final void a(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1560424978")) {
                iSurgeon.surgeon$dispatch("1560424978", new Object[]{this, Integer.valueOf(i)});
            } else {
                int i2 = AISkuNPANCQuantityVH.n;
                AISkuNPANCQuantityVH.this.c0(this.b, i, -1);
            }
        }

        @Override // com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView.b
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "530289301")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("530289301", new Object[]{this})).booleanValue();
            }
            com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
            v2 v2Var = this.b;
            return zVar.s1((JSONObject) v2Var.N0().o2().d()) && !v2Var.N0().x1(false);
        }

        @Override // com.aliexpress.android.moduleaisku.ui.component.AISkuQuantityModifyView.b
        public final void c(int i) {
            Object objD;
            int iA;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "883429595")) {
                iSurgeon.surgeon$dispatch("883429595", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            v2 v2Var = this.b;
            LiveData<com.aliexpress.android.moduleaisku.viewmodel.c2> liveDataZ0 = v2Var.Z0();
            if (!(liveDataZ0 instanceof androidx.lifecycle.d0) || liveDataZ0.e()) {
                objD = liveDataZ0.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(com.aliexpress.android.moduleaisku.viewmodel.c2.class);
                if (obj == null) {
                    obj = a.a;
                    linkedHashMap.put(com.aliexpress.android.moduleaisku.viewmodel.c2.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = bc0.c.a(liveDataZ0, f0Var, f0Var);
            }
            com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var = (com.aliexpress.android.moduleaisku.viewmodel.c2) objD;
            if (c2Var != null && (iA = c2Var.a()) >= 0 && iA < i) {
                int i2 = AISkuNPANCQuantityVH.n;
                AISkuNPANCQuantityVH.this.d0(v2Var, c2Var);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuNPANCQuantityVH(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        super(view, wVar);
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        this.b = view;
        this.c = (LinearLayout) view.findViewById(2131363362);
        View viewFindViewById = view.findViewById(2131364732);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.ll_ladder_Price)");
        this.d = (LinearLayout) viewFindViewById;
        this.l = new com.aliexpress.android.aesearch.common.searchbar.repo.n(this, 1);
        this.m = -1;
    }

    public static void T(AISkuNPANCQuantityVH aISkuNPANCQuantityVH, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908050742")) {
            iSurgeon.surgeon$dispatch("1908050742", new Object[]{aISkuNPANCQuantityVH, num});
        } else {
            kotlin.jvm.internal.i.f(aISkuNPANCQuantityVH, "this$0");
            g0(aISkuNPANCQuantityVH, num, 0, 4);
        }
    }

    public static void U(AISkuNPANCQuantityVH aISkuNPANCQuantityVH, String str, int i, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063837914")) {
            iSurgeon.surgeon$dispatch("2063837914", new Object[]{aISkuNPANCQuantityVH, str, Integer.valueOf(i), view});
        } else {
            kotlin.jvm.internal.i.f(aISkuNPANCQuantityVH, "this$0");
            g0(aISkuNPANCQuantityVH, kotlin.text.s.h(str), i, 2);
        }
    }

    public static void V(AISkuNPANCQuantityVH aISkuNPANCQuantityVH) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107038369")) {
            iSurgeon.surgeon$dispatch("-107038369", new Object[]{aISkuNPANCQuantityVH});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCQuantityVH, "this$0");
        v2 v2Var = aISkuNPANCQuantityVH.j;
        if (v2Var == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        Integer num = (Integer) v2Var.Y0().d();
        if (num != null) {
            v2 v2Var2 = aISkuNPANCQuantityVH.j;
            if (v2Var2 != null) {
                v2Var2.N0().s1(num.intValue());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public static void W(AISkuNPANCQuantityVH aISkuNPANCQuantityVH, JSONObject jSONObject, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "286754411")) {
            iSurgeon.surgeon$dispatch("286754411", new Object[]{aISkuNPANCQuantityVH, jSONObject, view});
            return;
        }
        kotlin.jvm.internal.i.f(aISkuNPANCQuantityVH, "this$0");
        String string = jSONObject.getString("bulkQuantity");
        kotlin.jvm.internal.i.e(string, "item.getString(\"bulkQuantity\")");
        g0(aISkuNPANCQuantityVH, kotlin.text.s.h(string), 0, 4);
    }

    public static void X(v2 v2Var, AISkuNPANCQuantityVH aISkuNPANCQuantityVH, Integer num) {
        GalaxySKUInfo galaxySKUInfo;
        String strB;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-246561121")) {
            iSurgeon.surgeon$dispatch("-246561121", new Object[]{v2Var, aISkuNPANCQuantityVH, num});
            return;
        }
        kotlin.jvm.internal.i.f(v2Var, "$viewModel");
        kotlin.jvm.internal.i.f(aISkuNPANCQuantityVH, "this$0");
        if (kotlin.jvm.internal.i.a((Boolean) v2Var.N0().G2().d(), Boolean.TRUE)) {
            kotlin.jvm.internal.i.e(num, "it");
            if (num.intValue() <= 0 || (galaxySKUInfo = (GalaxySKUInfo) v2Var.b1().d()) == null || (strB = t.b(galaxySKUInfo)) == null || strB.length() <= 0) {
                return;
            }
            JSONObject jSONObject4 = (JSONObject) v2Var.N0().o2().d();
            if (jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("localSyncInfo")) == null || (jSONObject3 = jSONObject2.getJSONObject("skuQuantityMap")) == null) {
                jSONObject = null;
            } else {
                GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) v2Var.b1().d();
                jSONObject = jSONObject3.getJSONObject(galaxySKUInfo2 != null ? t.b(galaxySKUInfo2) : null);
            }
            if (jSONObject != null) {
                AISkuQuantityModifyView aISkuQuantityModifyView = aISkuNPANCQuantityVH.g;
                if (aISkuQuantityModifyView != null) {
                    aISkuQuantityModifyView.setData(num.intValue(), jSONObject.getIntValue("maxBuyCount"), jSONObject.getIntValue("maxBuyCount"));
                } else {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
            }
        }
    }

    public static void Y(v2 v2Var, AISkuNPANCQuantityVH aISkuNPANCQuantityVH, Integer num) {
        Object objValueOf;
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1212123938")) {
            iSurgeon.surgeon$dispatch("-1212123938", new Object[]{v2Var, aISkuNPANCQuantityVH, num});
            return;
        }
        kotlin.jvm.internal.i.f(v2Var, "$viewModel");
        kotlin.jvm.internal.i.f(aISkuNPANCQuantityVH, "this$0");
        if (com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) v2Var.N0().o2().d())) {
            objValueOf = v2Var.N0().r2();
        } else {
            GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) v2Var.b1().d();
            objValueOf = galaxySKUInfo != null ? Long.valueOf(galaxySKUInfo.getSkuId()) : null;
        }
        if (objValueOf != null) {
            JSONObject jSONObject3 = (JSONObject) v2Var.N0().o2().d();
            JSONObject jSONObject4 = (jSONObject3 == null || (jSONObject = jSONObject3.getJSONObject("localSyncInfo")) == null || (jSONObject2 = jSONObject.getJSONObject("skuQuantityMap")) == null) ? null : jSONObject2.getJSONObject(objValueOf.toString());
            if (jSONObject4 != null) {
                if (!TextUtils.isEmpty(jSONObject4.getString("title"))) {
                    AppCompatTextView appCompatTextView = aISkuNPANCQuantityVH.e;
                    if (appCompatTextView == null) {
                        kotlin.jvm.internal.i.o("tvTitle");
                        throw null;
                    }
                    appCompatTextView.setText(jSONObject4.getString("title"));
                }
                if (TextUtils.isEmpty(jSONObject4.getString("firstLine"))) {
                    TextView textView = aISkuNPANCQuantityVH.h;
                    if (textView == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    textView.setText(InitSecurityBridge.BLANK_STRING);
                    TextView textView2 = aISkuNPANCQuantityVH.h;
                    if (textView2 == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    textView2.setVisibility(8);
                } else {
                    if (Build.VERSION.SDK_INT >= 24) {
                        TextView textView3 = aISkuNPANCQuantityVH.h;
                        if (textView3 == null) {
                            kotlin.jvm.internal.i.o("tvSkuStock");
                            throw null;
                        }
                        textView3.setText(Html.fromHtml(jSONObject4.getString("firstLine"), 63));
                    } else {
                        TextView textView4 = aISkuNPANCQuantityVH.h;
                        if (textView4 == null) {
                            kotlin.jvm.internal.i.o("tvSkuStock");
                            throw null;
                        }
                        textView4.setText(Html.fromHtml(jSONObject4.getString("firstLine")));
                    }
                    try {
                        if (TextUtils.isEmpty(jSONObject4.getString("firstLineColor"))) {
                            TextView textView5 = aISkuNPANCQuantityVH.h;
                            if (textView5 == null) {
                                kotlin.jvm.internal.i.o("tvSkuStock");
                                throw null;
                            }
                            textView5.setTextColor(Color.parseColor("#666666"));
                        } else {
                            TextView textView6 = aISkuNPANCQuantityVH.h;
                            if (textView6 == null) {
                                kotlin.jvm.internal.i.o("tvSkuStock");
                                throw null;
                            }
                            textView6.setTextColor(Color.parseColor(jSONObject4.getString("firstLineColor")));
                        }
                        obj = Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    if (Result.exceptionOrNull-impl(obj) != null) {
                        TextView textView7 = aISkuNPANCQuantityVH.h;
                        if (textView7 == null) {
                            kotlin.jvm.internal.i.o("tvSkuStock");
                            throw null;
                        }
                        textView7.setTextColor(Color.parseColor("#666666"));
                    }
                    TextView textView8 = aISkuNPANCQuantityVH.h;
                    if (textView8 == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    textView8.setVisibility(0);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    TextView textView9 = aISkuNPANCQuantityVH.h;
                    if (textView9 == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    linkedHashMap.put("stock", textView9.toString());
                    String string = jSONObject4.getString("maxBuyCount");
                    linkedHashMap.put("limit", string != null ? string.toString() : null);
                    com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCQuantityVH.S();
                    if (wVarS != null) {
                        com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_SKU_Stock_Exposure", null, "stock", linkedHashMap, false, 50);
                    }
                }
                if (TextUtils.isEmpty(jSONObject4.getString("secondLine"))) {
                    TextView textView10 = aISkuNPANCQuantityVH.i;
                    if (textView10 == null) {
                        kotlin.jvm.internal.i.o("tvSKUStockTips");
                        throw null;
                    }
                    textView10.setText(InitSecurityBridge.BLANK_STRING);
                    TextView textView11 = aISkuNPANCQuantityVH.i;
                    if (textView11 == null) {
                        kotlin.jvm.internal.i.o("tvSKUStockTips");
                        throw null;
                    }
                    textView11.setVisibility(8);
                } else {
                    if (Build.VERSION.SDK_INT >= 24) {
                        TextView textView12 = aISkuNPANCQuantityVH.i;
                        if (textView12 == null) {
                            kotlin.jvm.internal.i.o("tvSKUStockTips");
                            throw null;
                        }
                        textView12.setText(Html.fromHtml(jSONObject4.getString("secondLine"), 63));
                    } else {
                        TextView textView13 = aISkuNPANCQuantityVH.i;
                        if (textView13 == null) {
                            kotlin.jvm.internal.i.o("tvSKUStockTips");
                            throw null;
                        }
                        textView13.setText(Html.fromHtml(jSONObject4.getString("secondLine")));
                    }
                    TextView textView14 = aISkuNPANCQuantityVH.i;
                    if (textView14 == null) {
                        kotlin.jvm.internal.i.o("tvSKUStockTips");
                        throw null;
                    }
                    textView14.setVisibility(0);
                }
                AISkuQuantityModifyView aISkuQuantityModifyView = aISkuNPANCQuantityVH.g;
                if (aISkuQuantityModifyView == null) {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
                Integer numValueOf = (Integer) v2Var.Y0().d();
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(jSONObject4.getIntValue("currentCount"));
                }
                aISkuQuantityModifyView.setData(numValueOf.intValue(), jSONObject4.getIntValue("maxBuyCount"), jSONObject4.getIntValue("maxBuyCount"));
                aISkuNPANCQuantityVH.Z(jSONObject4.getJSONArray("ladderQuantityList"));
            }
        }
    }

    public static void g0(AISkuNPANCQuantityVH aISkuNPANCQuantityVH, Integer num, int i, int i2) {
        JSONObject jSONObject;
        com.aliexpress.android.moduleaisku.util.w wVarS;
        Object objD;
        int iA;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        boolean z = (i2 & 2) == 0;
        if ((i2 & 4) != 0) {
            i = -1;
        }
        aISkuNPANCQuantityVH.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1205957971")) {
            iSurgeon.surgeon$dispatch("1205957971", new Object[]{aISkuNPANCQuantityVH, num, Boolean.valueOf(z), Integer.valueOf(i)});
            return;
        }
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        try {
            v2 v2Var = aISkuNPANCQuantityVH.j;
            if (v2Var == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            JSONObject jSONObject4 = (JSONObject) v2Var.N0().o2().d();
            if (jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("localSyncInfo")) == null || (jSONObject3 = jSONObject2.getJSONObject("skuQuantityMap")) == null) {
                jSONObject = null;
            } else {
                v2 v2Var2 = aISkuNPANCQuantityVH.j;
                if (v2Var2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) v2Var2.b1().d();
                jSONObject = jSONObject3.getJSONObject(galaxySKUInfo != null ? Long.valueOf(galaxySKUInfo.getSkuId()).toString() : null);
            }
            if (jSONObject != null) {
                v2 v2Var3 = aISkuNPANCQuantityVH.j;
                if (v2Var3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                LiveData<com.aliexpress.android.moduleaisku.viewmodel.c2> liveDataZ0 = v2Var3.Z0();
                if (!(liveDataZ0 instanceof androidx.lifecycle.d0) || liveDataZ0.e()) {
                    objD = liveDataZ0.d();
                } else {
                    LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                    Object obj = linkedHashMap.get(com.aliexpress.android.moduleaisku.viewmodel.c2.class);
                    if (obj == null) {
                        obj = r0.a;
                        linkedHashMap.put(com.aliexpress.android.moduleaisku.viewmodel.c2.class, obj);
                    }
                    androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                    liveDataZ0.g(f0Var);
                    objD = liveDataZ0.d();
                    liveDataZ0.k(f0Var);
                }
                com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var = (com.aliexpress.android.moduleaisku.viewmodel.c2) objD;
                IntRange intRangeE = kotlin.ranges.h.e(0, iIntValue);
                Integer numValueOf = c2Var != null ? Integer.valueOf(c2Var.a()) : null;
                if (numValueOf == null || !intRangeE.contains(numValueOf.intValue())) {
                    iA = iIntValue;
                } else {
                    iA = c2Var != null ? c2Var.a() : Integer.MAX_VALUE;
                }
                AISkuQuantityModifyView aISkuQuantityModifyView = aISkuNPANCQuantityVH.g;
                if (aISkuQuantityModifyView == null) {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
                aISkuQuantityModifyView.setData(iA, jSONObject.getIntValue("maxBuyCount"), jSONObject.getIntValue("maxBuyCount"));
            }
            if (z && (wVarS = aISkuNPANCQuantityVH.S()) != null) {
                com.aliexpress.android.moduleaisku.util.w.c(wVarS, "Page_SKUSelecting_BDG_SKU_multipriceselect_Click", null, "multipriceselect", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
            }
            Result.constructor-impl(kotlin.l.a);
            v2 v2Var4 = aISkuNPANCQuantityVH.j;
            if (v2Var4 != null) {
                aISkuNPANCQuantityVH.c0(v2Var4, iIntValue, i);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void Z(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524809705")) {
            iSurgeon.surgeon$dispatch("524809705", new Object[]{this, jSONArray});
            return;
        }
        LinearLayout linearLayout = this.c;
        linearLayout.removeAllViews();
        if (jSONArray == null || !(!jSONArray.isEmpty())) {
            linearLayout.setVisibility(8);
            return;
        }
        wt.f.a aVar = wt.f.a;
        View view = this.b;
        Context context = view.getContext();
        kotlin.jvm.internal.i.e(context, "itemView.context");
        int iA = aVar.a(context, 16.0f);
        Context context2 = view.getContext();
        kotlin.jvm.internal.i.e(context2, "itemView.context");
        int iA2 = aVar.a(context2, 6.0f);
        Context context3 = view.getContext();
        kotlin.jvm.internal.i.e(context3, "itemView.context");
        int iA3 = aVar.a(context3, 25.0f);
        linearLayout.setVisibility(0);
        final int i = 0;
        for (Object obj : kotlin.collections.y.f0(jSONArray, 3)) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            final String str = obj instanceof String ? (String) obj : null;
            if (str != null) {
                TextView textView = new TextView(view.getContext());
                dh0.f.j(textView);
                textView.setTextSize(1, 13.0f);
                textView.setBackgroundResource(2131231033);
                textView.setPadding(iA3, iA2, iA3, iA2);
                if (Build.VERSION.SDK_INT >= 23) {
                    textView.setTextColor(textView.getContext().getColor(2131100417));
                } else {
                    textView.setTextColor(textView.getContext().getResources().getColor(2131100417));
                }
                textView.setText(str);
                boolean z = this.m == i;
                if (z) {
                    AISkuQuantityModifyView aISkuQuantityModifyView = this.g;
                    if (aISkuQuantityModifyView == null) {
                        kotlin.jvm.internal.i.o("quantityView");
                        throw null;
                    }
                    aISkuQuantityModifyView.setSelected(false);
                }
                textView.setSelected(z);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.o0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AISkuNPANCQuantityVH.U(this.a, str, i, view2);
                    }
                });
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginStart(iA);
                linearLayout.addView(textView, layoutParams);
            }
            i = i2;
        }
    }

    public final void a0(v2 v2Var) {
        View view;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485392409")) {
            iSurgeon.surgeon$dispatch("1485392409", new Object[]{this, v2Var});
            return;
        }
        JSONArray jSONArrayT0 = v2Var.T0();
        LinearLayout linearLayout = this.d;
        if (jSONArrayT0 == null || jSONArrayT0.isEmpty()) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        linearLayout.removeAllViews();
        ArrayList<JSONObject> arrayList = new ArrayList();
        Iterator it = jSONArrayT0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            JSONObject jSONObject = next instanceof JSONObject ? (JSONObject) next : null;
            if (jSONObject != null) {
                arrayList.add(jSONObject);
            }
        }
        for (final JSONObject jSONObject2 : arrayList) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1105566861")) {
                view = (View) iSurgeon2.surgeon$dispatch("-1105566861", new Object[]{this, jSONObject2});
            } else {
                View viewInflate = LayoutInflater.from(this.b.getContext()).inflate(2131558728, (ViewGroup) null, false);
                View viewFindViewById = viewInflate.findViewById(2131367744);
                kotlin.jvm.internal.i.e(viewFindViewById, "ladderItemView.findViewById(R.id.tv_price)");
                View viewFindViewById2 = viewInflate.findViewById(2131367529);
                kotlin.jvm.internal.i.e(viewFindViewById2, "ladderItemView.findViewB…(R.id.tv_ladder_quantity)");
                ((TextView) viewFindViewById).setText(jSONObject2.getString("bulkPrice"));
                ((TextView) viewFindViewById2).setText(jSONObject2.getString("bulkQuantityInfo"));
                com.aliexpress.android.moduleaisku.util.w wVarS = S();
                if (wVarS != null) {
                    com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_multipriceselect_Exposure", null, "multipriceselect", null, false, 50);
                }
                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.n0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i) {
                            case 0:
                                AISkuNPANCQuantityVH.W((AISkuNPANCQuantityVH) this, (JSONObject) jSONObject2, view2);
                                break;
                            case 1:
                                UniBottomCarouselVH.VH.Y((UniBottomCarouselVH.VH) this, (PromotionBlockViewItemBean) jSONObject2, view2);
                                break;
                            default:
                                com.aliexpress.module.cart.widget.n.q((com.aliexpress.module.cart.widget.n) this, (com.aliexpress.module.cart.widget.r.a) jSONObject2, view2);
                                break;
                        }
                    }
                });
                view = viewInflate;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.aliexpress.android.moduleaisku.util.d.a(105), com.aliexpress.android.moduleaisku.util.d.a(48));
            layoutParams.setMarginEnd(com.aliexpress.android.moduleaisku.util.d.a(8));
            kotlin.l lVar = kotlin.l.a;
            linearLayout.addView(view, layoutParams);
        }
    }

    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final void onBind(@Nullable v2 v2Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275345153")) {
            iSurgeon.surgeon$dispatch("-275345153", new Object[]{this, v2Var});
            return;
        }
        if (v2Var == null) {
            return;
        }
        this.j = v2Var;
        try {
            a0(v2Var);
            androidx.lifecycle.x owner = getOwner();
            View view = this.b;
            if (owner != null) {
                kotlin.jvm.internal.i.e(view, "itemView");
                e0(v2Var, view, owner);
                if (!this.k) {
                    v2Var.N0().t2().f(owner, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaisku.ui.m0
                        public final void onChanged(Object obj) {
                            AISkuNPANCQuantityVH.T(this.a, (Integer) obj);
                        }
                    });
                    this.k = true;
                }
            }
            if (!kotlin.jvm.internal.i.a(v2Var.N0().j2().d(), Boolean.TRUE)) {
                kotlin.jvm.internal.i.e(view, "itemView");
                f0(v2Var, view);
            }
            AISkuQuantityModifyView aISkuQuantityModifyView = this.g;
            if (aISkuQuantityModifyView == null) {
                kotlin.jvm.internal.i.o("quantityView");
                throw null;
            }
            aISkuQuantityModifyView.setSelected(true);
            Z(v2Var.U0());
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void c0(v2 v2Var, int i, int i2) {
        Object objD;
        int iB;
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579770433")) {
            iSurgeon.surgeon$dispatch("579770433", new Object[]{this, v2Var, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (!com.aliexpress.android.moduleaisku.util.z.a.s1((JSONObject) v2Var.N0().o2().d()) || v2Var.N0().x1(false)) {
            com.aliexpress.android.moduleaisku.util.w wVarS = S();
            if (wVarS != null) {
                com.aliexpress.android.moduleaisku.util.w.c(wVarS, "BDG_SKU_Quantity_Change_Click", null, "number", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
            }
            LiveData<com.aliexpress.android.moduleaisku.viewmodel.c2> liveDataZ0 = v2Var.Z0();
            if (!(liveDataZ0 instanceof androidx.lifecycle.d0) || liveDataZ0.e()) {
                objD = liveDataZ0.d();
            } else {
                LinkedHashMap linkedHashMap = com.alibaba.arch.lifecycle.d.a;
                Object obj = linkedHashMap.get(com.aliexpress.android.moduleaisku.viewmodel.c2.class);
                if (obj == null) {
                    obj = a.a;
                    linkedHashMap.put(com.aliexpress.android.moduleaisku.viewmodel.c2.class, obj);
                }
                androidx.lifecycle.f0 f0Var = (androidx.lifecycle.f0) obj;
                objD = bc0.c.a(liveDataZ0, f0Var, f0Var);
            }
            com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var = (com.aliexpress.android.moduleaisku.viewmodel.c2) objD;
            if (c2Var == null) {
                return;
            }
            int iA = c2Var.a();
            if (iA < 0 || iA >= i) {
                iB = i;
            } else {
                iB = c2Var.a();
                d0(v2Var, c2Var);
            }
            if (i < c2Var.b()) {
                iB = c2Var.b();
                com.aliexpress.service.utils.m.b(this.b.getContext(), v2Var.c1());
            }
            Integer num = (Integer) v2Var.Y0().d();
            if (num == null) {
                num = 1;
            }
            if (iB > num.intValue()) {
                v2Var.N0().P3();
                z = true;
            } else {
                z = false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            v2Var.Y0().m(iB > 0 ? Integer.valueOf(iB) : 1);
            v2Var.N0().E3(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            AISkuPanelViewModel.t1(v2Var.N0(), "ChangeQuantity", 1);
            Boolean bool = (Boolean) v2Var.N0().G2().d();
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.i.a(bool, bool2)) {
                if (z) {
                    v2Var.N0().k2().m(bool2);
                }
                AISkuQuantityModifyView aISkuQuantityModifyView = this.g;
                if (aISkuQuantityModifyView == null) {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
                com.aliexpress.android.aesearch.common.searchbar.repo.n nVar = this.l;
                aISkuQuantityModifyView.removeCallbacks(nVar);
                AISkuQuantityModifyView aISkuQuantityModifyView2 = this.g;
                if (aISkuQuantityModifyView2 == null) {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
                aISkuQuantityModifyView2.postDelayed(nVar, 500L);
            }
            int i3 = this.m;
            this.m = i2;
            if (i3 != i2) {
                LinearLayout linearLayout = this.c;
                if (i3 == -1) {
                    AISkuQuantityModifyView aISkuQuantityModifyView3 = this.g;
                    if (aISkuQuantityModifyView3 == null) {
                        kotlin.jvm.internal.i.o("quantityView");
                        throw null;
                    }
                    aISkuQuantityModifyView3.setSelected(false);
                } else {
                    View childAt = linearLayout != null ? linearLayout.getChildAt(i3) : null;
                    if (childAt != null) {
                        childAt.setSelected(false);
                    }
                }
                if (i2 != -1) {
                    View childAt2 = linearLayout != null ? linearLayout.getChildAt(i2) : null;
                    if (childAt2 == null) {
                        return;
                    }
                    childAt2.setSelected(true);
                    return;
                }
                AISkuQuantityModifyView aISkuQuantityModifyView4 = this.g;
                if (aISkuQuantityModifyView4 != null) {
                    aISkuQuantityModifyView4.setSelected(true);
                } else {
                    kotlin.jvm.internal.i.o("quantityView");
                    throw null;
                }
            }
        }
    }

    public final void d0(v2 v2Var, com.aliexpress.android.moduleaisku.viewmodel.c2 c2Var) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436210714")) {
            iSurgeon.surgeon$dispatch("-436210714", new Object[]{this, v2Var, c2Var});
            return;
        }
        GalaxySKUInfo galaxySKUInfo = (GalaxySKUInfo) v2Var.b1().d();
        String string = null;
        if ((galaxySKUInfo != null ? t.b(galaxySKUInfo) : null) != null) {
            JSONObject jSONObject4 = (JSONObject) v2Var.N0().o2().d();
            if (jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("localSyncInfo")) == null || (jSONObject3 = jSONObject2.getJSONObject("skuQuantityMap")) == null) {
                jSONObject = null;
            } else {
                GalaxySKUInfo galaxySKUInfo2 = (GalaxySKUInfo) v2Var.b1().d();
                jSONObject = jSONObject3.getJSONObject(galaxySKUInfo2 != null ? t.b(galaxySKUInfo2) : null);
            }
            if (jSONObject != null) {
                string = jSONObject.getString("maxLimitCountToast");
            }
        }
        String strW0 = v2Var.W0();
        View view = this.b;
        if (strW0 != null && strW0.length() > 0) {
            com.aliexpress.service.utils.m.b(view.getContext(), v2Var.W0());
        } else if (string == null || string.length() <= 0) {
            com.aliexpress.service.utils.m.b(view.getContext(), com.aliexpress.android.moduleaisku.util.j.a(com.aidc.immortal.a.a.getString(2131890940), Integer.valueOf(c2Var.a())));
        } else {
            com.aliexpress.service.utils.m.b(view.getContext(), string);
        }
    }

    public final void e0(final v2 v2Var, View view, androidx.lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1537753361")) {
            iSurgeon.surgeon$dispatch("-1537753361", new Object[]{this, v2Var, view, xVar});
            return;
        }
        View viewFindViewById = view.findViewById(2131366072);
        kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.rl_sku_quantity)");
        this.f = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364856);
        kotlin.jvm.internal.i.e(viewFindViewById2, "rootView.findViewById(R.id.ll_sku_quantity_button)");
        this.g = (AISkuQuantityModifyView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367947);
        kotlin.jvm.internal.i.e(viewFindViewById3, "rootView.findViewById(R.id.tv_sku_stock)");
        this.h = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131367949);
        kotlin.jvm.internal.i.e(viewFindViewById4, "rootView.findViewById(R.id.tv_sku_tips)");
        this.i = (TextView) viewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367946);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "rootView.findViewById(R.id.tv_sku_quantity_title)");
        this.e = appCompatTextViewFindViewById;
        v2Var.N0().T2().f(xVar, new androidx.lifecycle.f0(this) { // from class: com.aliexpress.android.moduleaisku.ui.p0
            public final /* synthetic */ AISkuNPANCQuantityVH b;

            {
                this.b = this;
            }

            public final void onChanged(Object obj) {
                AISkuNPANCQuantityVH.Y(v2Var, this.b, (Integer) obj);
            }
        });
        v2Var.Y0().f(xVar, new androidx.lifecycle.f0(this) { // from class: com.aliexpress.android.moduleaisku.ui.q0
            public final /* synthetic */ AISkuNPANCQuantityVH b;

            {
                this.b = this;
            }

            public final void onChanged(Object obj) {
                AISkuNPANCQuantityVH.X(v2Var, this.b, (Integer) obj);
            }
        });
        AISkuQuantityModifyView aISkuQuantityModifyView = this.g;
        if (aISkuQuantityModifyView != null) {
            aISkuQuantityModifyView.setOnTextChangeListener(new b(v2Var));
        } else {
            kotlin.jvm.internal.i.o("quantityView");
            throw null;
        }
    }

    public final void f0(v2 v2Var, View view) {
        Integer numValueOf;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028404758")) {
            iSurgeon.surgeon$dispatch("2028404758", new Object[]{this, v2Var, view});
            return;
        }
        View viewFindViewById = view.findViewById(2131366072);
        kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.rl_sku_quantity)");
        this.f = viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131364856);
        kotlin.jvm.internal.i.e(viewFindViewById2, "rootView.findViewById(R.id.ll_sku_quantity_button)");
        this.g = (AISkuQuantityModifyView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131367947);
        kotlin.jvm.internal.i.e(viewFindViewById3, "rootView.findViewById(R.id.tv_sku_stock)");
        this.h = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131367949);
        kotlin.jvm.internal.i.e(viewFindViewById4, "rootView.findViewById(R.id.tv_sku_tips)");
        this.i = (TextView) viewFindViewById4;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131367946);
        kotlin.jvm.internal.i.e(appCompatTextViewFindViewById, "rootView.findViewById(R.id.tv_sku_quantity_title)");
        this.e = appCompatTextViewFindViewById;
        if (!TextUtils.isEmpty(v2Var.getTitle())) {
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView == null) {
                kotlin.jvm.internal.i.o("tvTitle");
                throw null;
            }
            appCompatTextView.setText(v2Var.getTitle());
        }
        if (TextUtils.isEmpty(v2Var.P0())) {
            TextView textView = this.h;
            if (textView == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView.setText(InitSecurityBridge.BLANK_STRING);
            TextView textView2 = this.h;
            if (textView2 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView2.setVisibility(8);
        } else {
            if (Build.VERSION.SDK_INT >= 24) {
                TextView textView3 = this.h;
                if (textView3 == null) {
                    kotlin.jvm.internal.i.o("tvSkuStock");
                    throw null;
                }
                textView3.setText(Html.fromHtml(v2Var.P0(), 63));
            } else {
                TextView textView4 = this.h;
                if (textView4 == null) {
                    kotlin.jvm.internal.i.o("tvSkuStock");
                    throw null;
                }
                textView4.setText(Html.fromHtml(v2Var.P0()));
            }
            try {
                if (TextUtils.isEmpty(v2Var.S0())) {
                    TextView textView5 = this.h;
                    if (textView5 == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    textView5.setTextColor(Color.parseColor("#666666"));
                } else {
                    TextView textView6 = this.h;
                    if (textView6 == null) {
                        kotlin.jvm.internal.i.o("tvSkuStock");
                        throw null;
                    }
                    textView6.setTextColor(Color.parseColor(v2Var.S0()));
                }
                obj = Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                TextView textView7 = this.h;
                if (textView7 == null) {
                    kotlin.jvm.internal.i.o("tvSkuStock");
                    throw null;
                }
                textView7.setTextColor(Color.parseColor("#666666"));
            }
            TextView textView8 = this.h;
            if (textView8 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            textView8.setVisibility(0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TextView textView9 = this.h;
            if (textView9 == null) {
                kotlin.jvm.internal.i.o("tvSkuStock");
                throw null;
            }
            linkedHashMap.put("stock", textView9.toString());
            linkedHashMap.put("limit", String.valueOf(v2Var.V0()));
            com.aliexpress.android.moduleaisku.util.w wVarS = S();
            if (wVarS != null) {
                com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_SKU_Stock_Exposure", null, "stock", linkedHashMap, false, 50);
            }
        }
        if (TextUtils.isEmpty(v2Var.a1())) {
            TextView textView10 = this.i;
            if (textView10 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView10.setText(InitSecurityBridge.BLANK_STRING);
            TextView textView11 = this.i;
            if (textView11 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView11.setVisibility(8);
        } else {
            if (Build.VERSION.SDK_INT >= 24) {
                TextView textView12 = this.i;
                if (textView12 == null) {
                    kotlin.jvm.internal.i.o("tvSKUStockTips");
                    throw null;
                }
                textView12.setText(Html.fromHtml(v2Var.a1(), 63));
            } else {
                TextView textView13 = this.i;
                if (textView13 == null) {
                    kotlin.jvm.internal.i.o("tvSKUStockTips");
                    throw null;
                }
                textView13.setText(Html.fromHtml(v2Var.a1()));
            }
            TextView textView14 = this.i;
            if (textView14 == null) {
                kotlin.jvm.internal.i.o("tvSKUStockTips");
                throw null;
            }
            textView14.setVisibility(0);
        }
        if (!kotlin.jvm.internal.i.a(v2Var.N0().G2().d(), Boolean.TRUE) || !com.aliexpress.android.moduleaisku.util.z.a.J() || (numValueOf = (Integer) v2Var.Y0().d()) == null) {
            numValueOf = Integer.valueOf(v2Var.O0());
        }
        int iIntValue = numValueOf.intValue();
        AISkuQuantityModifyView aISkuQuantityModifyView = this.g;
        if (aISkuQuantityModifyView == null) {
            kotlin.jvm.internal.i.o("quantityView");
            throw null;
        }
        aISkuQuantityModifyView.setLimitData(iIntValue, v2Var.X0(), v2Var.V0());
        String strC1 = v2Var.c1();
        if (strC1 != null) {
            AISkuQuantityModifyView aISkuQuantityModifyView2 = this.g;
            if (aISkuQuantityModifyView2 != null) {
                aISkuQuantityModifyView2.setMinLimitToast(strC1);
            } else {
                kotlin.jvm.internal.i.o("quantityView");
                throw null;
            }
        }
    }
}
