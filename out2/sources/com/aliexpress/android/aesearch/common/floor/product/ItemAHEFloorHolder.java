package com.aliexpress.android.aesearch.common.floor.product;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.g;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetRefreshOption;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.api.StorageApi;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.IShopCartService;
import d61.f;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.q;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.p;
import kv1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/common/floor/product/ItemAHEFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/common/floor/product/d;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ItemAHEFloorHolder extends ANCHolder<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FrameLayout a;

    @Nullable
    public final x0 b;

    @Nullable
    public final RecyclerView c;

    @NotNull
    public final a d;

    @Nullable
    public AHERootView e;

    @Nullable
    public FrameLayout f;

    @Nullable
    public com.aliexpress.android.aesearch.common.ahe.handler.e g;
    public boolean h;

    @Nullable
    public d i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemAHEFloorHolder(@NotNull FrameLayout frameLayout, @Nullable x0 x0Var, @Nullable RecyclerView recyclerView, @NotNull a aVar) {
        super(frameLayout);
        i.f(aVar, "callbacks");
        this.a = frameLayout;
        this.b = x0Var;
        this.c = recyclerView;
        this.d = aVar;
    }

    public static void S(ItemAHEFloorHolder itemAHEFloorHolder, ItemAHEFloorHolder$showModal$1 itemAHEFloorHolder$showModal$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-84722328")) {
            iSurgeon.surgeon$dispatch("-84722328", new Object[]{itemAHEFloorHolder, itemAHEFloorHolder$showModal$1});
            return;
        }
        i.f(itemAHEFloorHolder, "this$0");
        if (itemAHEFloorHolder.h) {
            itemAHEFloorHolder$showModal$1.invoke();
        }
    }

    public static l T(x0 x0Var, AHETemplateItem aHETemplateItem, ItemAHEFloorHolder itemAHEFloorHolder, ItemAHEFloorHolder$showModal$1 itemAHEFloorHolder$showModal$1, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822892871")) {
            return (l) iSurgeon.surgeon$dispatch("-822892871", new Object[]{x0Var, aHETemplateItem, itemAHEFloorHolder, itemAHEFloorHolder$showModal$1, eVar});
        }
        i.f(x0Var, "$engine");
        i.f(itemAHEFloorHolder, "this$0");
        try {
            AHEngine aHEngineH = x0Var.h();
            if (aHEngineH != null) {
                aHEngineH.k(q.b(aHETemplateItem));
            }
            new Handler(Looper.getMainLooper()).post(new ar0.e(itemAHEFloorHolder, itemAHEFloorHolder$showModal$1, 1));
            return l.a;
        } catch (Exception unused) {
            itemAHEFloorHolder.h = false;
            return l.a;
        }
    }

    public void U(float f, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1276129659")) {
            iSurgeon.surgeon$dispatch("1276129659", new Object[]{this, Integer.valueOf(i), Float.valueOf(f)});
            return;
        }
        FrameLayout frameLayout = this.a;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = (f <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT || f > 2.0f || i <= 0) ? -2 : (int) (i * f);
        frameLayout.setLayoutParams(layoutParams);
    }

    public final void V(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "918989784")) {
            iSurgeon.surgeon$dispatch("918989784", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            layoutParams.setFullSpan(z);
        }
    }

    @NotNull
    public final JSONObject W(@NotNull d dVar, int i) {
        JSONObject floatingbarData;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "944480041")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("944480041", new Object[]{this, dVar, Integer.valueOf(i)});
        }
        i.f(dVar, "viewModel");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("__nxType__", IGlobalHouyiService.Constant.TYPE_AHE);
        JSONObject jSONObjectY0 = dVar.y0();
        Object objClone = jSONObjectY0 != null ? jSONObjectY0.clone() : null;
        JSONObject jSONObject3 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("descriptionUtLogMap", dVar.V0());
        jSONObject2.put("model", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        Context context = this.a.getContext();
        ky.a aVar = ky.a.a;
        i.e(context, "context");
        jSONObject4.put("width", Integer.valueOf(aVar.c(context, dVar.d1(), dVar.o1())));
        jSONObject4.put("containerWidth", Integer.valueOf(o6.d.m(i * 1.0f, context)));
        jSONObject4.put("layoutStyle", Integer.valueOf(dVar.a1()));
        jSONObject4.put("index", Integer.valueOf(getSectionPosition()));
        jSONObject4.put("rn", dVar.j1());
        if (dVar.e1() != null) {
            jSONObject4.put("pageInfo", dVar.e1());
        }
        jSONObject4.put("srp_pos", String.valueOf(dVar.f1()));
        jSONObject4.put("spmB", "productlist");
        jSONObject4.put("pageName", "Page_ProductList");
        String strG = tg0.e.q().g();
        String str = InitSecurityBridge.BLANK_STRING;
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject4.put("countryId", strG);
        String appLanguage = tg0.i.e().getAppLanguage();
        if (appLanguage != null) {
            str = appLanguage;
        }
        jSONObject4.put("language", str);
        if (dVar.g1() >= 6) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("isFadeIn", "1");
            jSONObject4.put("transform", jSONObject5);
        }
        if (dVar.W0()) {
            JSONObject jSONObject6 = jSONObject4.getJSONObject("refreshStatus");
            if (jSONObject6 == null) {
                jSONObject6 = new JSONObject();
            }
            jSONObject6.put("confirmDsaImageStatus", "true");
            jSONObject4.put("refreshStatus", jSONObject6);
        }
        jSONObject4.put("wishList", e.b.a().a());
        if (dVar.X0()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2017796180")) {
                iSurgeon2.surgeon$dispatch("-2017796180", new Object[]{this, jSONObject4});
            } else {
                try {
                    IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                    if (serviceInstance != null && (floatingbarData = serviceInstance.getFloatingbarData(h0.b(new Pair("siteType", "island")))) != null && (jSONObject = floatingbarData.getJSONObject("selectedItem")) != null) {
                        jSONObject4.put("shoppingCartData", jSONObject);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Z(dVar, jSONObject4, jSONObject3);
        jSONObject2.put(INoCaptchaComponent.status, jSONObject4);
        Object objClone2 = dVar.m1().clone();
        JSONObject jSONObject7 = objClone2 instanceof JSONObject ? (JSONObject) objClone2 : null;
        if (jSONObject7 == null) {
            jSONObject7 = new JSONObject();
        }
        jSONObject2.put(StorageApi.NAME, jSONObject7);
        return jSONObject2;
    }

    public int X(@NotNull Context context, @Nullable RecyclerView recyclerView, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-304824542")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-304824542", new Object[]{this, context, recyclerView, dVar})).intValue();
        }
        i.f(dVar, "viewModel");
        return ky.a.a.a(context, recyclerView, dVar.o1(), dVar.p1());
    }

    @Nullable
    public final com.aliexpress.android.aesearch.common.ahe.handler.e Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "160182364") ? (com.aliexpress.android.aesearch.common.ahe.handler.e) iSurgeon.surgeon$dispatch("160182364", new Object[]{this}) : this.g;
    }

    public void Z(@NotNull d dVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-325957105")) {
            iSurgeon.surgeon$dispatch("-325957105", new Object[]{this, dVar, jSONObject, jSONObject2});
        } else {
            i.f(dVar, "viewModel");
        }
    }

    @NotNull
    public final a a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2039033084") ? (a) iSurgeon.surgeon$dispatch("2039033084", new Object[]{this}) : this.d;
    }

    @NotNull
    public final FrameLayout b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "221133757") ? (FrameLayout) iSurgeon.surgeon$dispatch("221133757", new Object[]{this}) : this.a;
    }

    @Nullable
    public final x0 c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "866154639") ? (x0) iSurgeon.surgeon$dispatch("866154639", new Object[]{this}) : this.b;
    }

    @Nullable
    public x4.c d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446871024")) {
            return (x4.c) iSurgeon.surgeon$dispatch("1446871024", new Object[]{this});
        }
        return null;
    }

    public final void e0(AHERootView aHERootView) {
        boolean zIsDebug = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287480763")) {
            iSurgeon.surgeon$dispatch("-287480763", new Object[]{this, aHERootView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-139638034")) {
            zIsDebug = ((Boolean) iSurgeon2.surgeon$dispatch("-139638034", new Object[]{this})).booleanValue();
        } else {
            try {
                zIsDebug = y51.c.b().a().isDebug();
            } catch (Throwable unused) {
            }
        }
        if (zIsDebug) {
            return;
        }
        if (aHERootView != null) {
            ViewParent parent = aHERootView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(aHERootView);
            }
            if (this.e == aHERootView) {
                this.e = null;
            }
        }
        this.a.setVisibility(8);
    }

    public void f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770560147")) {
            iSurgeon.surgeon$dispatch("-770560147", new Object[]{this});
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder$onBind$13] */
    /* JADX WARN: Type inference failed for: r5v15, types: [com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder$onBind$14] */
    /* JADX WARN: Type inference failed for: r5v16, types: [com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder$onBind$15] */
    /* JADX WARN: Type inference failed for: r5v17, types: [com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder$onBind$16] */
    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void onBind(@Nullable final d dVar) {
        Object obj;
        Map<String, AHETemplateItem> mapA;
        a aVar = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833708330")) {
            iSurgeon.surgeon$dispatch("1833708330", new Object[]{this, dVar});
            return;
        }
        try {
            ky.b bVar = ky.b.a;
            Set<String> setKeySet = null;
            if (bVar.b()) {
                StringBuilder sb = new StringBuilder();
                sb.append(ky.b.a("ItemAHEFloorHolder"));
                sb.append(": ");
                StringBuilder sb2 = new StringBuilder("onBind: viewModel=");
                sb2.append(dVar != null ? Integer.valueOf(dVar.hashCode()) : null);
                sb2.append(", position=");
                sb2.append(dVar != null ? Integer.valueOf(dVar.g1()) : null);
                sb2.append(", productId=");
                sb2.append(dVar != null ? dVar.h1() : null);
                sb2.append(", adapterPos=");
                sb2.append(getBindingAdapterPosition());
                sb2.append(", renderSuccess=");
                sb2.append(dVar != null ? Boolean.valueOf(dVar.i1()) : null);
                sb2.append(", isFullSpan=");
                sb2.append(dVar != null ? Boolean.valueOf(dVar.o1()) : null);
                sb.append(sb2.toString());
                System.out.println((Object) sb.toString());
            }
            if (dVar == null) {
                return;
            }
            l0();
            dVar.b1().clear();
            x0 x0Var = this.b;
            FrameLayout frameLayout = this.a;
            if (x0Var == null) {
                frameLayout.setVisibility(8);
                return;
            }
            V(dVar.o1());
            boolean zJ0 = j0(dVar, getBindingAdapterPosition());
            AHETemplateItem aHETemplateItemT0 = dVar.T0();
            if (aHETemplateItemT0 == null) {
                if (zJ0) {
                    if (bVar.b()) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(ky.b.a("ItemAHEFloorHolder"));
                        sb3.append(": ");
                        sb3.append("bind snapshot " + dVar.g1());
                        System.out.println((Object) sb3.toString());
                        return;
                    }
                    return;
                }
                StringBuilder sb4 = new StringBuilder();
                sb4.append(dVar.getTItemType());
                sb4.append(", aheTemplateMap=");
                fy.a aVarO0 = dVar.O0();
                if (aVarO0 != null && (mapA = aVarO0.a()) != null) {
                    setKeySet = mapA.keySet();
                }
                sb4.append(setKeySet);
                qx.a.a.a("ProductList", "10006", sb4.toString(), null);
                frameLayout.setVisibility(8);
                return;
            }
            Set<String> setF = x0Var.f(aHETemplateItemT0);
            if (setF == null) {
                AHEngine aHEngineH = x0Var.h();
                setF = aHEngineH != null ? aHEngineH.l(aHETemplateItemT0) : null;
            }
            if (setF == null) {
                frameLayout.setVisibility(8);
                return;
            }
            frameLayout.setVisibility(0);
            Context context = frameLayout.getContext();
            i.e(context, "context");
            int iX = X(context, this.c, dVar);
            if (iX <= 0) {
                StringBuilder sb5 = new StringBuilder("result is null : ");
                sb5.append(iX == 0);
                qx.a.a.a("ProductList", "30004", sb5.toString(), null);
            }
            U(dVar.U0(), iX);
            JSONObject jSONObjectW = W(dVar, iX);
            dVar.m1().put("playPriceAnim", "false");
            AHERootView aHERootView = this.e;
            if (aHERootView == null) {
                f0 f0VarK = x0Var.k(context, setF);
                if (!f0VarK.c() && (obj = f0VarK.a) != null) {
                    AHERootView aHERootView2 = (AHERootView) obj;
                    this.e = aHERootView2;
                    h0(aHERootView2);
                    if (zJ0) {
                        frameLayout.addView((View) this.e, 0);
                    } else {
                        frameLayout.addView(this.e);
                    }
                    f0();
                }
                e0((AHERootView) f0VarK.a);
                return;
            }
            h0(aHERootView);
            AHERootView aHERootView3 = this.e;
            if (aHERootView3 == null) {
                return;
            }
            aHERootView3.setAHETemplateItem(setF);
            com.aliexpress.android.aesearch.common.ahe.handler.e eVar = new com.aliexpress.android.aesearch.common.ahe.handler.e(frameLayout, aVar.q(), aVar.e());
            eVar.N(new p<String, String, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((String) obj2, (String) obj3);
                    return l.a;
                }

                public final void invoke(@NotNull String str, @NotNull String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "485789007")) {
                        iSurgeon2.surgeon$dispatch("485789007", new Object[]{this, str, str2});
                        return;
                    }
                    i.f(str, "name");
                    i.f(str2, "type");
                    if (dVar.Y0()) {
                        this.t0(dVar, str, str2);
                    }
                }
            });
            eVar.y(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m379invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m379invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1898184474")) {
                        iSurgeon2.surgeon$dispatch("1898184474", new Object[]{this});
                    } else {
                        ItemAHEFloorHolder.this.l0();
                        dVar.b1().clear();
                    }
                }
            });
            eVar.C(new kv1.q<String, JSONObject, Integer, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((String) obj2, (JSONObject) obj3, ((Number) obj4).intValue());
                    return l.a;
                }

                public final void invoke(@Nullable String str, @NotNull JSONObject jSONObject, int i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1495619414")) {
                        iSurgeon2.surgeon$dispatch("1495619414", new Object[]{this, str, jSONObject, Integer.valueOf(i)});
                        return;
                    }
                    i.f(jSONObject, "extInfo");
                    kv1.q<String, JSONObject, wx.a, l> qVarF = ItemAHEFloorHolder.this.a0().f();
                    if (qVarF != null) {
                        qVarF.invoke(str, jSONObject, dVar);
                    }
                }
            });
            eVar.E(new p<String, JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((String) obj2, (JSONObject) obj3);
                    return l.a;
                }

                public final void invoke(@NotNull String str, @NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-991737458")) {
                        iSurgeon2.surgeon$dispatch("-991737458", new Object[]{this, str, jSONObject});
                        return;
                    }
                    i.f(str, DialogData.ActionBtn.ACTION_URL);
                    i.f(jSONObject, "imageData");
                    p<String, JSONObject, l> pVarG = ItemAHEFloorHolder.this.a0().g();
                    if (pVarG != null) {
                        pVarG.invoke(str, jSONObject);
                    }
                }
            });
            eVar.M(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1755165031")) {
                        iSurgeon2.surgeon$dispatch("-1755165031", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarH = ItemAHEFloorHolder.this.a0().h();
                    if (pVarH != null) {
                        pVarH.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.O(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "839061786")) {
                        iSurgeon2.surgeon$dispatch("839061786", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarO = ItemAHEFloorHolder.this.a0().o();
                    if (pVarO != null) {
                        pVarO.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.H(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-861678693")) {
                        iSurgeon2.surgeon$dispatch("-861678693", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarL = ItemAHEFloorHolder.this.a0().l();
                    if (pVarL != null) {
                        pVarL.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.I(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1732548124")) {
                        iSurgeon2.surgeon$dispatch("1732548124", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarN = ItemAHEFloorHolder.this.a0().n();
                    if (pVarN != null) {
                        pVarN.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.F(new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return l.a;
                }

                public final void invoke(@Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1598733034")) {
                        iSurgeon2.surgeon$dispatch("-1598733034", new Object[]{this, str});
                        return;
                    }
                    p<String, d, l> pVarI = ItemAHEFloorHolder.this.a0().i();
                    if (pVarI != null) {
                        pVarI.invoke(str, dVar);
                    }
                }
            });
            eVar.G(new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.11
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return l.a;
                }

                public final void invoke(@Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1587416907")) {
                        iSurgeon2.surgeon$dispatch("-1587416907", new Object[]{this, str});
                        return;
                    }
                    p<String, d, l> pVarK = ItemAHEFloorHolder.this.a0().k();
                    if (pVarK != null) {
                        pVarK.invoke(str, dVar);
                    }
                }
            });
            eVar.P(new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.12
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return l.a;
                }

                public final void invoke(@Nullable String str) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1576100780")) {
                        iSurgeon2.surgeon$dispatch("-1576100780", new Object[]{this, str});
                        return;
                    }
                    p<String, d, l> pVarP = ItemAHEFloorHolder.this.a0().p();
                    if (pVarP != null) {
                        pVarP.invoke(str, dVar);
                    }
                }
            });
            eVar.x(new kv1.q<JSONObject, String, String, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.13
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    invoke((JSONObject) obj2, (String) obj3, (String) obj4);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, @Nullable String str, @NotNull String str2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2057006277")) {
                        iSurgeon2.surgeon$dispatch("-2057006277", new Object[]{this, jSONObject, str, str2});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    i.f(str2, "spmD");
                    r<JSONObject, d, String, String, l> rVarB = ItemAHEFloorHolder.this.a0().b();
                    if (rVarB != null) {
                        rVarB.invoke(jSONObject, dVar, str, str2);
                    }
                }
            });
            eVar.z(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.14
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1995810856")) {
                        iSurgeon2.surgeon$dispatch("1995810856", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarC = ItemAHEFloorHolder.this.a0().c();
                    if (pVarC != null) {
                        pVarC.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.w(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.15
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "295070377")) {
                        iSurgeon2.surgeon$dispatch("295070377", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarA = ItemAHEFloorHolder.this.a0().a();
                    if (pVarA != null) {
                        pVarA.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.A(new kv1.l<JSONObject, l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder.onBind.16
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((JSONObject) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1405670102")) {
                        iSurgeon2.surgeon$dispatch("-1405670102", new Object[]{this, jSONObject});
                        return;
                    }
                    i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    p<JSONObject, d, l> pVarD = ItemAHEFloorHolder.this.a0().d();
                    if (pVarD != null) {
                        pVarD.invoke(jSONObject, dVar);
                    }
                }
            });
            eVar.S(aVar.r());
            this.g = eVar;
            AHERenderOptions aHERenderOptionsA = new AHERenderOptions.a().j(eVar).a();
            aHERenderOptionsA.o(d0());
            if (x0Var.s(context, jSONObjectW, aHERootView3, getBindingAdapterPosition(), aHERenderOptionsA).c()) {
                e0(aHERootView3);
                return;
            }
            dVar.x1();
            this.i = dVar;
            k0(jSONObjectW, dVar);
        } catch (Exception unused) {
            e0(this.e);
        }
    }

    public void h0(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194276714")) {
            iSurgeon.surgeon$dispatch("-1194276714", new Object[]{this, aHERootView});
        }
    }

    public boolean j0(@NotNull d dVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721959239")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-721959239", new Object[]{this, dVar, Integer.valueOf(i)})).booleanValue();
        }
        i.f(dVar, "viewModel");
        return false;
    }

    public void k0(@NotNull JSONObject jSONObject, @NotNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-543493072")) {
            iSurgeon.surgeon$dispatch("-543493072", new Object[]{this, dVar, jSONObject});
            return;
        }
        i.f(dVar, "viewModel");
        i.f(jSONObject, "initData");
        JSONObject jSONObjectC1 = dVar.c1();
        a aVar = this.d;
        if (jSONObjectC1 != null) {
            p<JSONObject, String, l> pVarJ = aVar.j();
            if (pVarJ != null) {
                pVarJ.invoke(jSONObjectC1, dVar.h1());
                return;
            }
            return;
        }
        p<String, Integer, l> pVarM = aVar.m();
        if (pVarM != null) {
            pVarM.invoke(dVar.h1(), Integer.valueOf(dVar.f1()));
        }
    }

    public final void l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-592527648")) {
            iSurgeon.surgeon$dispatch("-592527648", new Object[]{this});
            return;
        }
        this.h = false;
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            this.a.removeView(frameLayout);
        }
        this.f = null;
    }

    public final void m0(@NotNull x0 x0Var, @NotNull d dVar, @NotNull AHETemplateItem aHETemplateItem, @NotNull String str) {
        int measuredHeight;
        Object obj;
        View view;
        com.aliexpress.android.aesearch.common.ahe.handler.e eVar;
        FrameLayout frameLayout = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168129928")) {
            iSurgeon.surgeon$dispatch("-168129928", new Object[]{this, x0Var, dVar, aHETemplateItem, str});
            return;
        }
        i.f(x0Var, "engine");
        i.f(dVar, "viewModel");
        i.f(aHETemplateItem, "templateItem");
        i.f(str, "templateType");
        try {
            Context context = frameLayout.getContext();
            if (frameLayout.getChildCount() > 0 && frameLayout.getChildAt(0).getHeight() > 0) {
                measuredHeight = frameLayout.getChildAt(0).getHeight();
            } else if (frameLayout.getHeight() > 0) {
                measuredHeight = frameLayout.getHeight();
            } else {
                measuredHeight = frameLayout.getMeasuredHeight() > 0 ? frameLayout.getMeasuredHeight() : -1;
            }
            Object objValueOf = measuredHeight > 0 ? Integer.valueOf(o6.d.m(measuredHeight, context)) : Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            ky.a aVar = ky.a.a;
            i.e(context, "context");
            JSONObject jSONObjectW = W(dVar, aVar.a(context, this.c, dVar.o1(), dVar.p1()));
            JSONObject jSONObject = jSONObjectW.getJSONObject(INoCaptchaComponent.status);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("containerHeight", objValueOf);
            jSONObject.put("templateType", str);
            jSONObjectW.put(INoCaptchaComponent.status, jSONObject);
            f0 f0VarK = x0Var.k(context, aHETemplateItem);
            if (!f0VarK.c() && (obj = f0VarK.a) != null && (view = (AHERootView) obj) != null && (eVar = this.g) != null && !x0Var.s(context, jSONObjectW, view, getBindingAdapterPosition(), new AHERenderOptions.a().j(eVar).a()).c()) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                if (measuredHeight <= 0) {
                    measuredHeight = -1;
                }
                frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, measuredHeight));
                frameLayout2.addView(view);
                frameLayout.addView(frameLayout2);
                this.f = frameLayout2;
            }
        } catch (Exception unused) {
        }
    }

    public final void n0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288135830")) {
            iSurgeon.surgeon$dispatch("-288135830", new Object[]{this});
            return;
        }
        ky.b bVar = ky.b.a;
        boolean zB = bVar.b();
        x0 x0Var = this.b;
        if (zB) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("ItemAHEFloorHolder", ": ", "sendAppear: aheRootView=", sb);
            sbA.append(this.e != null);
            sbA.append(", currentViewModel=");
            d dVar = this.i;
            sbA.append(dVar != null ? Integer.valueOf(dVar.hashCode()) : null);
            sbA.append(", productId=");
            d dVar2 = this.i;
            sbA.append(dVar2 != null ? dVar2.h1() : null);
            sbA.append(", position=");
            d dVar3 = this.i;
            sbA.append(dVar3 != null ? Integer.valueOf(dVar3.g1()) : null);
            sbA.append(", engineRouter=");
            System.out.println((Object) a8.a.b(sbA, (x0Var != null ? x0Var.h() : null) != null, sb));
        }
        AHERootView aHERootView = this.e;
        if (aHERootView == null) {
            if (bVar.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "ItemAHEFloorHolder", ": sendAppear: SKIP - aheRootView is null"));
                return;
            }
            return;
        }
        d dVar4 = this.i;
        if (dVar4 == null) {
            if (bVar.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "ItemAHEFloorHolder", ": sendAppear: SKIP - currentViewModel is null"));
                return;
            }
            return;
        }
        AHEngine aHEngineH = x0Var != null ? x0Var.h() : null;
        if (aHEngineH == null) {
            if (bVar.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "ItemAHEFloorHolder", ": sendAppear: SKIP - engineRouter.engine is null"));
                return;
            }
            return;
        }
        if (dVar4.m1().getBooleanValue("isExpose")) {
            if (bVar.b()) {
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("ItemAHEFloorHolder", ": ", "sendAppear: SKIP - already exposed, productId=", sb2);
                sbA2.append(dVar4.h1());
                sb2.append(sbA2.toString());
                System.out.println((Object) sb2.toString());
                return;
            }
            return;
        }
        if (bVar.b()) {
            StringBuilder sb3 = new StringBuilder();
            StringBuilder sbA3 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("ItemAHEFloorHolder", ": ", "sendAppear: FIRE onRootViewAppear, productId=", sb3);
            sbA3.append(dVar4.h1());
            sbA3.append(", position=");
            sbA3.append(dVar4.g1());
            sb3.append(sbA3.toString());
            System.out.println((Object) sb3.toString());
        }
        dVar4.m1().put("isExpose", Boolean.TRUE);
        aHEngineH.F(aHERootView);
    }

    public final void o0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "312774920")) {
            iSurgeon.surgeon$dispatch("312774920", new Object[]{this});
            return;
        }
        AHERootView aHERootView = this.e;
        if (aHERootView == null) {
            return;
        }
        x0 x0Var = this.b;
        AHEngine aHEngineH = x0Var != null ? x0Var.h() : null;
        if (aHEngineH == null) {
            return;
        }
        aHEngineH.H(aHERootView);
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractVH
    public void onAttachedStateChange(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1437156687")) {
            iSurgeon.surgeon$dispatch("1437156687", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super.onAttachedStateChange(z);
        if (z) {
            n0();
        } else {
            o0();
        }
    }

    public final void p0(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "906684192")) {
            iSurgeon.surgeon$dispatch("906684192", new Object[]{this, aHERootView});
        } else {
            this.e = aHERootView;
        }
    }

    public final void r0(@Nullable com.aliexpress.android.aesearch.common.ahe.handler.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639414818")) {
            iSurgeon.surgeon$dispatch("639414818", new Object[]{this, eVar});
        } else {
            this.g = eVar;
        }
    }

    public final void s0(@Nullable d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718025631")) {
            iSurgeon.surgeon$dispatch("718025631", new Object[]{this, dVar});
        } else {
            this.i = dVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder$showModal$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t0(@NotNull d dVar, @NotNull String str, @NotNull String str2) {
        fy.a aVarO0;
        Map<String, AHETemplateItem> mapA;
        final AHETemplateItem aHETemplateItem;
        final d dVar2;
        final String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258529898")) {
            iSurgeon.surgeon$dispatch("-258529898", new Object[]{this, dVar, str, str2});
            return;
        }
        i.f(dVar, "viewModel");
        l0();
        final x0 x0Var = this.b;
        if (x0Var == null || (aVarO0 = dVar.O0()) == null || (mapA = aVarO0.a()) == null || (aHETemplateItem = mapA.get(str)) == null) {
            return;
        }
        if (x0Var.f(aHETemplateItem) != null) {
            m0(x0Var, dVar, aHETemplateItem, str2);
            dVar2 = dVar;
            str3 = str2;
        } else {
            dVar2 = dVar;
            str3 = str2;
            final ?? r6 = new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder$showModal$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m380invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m380invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-385373802")) {
                        iSurgeon2.surgeon$dispatch("-385373802", new Object[]{this});
                    } else {
                        this.this$0.m0(x0Var, dVar2, aHETemplateItem, str3);
                    }
                }
            };
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "78949933")) {
                iSurgeon2.surgeon$dispatch("78949933", new Object[]{this, x0Var, aHETemplateItem, r6});
            } else {
                this.h = true;
                d61.e.b().b(new f.a() { // from class: com.aliexpress.android.aesearch.common.floor.product.c
                    public final Object run(f.b bVar) {
                        ItemAHEFloorHolder$showModal$1 itemAHEFloorHolder$showModal$1 = r6;
                        return ItemAHEFloorHolder.T(x0Var, aHETemplateItem, this, itemAHEFloorHolder$showModal$1, (f.e) bVar);
                    }
                });
            }
        }
        dVar2.b1().put("templateName", str);
        dVar2.b1().put("templateType", str3);
    }

    public final void u0() {
        AHERuntimeContext aHERuntimeContext;
        AHEWidgetNode aHEWidgetNodeQueryRootWidgetNode;
        AHEngine aHEngineE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866308941")) {
            iSurgeon.surgeon$dispatch("-1866308941", new Object[]{this});
            return;
        }
        AHERootView aHERootView = this.e;
        if (aHERootView == null) {
            return;
        }
        try {
            JSONObject data = aHERootView.getData();
            if (data == null) {
                return;
            }
            JSONObject jSONObject = data.getJSONObject(INoCaptchaComponent.status);
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("refreshStatus");
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("confirmDsaImageStatus", "true");
            jSONObject.put("refreshStatus", jSONObject2);
            data.put(INoCaptchaComponent.status, jSONObject);
            AHEWidgetNode expandWidgetNode = aHERootView.getExpandWidgetNode();
            if (expandWidgetNode != null && (aHERuntimeContext = expandWidgetNode.getAHERuntimeContext()) != null && (aHEWidgetNodeQueryRootWidgetNode = expandWidgetNode.queryRootWidgetNode()) != null) {
                AHEWidgetRefreshOption aHEWidgetRefreshOptionA = new AHEWidgetRefreshOption.a().c().b().a();
                g gVarV = aHERuntimeContext.v();
                if (gVarV == null || (aHEngineE = gVarV.e()) == null) {
                    return;
                }
                aHEngineE.Q(aHEWidgetNodeQueryRootWidgetNode, aHEWidgetRefreshOptionA);
            }
        } catch (Exception unused) {
        }
    }
}
