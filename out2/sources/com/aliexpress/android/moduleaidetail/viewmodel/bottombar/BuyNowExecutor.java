package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import android.taobao.windvane.extra.uc.v;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuBuyNowScene;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.w.library.page.open.source.ChangeAutoPayCardDataSource;
import com.taobao.orange.OrangeConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.text.t;
import kotlin.text.w;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BuyNowExecutor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final q70.d a;

    @NotNull
    public final t50.b b;

    @Nullable
    public e0<Boolean> c;

    @NotNull
    public final e0<String> d;

    @NotNull
    public final e0 e;

    @NotNull
    public final e0<String> f;

    @NotNull
    public final e0 g;

    @NotNull
    public final d0<i<JSONObject>> h;

    @NotNull
    public final d0 i;

    public BuyNowExecutor(@NotNull q70.d dVar, @NotNull t50.b bVar) {
        this.a = dVar;
        this.b = bVar;
        e0<String> e0Var = new e0<>();
        this.d = e0Var;
        this.e = e0Var;
        e0<String> e0Var2 = new e0<>();
        this.f = e0Var2;
        this.g = e0Var2;
        d0<i<JSONObject>> d0Var = new d0<>();
        this.h = d0Var;
        this.i = d0Var;
    }

    public static void a(BuyNowExecutor buyNowExecutor, LiveData liveData, BuyNowExecutor$buyNowClick$1 buyNowExecutor$buyNowClick$1, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604184074")) {
            iSurgeon.surgeon$dispatch("-604184074", new Object[]{buyNowExecutor, liveData, buyNowExecutor$buyNowClick$1, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(buyNowExecutor, "this$0");
        kotlin.jvm.internal.i.f(liveData, "$source");
        e0<Boolean> e0Var = buyNowExecutor.c;
        if (e0Var != null) {
            e0Var.m(Boolean.FALSE);
        }
        d0<i<JSONObject>> d0Var = buyNowExecutor.h;
        d0Var.m(iVar);
        d0Var.o(liveData);
        buyNowExecutor$buyNowClick$1.invoke();
    }

    public static void b(BuyNowExecutor$tryFollowStoreForOneDollarTrial$1 buyNowExecutor$tryFollowStoreForOneDollarTrial$1, BusinessResult businessResult) {
        Object obj;
        Object obj2;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171717908")) {
            iSurgeon.surgeon$dispatch("171717908", new Object[]{buyNowExecutor$tryFollowStoreForOneDollarTrial$1, businessResult});
            return;
        }
        Integer numValueOf = businessResult != null ? Integer.valueOf(businessResult.mResultCode) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            buyNowExecutor$tryFollowStoreForOneDollarTrial$1.invoke(Boolean.FALSE);
            return;
        }
        try {
            Object data = businessResult.getData();
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            obj = Result.constructor-impl(jSONObject != null ? jSONObject.getString("success") : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        try {
            Object data2 = businessResult.getData();
            JSONObject jSONObject2 = data2 instanceof JSONObject ? (JSONObject) data2 : null;
            obj2 = Result.constructor-impl(jSONObject2 != null ? jSONObject2.getString("errorList") : null);
        } catch (Throwable th2) {
            obj2 = Result.constructor-impl(kotlin.g.a(th2));
        }
        String str2 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        if (str == null || !str.equals("true") || (str2 != null && str2.length() != 0)) {
            z = false;
        }
        buyNowExecutor$tryFollowStoreForOneDollarTrial$1.invoke(Boolean.valueOf(z));
    }

    public static final String c(BuyNowExecutor buyNowExecutor, g gVar, boolean z, String str) {
        buyNowExecutor.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594983028")) {
            return (String) iSurgeon.surgeon$dispatch("1594983028", new Object[]{buyNowExecutor, gVar, Boolean.valueOf(z), str});
        }
        q70.e eVarK = buyNowExecutor.k(gVar, AISkuBuyNowScene.SCENE_PDP_BUY_NOW_CLICK, str, "pdpDirect");
        String strA = eVarK.a();
        if (!z) {
            return q70.e.c(eVarK, strA, 2);
        }
        String strU = gVar.u();
        if (strU != null && strU.length() != 0) {
            StringBuilder sbB = v.b(strA, "&shareGroup=");
            sbB.append(gVar.u());
            strA = sbB.toString();
        }
        String strV = gVar.v();
        if (strV != null && strV.length() != 0) {
            StringBuilder sbB2 = v.b(strA, "&shareGroupCode=");
            sbB2.append(gVar.v());
            strA = sbB2.toString();
        }
        return eVarK.b(strA, true);
    }

    public final void d(@NotNull e0<Boolean> e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091445056")) {
            iSurgeon.surgeon$dispatch("-2091445056", new Object[]{this, e0Var});
        } else {
            this.c = e0Var;
        }
    }

    @Nullable
    public final String e(@NotNull g gVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-533805110") ? (String) iSurgeon.surgeon$dispatch("-533805110", new Object[]{this, gVar, str}) : q70.e.c(k(gVar, str, null, null), null, 3);
    }

    @NotNull
    public final q70.e f(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2147308902") ? (q70.e) iSurgeon.surgeon$dispatch("2147308902", new Object[]{this, gVar}) : k(gVar, AISkuBuyNowScene.SCENE_SEMI_PRELOAD, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor$buyNowClick$1, kv1.a] */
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
    public final void g(@NotNull final g gVar, final boolean z, @Nullable final String str) {
        Object obj;
        Object obj2;
        String string;
        Object obj3;
        String string2;
        Object obj4;
        String strP;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707085846")) {
            iSurgeon.surgeon$dispatch("707085846", new Object[]{this, gVar, Boolean.valueOf(z), str});
            return;
        }
        t60.g.a aVarA = t60.g.a.a(gVar.q(), gVar.A(), gVar.t(), gVar.k(), gVar.m(), gVar.D(), gVar.j());
        boolean z2 = aVarA instanceof t60.g.a.b;
        e0<String> e0Var = this.f;
        if (z2) {
            String strD = gVar.D();
            if (strD != null) {
                strP = t.p(strD, "{0}", String.valueOf(((t60.g.a.b) aVarA).a()));
            } else {
                strP = "Stock: " + ((t60.g.a.b) aVarA).a();
            }
            e0Var.m(strP);
            return;
        }
        if (aVarA instanceof t60.g.a.c) {
            e0Var.m(((t60.g.a.c) aVarA).a());
            return;
        }
        if (aVarA instanceof t60.g.a.C0206a) {
            e0Var.m(((t60.g.a.C0206a) aVarA).a());
            return;
        }
        boolean z3 = aVarA instanceof t60.g.a.d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-941529640")) {
            iSurgeon2.surgeon$dispatch("-941529640", new Object[]{this, gVar});
        } else {
            JSONObject jSONObjectF = gVar.f();
            if (jSONObjectF != null) {
                try {
                    obj = Result.constructor-impl(Boolean.valueOf(kotlin.jvm.internal.i.a(jSONObjectF.getBoolean("needFollowStore"), Boolean.TRUE)));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.isFailure-impl(obj)) {
                    obj = bool;
                }
                if (((Boolean) obj).booleanValue()) {
                    try {
                        obj2 = Result.constructor-impl(jSONObjectF.getString("companyId"));
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    String str2 = (String) obj2;
                    if (str2 != null) {
                        final l<Boolean, kotlin.l> lVar = new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor$tryFollowStoreForOneDollarTrial$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                invoke(((Boolean) obj5).booleanValue());
                                return kotlin.l.a;
                            }

                            public final void invoke(boolean z4) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1469825913")) {
                                    iSurgeon3.surgeon$dispatch("-1469825913", new Object[]{this, Boolean.valueOf(z4)});
                                } else if (z4) {
                                    this.this$0.f.m(gVar.g());
                                }
                            }
                        };
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "217448356")) {
                            iSurgeon3.surgeon$dispatch("217448356", new Object[]{this, str2, lVar});
                        } else {
                            hc.f.d().k(new f70.c(str2)).j(true).h(new b61.b() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.f
                                public final void onBusinessResult(BusinessResult businessResult) {
                                    switch (i) {
                                        case 0:
                                            BuyNowExecutor.b((BuyNowExecutor$tryFollowStoreForOneDollarTrial$1) lVar, businessResult);
                                            break;
                                        default:
                                            ChangeAutoPayCardDataSource.g(businessResult, lVar);
                                            break;
                                    }
                                }
                            }, true).f().u();
                        }
                    }
                }
            }
        }
        JSONObject jSONObjectA = gVar.a();
        final ?? r11 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor$buyNowClick$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m777invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m777invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1096892445")) {
                    iSurgeon4.surgeon$dispatch("1096892445", new Object[]{this});
                } else {
                    this.this$0.d.m(BuyNowExecutor.c(this.this$0, gVar, z, str));
                }
            }
        };
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1621748711")) {
            iSurgeon4.surgeon$dispatch("1621748711", new Object[]{this, Boolean.TRUE, jSONObjectA, r11});
            return;
        }
        if (jSONObjectA != null) {
            try {
                string = jSONObjectA.getString("needAssignCoupon");
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(kotlin.g.a(th3));
            }
        } else {
            string = null;
        }
        obj3 = Result.constructor-impl(Boolean.valueOf(kotlin.jvm.internal.i.a(string, "true")));
        Boolean bool2 = Boolean.FALSE;
        if (Result.isFailure-impl(obj3)) {
            obj3 = bool2;
        }
        if (!((Boolean) obj3).booleanValue()) {
            r11.invoke();
            return;
        }
        if (jSONObjectA != null) {
            try {
                string2 = jSONObjectA.getString("bizExtension");
            } catch (Throwable th4) {
                obj4 = Result.constructor-impl(kotlin.g.a(th4));
            }
        } else {
            string2 = null;
        }
        obj4 = Result.constructor-impl(string2);
        String str3 = (String) (Result.isFailure-impl(obj4) ? null : obj4);
        if (str3 == null || w.E(str3)) {
            r11.invoke();
            return;
        }
        e0<Boolean> e0Var2 = this.c;
        if (e0Var2 != null) {
            e0Var2.m(Boolean.TRUE);
        }
        final LiveData<i<JSONObject>> liveDataA = this.b.a(str3);
        this.h.n(liveDataA, new f0() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.e
            public final void onChanged(Object obj5) {
                BuyNowExecutor.a(this.a, liveDataA, r11, (i) obj5);
            }
        });
    }

    @NotNull
    public final LiveData<i<JSONObject>> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445797938") ? (LiveData) iSurgeon.surgeon$dispatch("1445797938", new Object[]{this}) : this.i;
    }

    @NotNull
    public final LiveData<String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-588901859") ? (LiveData) iSurgeon.surgeon$dispatch("-588901859", new Object[]{this}) : this.e;
    }

    @NotNull
    public final LiveData<String> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "983868520") ? (LiveData) iSurgeon.surgeon$dispatch("983868520", new Object[]{this}) : this.g;
    }

    public final q70.e k(g gVar, String str, String str2, String str3) {
        Map<String, String> linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921245402")) {
            return (q70.e) iSurgeon.surgeon$dispatch("-1921245402", new Object[]{this, gVar, str, str2, str3});
        }
        Object objD = gVar.d();
        SelectedShippingInfo selectedShippingInfo = objD instanceof SelectedShippingInfo ? (SelectedShippingInfo) objD : null;
        String strA = p50.a.a.a(gVar.p(), gVar.r(), gVar.c(), selectedShippingInfo);
        String strA2 = p50.c.a.a(gVar.i(), selectedShippingInfo, gVar.p(), gVar.s());
        String strP = gVar.p();
        boolean zE = gVar.E();
        String strY = gVar.y();
        long jZ = gVar.z();
        String strValueOf = String.valueOf(gVar.q());
        String strX = gVar.x();
        String strW = gVar.w();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-372542018")) {
            linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-372542018", new Object[]{this, gVar});
        } else {
            linkedHashMap = new LinkedHashMap<>();
            String strB = gVar.b();
            if (strB != null) {
                linkedHashMap.put("carAdditionalInfo", strB);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("spm-pre", gVar.B());
            linkedHashMap2.put("spm-url", gVar.C());
            String jSONString = JSON.toJSONString(linkedHashMap2);
            kotlin.jvm.internal.i.e(jSONString, "addSourceChannelStr");
            linkedHashMap.put("addSourceChannel", jSONString);
            JSONObject jSONObjectO = gVar.o();
            if (jSONObjectO != null) {
                String jSONString2 = jSONObjectO.toJSONString();
                kotlin.jvm.internal.i.e(jSONString2, "it.toJSONString()");
                linkedHashMap.put("pdpBuyParams", jSONString2);
            }
        }
        return this.a.a(strP, zE, strY, jZ, strValueOf, strX, strW, linkedHashMap, gVar.n().b(), gVar.n().c(), gVar.n().d(), gVar.n().a(), gVar.n().e(), strA, strA2, gVar.e(), s60.a.a.a(gVar.h()), str3, gVar.l(), str, str2);
    }

    public final boolean l(@Nullable String str, boolean z) {
        Object obj;
        boolean zBooleanValue;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390712321")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1390712321", new Object[]{this, Boolean.valueOf(z), str})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(PageFlashCenter.j.a().e("PlaceOrder")));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (((Boolean) obj).booleanValue()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "186879327")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("186879327", new Object[]{this, str})).booleanValue();
            } else {
                OrangeConfig orangeConfig = OrangeConfig.getInstance();
                String str2 = InitSecurityBridge.BLANK_STRING;
                String config = orangeConfig.getConfig("detail_preload_po", "preload_source", InitSecurityBridge.BLANK_STRING);
                if (config != null && (string = config.toString()) != null) {
                    str2 = string;
                }
                zBooleanValue = str2.length() == 0 || (str != null && w.M(str2, new String[]{","}, 0, 6).contains(str));
            }
            if (zBooleanValue && z) {
                return true;
            }
        }
        return false;
    }
}
