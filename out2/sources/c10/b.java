package c10;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.bridge.api.StorageApi;
import com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule$onCreate$1$isActivityDestroyed$1;
import com.aliexpress.android.aesearch.srp.util.pool.TaskPriority;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.shopcart.service.IShopCartService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @NotNull
    public final e10.a b;

    @NotNull
    public final com.aliexpress.android.aesearch.srp.module.performance.b c;

    @NotNull
    public final PerformanceOptimizationModule$onCreate$1$isActivityDestroyed$1 d;

    @Nullable
    public final WeakReference<RecyclerView> e;

    @NotNull
    public final ArrayList f = new ArrayList();

    public b(@Nullable x0 x0Var, @NotNull e10.a aVar, @NotNull com.aliexpress.android.aesearch.srp.module.performance.b bVar, @NotNull PerformanceOptimizationModule$onCreate$1$isActivityDestroyed$1 performanceOptimizationModule$onCreate$1$isActivityDestroyed$1, @Nullable WeakReference weakReference) {
        this.a = x0Var;
        this.b = aVar;
        this.c = bVar;
        this.d = performanceOptimizationModule$onCreate$1$isActivityDestroyed$1;
        this.e = weakReference;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02db  */
    /* JADX WARN: Code duplicated, block: B:114:0x0303  */
    public static void b(b bVar, e eVar, x0 x0Var, com.aliexpress.android.aesearch.common.floor.product.d dVar, int i) {
        JSONObject jSONObject;
        char c;
        JSONObject floatingbarData;
        JSONObject jSONObject2;
        Object obj;
        Integer num;
        int iA;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533624934")) {
            iSurgeon.surgeon$dispatch("1533624934", new Object[]{bVar, eVar, x0Var, dVar, Integer.valueOf(i)});
            return;
        }
        i.f(bVar, "this$0");
        i.f(dVar, "$itemVm");
        PerformanceOptimizationModule$onCreate$1$isActivityDestroyed$1 performanceOptimizationModule$onCreate$1$isActivityDestroyed$1 = bVar.d;
        if (((Boolean) performanceOptimizationModule$onCreate$1$isActivityDestroyed$1.invoke()).booleanValue()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-550583608")) {
            iSurgeon2.surgeon$dispatch("-550583608", new Object[]{bVar, eVar, x0Var, dVar, Integer.valueOf(i)});
            return;
        }
        AHETemplateItem aHETemplateItemT0 = dVar.T0();
        if (aHETemplateItemT0 == null) {
            return;
        }
        AHETemplateItem aHETemplateItemF = x0Var.f(aHETemplateItemT0);
        if (aHETemplateItemF == null) {
            AHEngine aHEngineH = x0Var.h();
            aHETemplateItemF = aHEngineH != null ? aHEngineH.l(aHETemplateItemT0) : null;
            if (aHETemplateItemF == null) {
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "-307641078");
        ky.a aVar = ky.a.a;
        if (zSupport) {
            jSONObject = (JSONObject) iSurgeon3.surgeon$dispatch("-307641078", new Object[]{bVar, eVar, dVar, Integer.valueOf(i)});
        } else {
            jSONObject = new JSONObject();
            jSONObject.put("__nxType__", IGlobalHouyiService.Constant.TYPE_AHE);
            JSONObject jSONObjectY0 = dVar.y0();
            Object objClone = jSONObjectY0 != null ? jSONObjectY0.clone() : null;
            JSONObject jSONObject3 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            jSONObject3.put("descriptionUtLogMap", dVar.V0());
            jSONObject.put("model", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("width", Integer.valueOf(aVar.c(eVar.a(), dVar.d1(), dVar.o1())));
            Context contextA = eVar.a();
            WeakReference<RecyclerView> weakReference = bVar.e;
            jSONObject4.put("containerWidth", Integer.valueOf(o6.d.m(aVar.a(contextA, weakReference != null ? weakReference.get() : null, dVar.o1(), dVar.p1()) * 1.0f, eVar.a())));
            jSONObject4.put("layoutStyle", Integer.valueOf(dVar.a1()));
            jSONObject4.put("index", Integer.valueOf(i));
            jSONObject4.put("rn", dVar.j1());
            if (dVar.e1() != null) {
                jSONObject4.put("pageInfo", dVar.e1());
            }
            jSONObject4.put("srp_pos", String.valueOf(dVar.g1()));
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
                c = 0;
                jSONObject6.put("confirmDsaImageStatus", "true");
                jSONObject4.put("refreshStatus", jSONObject6);
            } else {
                c = 0;
            }
            jSONObject4.put("wishList", com.aliexpress.android.aesearch.common.floor.product.e.b.a().a());
            if (dVar.X0()) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "333445577")) {
                    Object[] objArr = new Object[2];
                    objArr[c] = bVar;
                    objArr[1] = jSONObject4;
                    iSurgeon4.surgeon$dispatch("333445577", objArr);
                } else {
                    try {
                        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                        if (serviceInstance != null && (floatingbarData = serviceInstance.getFloatingbarData(h0.b(new Pair("siteType", "island")))) != null && (jSONObject2 = floatingbarData.getJSONObject("selectedItem")) != null) {
                            jSONObject4.put("shoppingCartData", jSONObject2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (bVar.b.b(eVar.d())) {
                JSONObject jSONObject7 = jSONObject4.getJSONObject("transform");
                if (jSONObject7 == null) {
                    jSONObject7 = new JSONObject();
                    jSONObject4.put("transform", jSONObject7);
                }
                jSONObject7.put("performanceStrategy4APM", "1");
            }
            jSONObject.put(INoCaptchaComponent.status, jSONObject4);
            Object objClone2 = dVar.m1().clone();
            JSONObject jSONObject8 = objClone2 instanceof JSONObject ? (JSONObject) objClone2 : null;
            if (jSONObject8 == null) {
                jSONObject8 = new JSONObject();
            }
            jSONObject.put(StorageApi.NAME, jSONObject8);
        }
        f0 f0VarK = x0Var.k(eVar.a(), aHETemplateItemF);
        if (f0VarK.c() || (obj = f0VarK.a) == null) {
            return;
        }
        AHERootView aHERootView = (AHERootView) obj;
        com.aliexpress.android.aesearch.common.ahe.handler.e eVar2 = new com.aliexpress.android.aesearch.common.ahe.handler.e(6, aHERootView);
        if (x0Var.s(eVar.a(), jSONObject, aHERootView, i, new AHERenderOptions.a().j(eVar2).a()).c()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = aHERootView.getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.width;
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iA = numValueOf.intValue();
                num = null;
            } else {
                num = null;
                iA = aVar.a(eVar.a(), null, false, false);
            }
        } else {
            num = null;
            iA = aVar.a(eVar.a(), null, false, false);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iA, 1073741824);
        ViewGroup.LayoutParams layoutParams2 = aHERootView.getLayoutParams();
        if (layoutParams2 != null) {
            int i3 = layoutParams2.height;
            Integer numValueOf2 = i3 > 0 ? Integer.valueOf(i3) : num;
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        aHERootView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(iIntValue, 1073741824));
        bVar.c.P0(i, new com.aliexpress.android.aesearch.srp.module.performance.a(aHERootView, eVar2, jSONObject), ((Boolean) performanceOptimizationModule$onCreate$1$isActivityDestroyed$1.invoke()).booleanValue());
    }

    @Override // c10.c
    public final void a(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-242810897")) {
            iSurgeon.surgeon$dispatch("-242810897", new Object[]{this, eVar});
            return;
        }
        final x0 x0Var = this.a;
        if (x0Var != null) {
            ub0.c.a = true;
            ub0.c.b = true;
            List listA = this.b.a(eVar.b());
            if (!listA.isEmpty()) {
                final int i = 0;
                for (Object obj : listA) {
                    int i2 = i + 1;
                    if (i < 0) {
                        r.l();
                        throw null;
                    }
                    final com.aliexpress.android.aesearch.common.floor.product.d dVar = (com.aliexpress.android.aesearch.common.floor.product.d) obj;
                    final e eVar2 = eVar;
                    this.f.add(c20.b.a.e(TaskPriority.CRITICAL, "ahe_prerender", new Runnable() { // from class: c10.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            b.b(this.a, eVar2, x0Var, dVar, i);
                        }
                    }));
                    i = i2;
                    eVar = eVar2;
                }
            }
        }
    }

    @Override // c10.c
    public final void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800575920")) {
            iSurgeon.surgeon$dispatch("-800575920", new Object[]{this});
        } else {
            c20.b.a.b("ahe_prerender");
            this.f.clear();
        }
    }

    @Override // c10.c
    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748329633") ? (String) iSurgeon.surgeon$dispatch("748329633", new Object[]{this}) : "ahe_pre_render";
    }
}
