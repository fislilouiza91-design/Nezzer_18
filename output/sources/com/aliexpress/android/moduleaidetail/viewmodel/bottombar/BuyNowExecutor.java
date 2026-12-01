package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import android.taobao.windvane.extra.uc.v;
import androidx.p004lifecycle.LiveData;
import androidx.p004lifecycle.d0;
import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.f0;
import com.alibaba.arch.i;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.module.placeorder.service.internal.PlaceOrderPageFlash;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.ju.track.constants.Constants;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final q70.d f22132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final t50.b f22133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public e0<Boolean> f22134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final e0<String> f22135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e0 f22136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final e0<String> f22137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final e0 f22138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final d0<i<JSONObject>> f22139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final d0 f22140i;

    public BuyNowExecutor(@NotNull q70.d dVar, @NotNull t50.b bVar) {
        this.f22132a = dVar;
        this.f22133b = bVar;
        e0<String> e0Var = new e0<>();
        this.f22135d = e0Var;
        this.f22136e = e0Var;
        e0<String> e0Var2 = new e0<>();
        this.f22137f = e0Var2;
        this.f22138g = e0Var2;
        d0<i<JSONObject>> d0Var = new d0<>();
        this.f22139h = d0Var;
        this.f22140i = d0Var;
    }

    public static void a(BuyNowExecutor this$0, LiveData source, BuyNowExecutor$buyNowClick$1 buyNowExecutor$buyNowClick$1, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-604184074")) {
            iSurgeon.surgeon$dispatch("-604184074", new Object[]{this$0, source, buyNowExecutor$buyNowClick$1, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(source, "$source");
        e0<Boolean> e0Var = this$0.f22134c;
        if (e0Var != null) {
            e0Var.m(Boolean.FALSE);
        }
        d0<i<JSONObject>> d0Var = this$0.f22139h;
        d0Var.m(iVar);
        d0Var.o(source);
        buyNowExecutor$buyNowClick$1.invoke();
    }

    public static void b(BuyNowExecutor$tryFollowStoreForOneDollarTrial$1 buyNowExecutor$tryFollowStoreForOneDollarTrial$1, BusinessResult businessResult) {
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        boolean z12 = true;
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
            objM197constructorimpl = Result.m197constructorimpl(jSONObject != null ? jSONObject.getString("success") : null);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = null;
        }
        String str = (String) objM197constructorimpl;
        try {
            Object data2 = businessResult.getData();
            JSONObject jSONObject2 = data2 instanceof JSONObject ? (JSONObject) data2 : null;
            objM197constructorimpl2 = Result.m197constructorimpl(jSONObject2 != null ? jSONObject2.getString("errorList") : null);
        } catch (Throwable th3) {
            objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th3));
        }
        String str2 = (String) (Result.m203isFailureimpl(objM197constructorimpl2) ? null : objM197constructorimpl2);
        if (str == null || !str.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) || (str2 != null && str2.length() != 0)) {
            z12 = false;
        }
        buyNowExecutor$tryFollowStoreForOneDollarTrial$1.invoke(Boolean.valueOf(z12));
    }

    public static final String c(BuyNowExecutor buyNowExecutor, g gVar, boolean z12, String str) {
        buyNowExecutor.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594983028")) {
            return (String) iSurgeon.surgeon$dispatch("1594983028", new Object[]{buyNowExecutor, gVar, Boolean.valueOf(z12), str});
        }
        q70.e eVarK = buyNowExecutor.k(gVar, "pdp_buy_now_click", str, "pdpDirect");
        String strA = eVarK.a();
        if (!z12) {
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
            this.f22134c = e0Var;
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
        return InstrumentAPI.support(iSurgeon, "2147308902") ? (q70.e) iSurgeon.surgeon$dispatch("2147308902", new Object[]{this, gVar}) : k(gVar, "semi_preload", null, null);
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
    public final void g(@NotNull final g gVar, final boolean z12, @Nullable final String str) {
        Object objM197constructorimpl;
        Object objM197constructorimpl2;
        String string;
        Object objM197constructorimpl3;
        String string2;
        Object objM197constructorimpl4;
        String strP;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "707085846")) {
            iSurgeon.surgeon$dispatch("707085846", new Object[]{this, gVar, Boolean.valueOf(z12), str});
            return;
        }
        t60.g.a aVarA = t60.g.f68999a.a(gVar.q(), gVar.A(), gVar.t(), gVar.k(), gVar.m(), gVar.D(), gVar.j());
        boolean z13 = aVarA instanceof t60.g.a.b;
        e0<String> e0Var = this.f22137f;
        if (z13) {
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
        if (aVarA instanceof t60.g.a.C0953a) {
            e0Var.m(((t60.g.a.C0953a) aVarA).a());
            return;
        }
        boolean z14 = aVarA instanceof t60.g.a.d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-941529640")) {
            iSurgeon2.surgeon$dispatch("-941529640", new Object[]{this, gVar});
        } else {
            JSONObject jSONObjectF = gVar.f();
            if (jSONObjectF != null) {
                try {
                    objM197constructorimpl = Result.m197constructorimpl(Boolean.valueOf(kotlin.jvm.internal.i.a(jSONObjectF.getBoolean("needFollowStore"), Boolean.TRUE)));
                } catch (Throwable th2) {
                    objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m203isFailureimpl(objM197constructorimpl)) {
                    objM197constructorimpl = bool;
                }
                if (((Boolean) objM197constructorimpl).booleanValue()) {
                    try {
                        objM197constructorimpl2 = Result.m197constructorimpl(jSONObjectF.getString(kg0.a.PARA_FROM_COMPANY_ID));
                    } catch (Throwable th3) {
                        objM197constructorimpl2 = Result.m197constructorimpl(kotlin.g.a(th3));
                    }
                    if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                        objM197constructorimpl2 = null;
                    }
                    String str2 = (String) objM197constructorimpl2;
                    if (str2 != null) {
                        l<Boolean, kotlin.l> lVar = new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor$tryFollowStoreForOneDollarTrial$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kv1.l
                            public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool2) {
                                invoke(bool2.booleanValue());
                                return kotlin.l.f58020a;
                            }

                            public final void invoke(boolean z15) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-1469825913")) {
                                    iSurgeon3.surgeon$dispatch("-1469825913", new Object[]{this, Boolean.valueOf(z15)});
                                } else if (z15) {
                                    this.this$0.f22137f.m(gVar.g());
                                }
                            }
                        };
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "217448356")) {
                            iSurgeon3.surgeon$dispatch("217448356", new Object[]{this, str2, lVar});
                        } else {
                            hc.f.d().k(new f70.c(str2)).j(true).h(new f(i12, lVar), true).f().u();
                        }
                    }
                }
            }
        }
        JSONObject jSONObjectA = gVar.a();
        final ?? r12 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.BuyNowExecutor$buyNowClick$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1096892445")) {
                    iSurgeon4.surgeon$dispatch("1096892445", new Object[]{this});
                } else {
                    this.this$0.f22135d.m(BuyNowExecutor.c(this.this$0, gVar, z12, str));
                }
            }
        };
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1621748711")) {
            iSurgeon4.surgeon$dispatch("1621748711", new Object[]{this, Boolean.TRUE, jSONObjectA, r12});
            return;
        }
        if (jSONObjectA != null) {
            try {
                string = jSONObjectA.getString("needAssignCoupon");
            } catch (Throwable th4) {
                objM197constructorimpl3 = Result.m197constructorimpl(kotlin.g.a(th4));
            }
        } else {
            string = null;
        }
        objM197constructorimpl3 = Result.m197constructorimpl(Boolean.valueOf(kotlin.jvm.internal.i.a(string, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
        Boolean bool2 = Boolean.FALSE;
        if (Result.m203isFailureimpl(objM197constructorimpl3)) {
            objM197constructorimpl3 = bool2;
        }
        if (!((Boolean) objM197constructorimpl3).booleanValue()) {
            r12.invoke();
            return;
        }
        if (jSONObjectA != null) {
            try {
                string2 = jSONObjectA.getString("bizExtension");
            } catch (Throwable th5) {
                objM197constructorimpl4 = Result.m197constructorimpl(kotlin.g.a(th5));
            }
        } else {
            string2 = null;
        }
        objM197constructorimpl4 = Result.m197constructorimpl(string2);
        String str3 = (String) (Result.m203isFailureimpl(objM197constructorimpl4) ? null : objM197constructorimpl4);
        if (str3 == null || w.E(str3)) {
            r12.invoke();
            return;
        }
        e0<Boolean> e0Var2 = this.f22134c;
        if (e0Var2 != null) {
            e0Var2.m(Boolean.TRUE);
        }
        final LiveData<i<JSONObject>> liveDataA = this.f22133b.a(str3);
        this.f22139h.n(liveDataA, new f0() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.e
            @Override // androidx.p004lifecycle.f0
            public final void onChanged(Object obj) {
                BuyNowExecutor.a(this.f22190a, liveDataA, r12, (i) obj);
            }
        });
    }

    @NotNull
    public final LiveData<i<JSONObject>> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1445797938") ? (LiveData) iSurgeon.surgeon$dispatch("1445797938", new Object[]{this}) : this.f22140i;
    }

    @NotNull
    public final LiveData<String> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-588901859") ? (LiveData) iSurgeon.surgeon$dispatch("-588901859", new Object[]{this}) : this.f22136e;
    }

    @NotNull
    public final LiveData<String> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "983868520") ? (LiveData) iSurgeon.surgeon$dispatch("983868520", new Object[]{this}) : this.f22138g;
    }

    public final q70.e k(g gVar, String str, String str2, String str3) {
        Map<String, String> linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1921245402")) {
            return (q70.e) iSurgeon.surgeon$dispatch("-1921245402", new Object[]{this, gVar, str, str2, str3});
        }
        Object objD = gVar.d();
        SelectedShippingInfo selectedShippingInfo = objD instanceof SelectedShippingInfo ? (SelectedShippingInfo) objD : null;
        String strA = p50.a.f65527a.a(gVar.p(), gVar.r(), gVar.c(), selectedShippingInfo);
        String strA2 = p50.c.f65529a.a(gVar.i(), selectedShippingInfo, gVar.p(), gVar.s());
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
            linkedHashMap2.put(Constants.PARAM_OUTER_SPM_URL, gVar.C());
            String addSourceChannelStr = JSON.toJSONString(linkedHashMap2);
            kotlin.jvm.internal.i.e(addSourceChannelStr, "addSourceChannelStr");
            linkedHashMap.put("addSourceChannel", addSourceChannelStr);
            JSONObject jSONObjectO = gVar.o();
            if (jSONObjectO != null) {
                String jSONString = jSONObjectO.toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "it.toJSONString()");
                linkedHashMap.put("pdpBuyParams", jSONString);
            }
        }
        return this.f22132a.a(strP, zE, strY, jZ, strValueOf, strX, strW, linkedHashMap, gVar.n().b(), gVar.n().c(), gVar.n().d(), gVar.n().a(), gVar.n().e(), strA, strA2, gVar.e(), s60.a.f67961a.a(gVar.h()), str3, gVar.l(), str, str2);
    }

    public final boolean l(@Nullable String str, boolean z12) {
        Object objM197constructorimpl;
        boolean zBooleanValue;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390712321")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1390712321", new Object[]{this, Boolean.valueOf(z12), str})).booleanValue();
        }
        try {
            objM197constructorimpl = Result.m197constructorimpl(Boolean.valueOf(PageFlashCenter.f15994j.a().e(PlaceOrderPageFlash.BIZ_CODE)));
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m203isFailureimpl(objM197constructorimpl)) {
            objM197constructorimpl = bool;
        }
        if (((Boolean) objM197constructorimpl).booleanValue()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "186879327")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("186879327", new Object[]{this, str})).booleanValue();
            } else {
                String str2 = "";
                String config = OrangeConfig.getInstance().getConfig("detail_preload_po", "preload_source", "");
                if (config != null && (string = config.toString()) != null) {
                    str2 = string;
                }
                zBooleanValue = str2.length() == 0 || (str != null && w.M(str2, new String[]{","}, 0, 6).contains(str));
            }
            if (zBooleanValue && z12) {
                return true;
            }
        }
        return false;
    }
}
