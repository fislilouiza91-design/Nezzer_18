package com.aliexpress.android.placeorder.viewmodel;

import android.content.Intent;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.tao.log.TLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a h = new a();

    @NotNull
    public final d80.h a;

    @NotNull
    public final PlaceOrderViewModel$fastPayFlowDelegate$1 b;

    @NotNull
    public final PlaceOrderViewModel$fastPayFlowDelegate$2 c;

    @NotNull
    public final e0<d80.b> d;

    @NotNull
    public final e0<d80.k> e;

    @NotNull
    public final PlaceOrderViewModel$fastPayFlowDelegate$3 f;

    @NotNull
    public final PlaceOrderViewModel$fastPayFlowDelegate$4 g;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final String a(Intent intent) {
            a aVar = d.h;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-377224222")) {
                return (String) iSurgeon.surgeon$dispatch("-377224222", new Object[]{aVar, intent});
            }
            if (intent != null) {
                long longExtra = intent.getLongExtra("selfPickUpAddressId", 0L);
                long longExtra2 = intent.getLongExtra("newMailingAddressId", 0L);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1173565782")) {
                    return (String) iSurgeon2.surgeon$dispatch("-1173565782", new Object[]{aVar, Long.valueOf(longExtra), Long.valueOf(longExtra2)});
                }
                if (longExtra == 0) {
                    Long lValueOf = Long.valueOf(longExtra2);
                    if (longExtra2 == 0) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        longExtra = lValueOf.longValue();
                    }
                }
                return String.valueOf(longExtra);
            }
            return null;
        }

        @NotNull
        public final String b(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1315397277")) {
                return (String) iSurgeon.surgeon$dispatch("1315397277", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "addressInfo");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("formScene", "paypal");
            jSONObject.put("paypalAddressInfo", str);
            String jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "JSONObject().apply {\n   …         }.toJSONString()");
            return jSONString;
        }

        @NotNull
        public final d80.b c(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1161143192")) {
                return (d80.b) iSurgeon.surgeon$dispatch("-1161143192", new Object[]{this, str, str2, str3, str4, str5});
            }
            kotlin.jvm.internal.i.f(str, "addressId");
            kotlin.jvm.internal.i.f(str5, "fromContextID");
            return new d80.b(str, str2, str3, str4, str5);
        }

        @NotNull
        public final d80.a d(@Nullable BusinessResult businessResult, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1985156099")) {
                return (d80.a) iSurgeon.surgeon$dispatch("1985156099", new Object[]{this, businessResult, str});
            }
            kotlin.jvm.internal.i.f(str, "addressInfo");
            Object data = businessResult != null ? businessResult.getData() : null;
            JSONObject jSONObject = data instanceof JSONObject ? (JSONObject) data : null;
            if (jSONObject == null) {
                return new d80.a.C0097a(str);
            }
            String string = jSONObject.getString("addressId");
            return (!kotlin.jvm.internal.i.a(jSONObject.getString("resultType"), "success") || string == null || string.length() == 0) ? new d80.a.C0097a(str) : new d80.a.b(string);
        }

        @Nullable
        public final String e(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1028132057")) {
                return (String) iSurgeon.surgeon$dispatch("1028132057", new Object[]{this, str});
            }
            if (str == null || str.length() <= 0) {
                return null;
            }
            return str;
        }

        public final boolean f(@Nullable Object obj, @Nullable String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "360874409")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("360874409", new Object[]{this, str, obj, str2})).booleanValue();
            }
            kotlin.jvm.internal.i.f(str2, "selfContextID");
            if (kotlin.jvm.internal.i.a(str, "PLACE_ORDER_FAST_PAY_RENDER_SUCCESS") && str2.length() > 0) {
                if (kotlin.jvm.internal.i.a(obj instanceof String ? (String) obj : null, str2)) {
                    return true;
                }
            }
            return false;
        }
    }

    public d(@NotNull d80.h hVar, @NotNull PlaceOrderViewModel$fastPayFlowDelegate$1 placeOrderViewModel$fastPayFlowDelegate$1, @NotNull PlaceOrderViewModel$fastPayFlowDelegate$2 placeOrderViewModel$fastPayFlowDelegate$2, @NotNull e0 e0Var, @NotNull e0 e0Var2, @NotNull PlaceOrderViewModel$fastPayFlowDelegate$3 placeOrderViewModel$fastPayFlowDelegate$3, @NotNull PlaceOrderViewModel$fastPayFlowDelegate$4 placeOrderViewModel$fastPayFlowDelegate$4) {
        kotlin.jvm.internal.i.f(placeOrderViewModel$fastPayFlowDelegate$3, "renderSuccessEventPoster");
        this.a = hVar;
        this.b = placeOrderViewModel$fastPayFlowDelegate$1;
        this.c = placeOrderViewModel$fastPayFlowDelegate$2;
        this.d = e0Var;
        this.e = e0Var2;
        this.f = placeOrderViewModel$fastPayFlowDelegate$3;
        this.g = placeOrderViewModel$fastPayFlowDelegate$4;
    }

    public static void a(d dVar, String str, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621325757")) {
            iSurgeon.surgeon$dispatch("-1621325757", new Object[]{dVar, str, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(dVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$addressInfo");
        dVar.e(h.d(businessResult, str));
    }

    public final void b(int i, @Nullable Intent intent) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441788715")) {
            iSurgeon.surgeon$dispatch("1441788715", new Object[]{this, Integer.valueOf(i), intent});
        } else if (i == -1 && (strA = a.a(intent)) != null) {
            this.a.a0(null);
            f(strA);
        }
    }

    public final void c(@NotNull final String str, @Nullable String str2, @Nullable String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830429184")) {
            iSurgeon.surgeon$dispatch("-1830429184", new Object[]{this, str, str2, str3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "addressInfo");
        d80.h hVar = this.a;
        String strG = hVar.g();
        if (strG != null && strG.length() != 0) {
            TLog.loge("placeOrder", "FastPayFlowDelegate", "handleAddressSaveRequest skipped: already on fastPay derived page (A2 guard)");
            return;
        }
        if (hVar.h()) {
            TLog.loge("placeOrder", "FastPayFlowDelegate", "handleAddressSaveRequest skipped: save already in flight");
            return;
        }
        hVar.Q(true);
        hVar.a0(str);
        if (str2 != null) {
            hVar.R(str2);
        }
        if (str3 != null) {
            hVar.Y(str3);
        }
        IShippingAddressService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
        if (serviceInstance == null) {
            e(new d80.a.C0097a(str));
        } else {
            invoke(d80.e.c.a);
            serviceInstance.submitPayPalAddress("paypal", str, new b61.b() { // from class: com.aliexpress.android.placeorder.viewmodel.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    d.a(this.a, str, businessResult);
                }
            });
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723149918")) {
            iSurgeon.surgeon$dispatch("1723149918", new Object[]{this});
            return;
        }
        String strE = h.e(this.a.g());
        if (strE == null) {
            return;
        }
        this.f.invoke(strE);
    }

    public final void e(@NotNull d80.a aVar) {
        ke.f fVarE;
        PageConfig pageConfigC;
        PageConfig.BizData bizData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623815277")) {
            iSurgeon.surgeon$dispatch("-623815277", new Object[]{this, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "result");
        d80.h hVar = this.a;
        hVar.Q(false);
        invoke(d80.e.b.a);
        boolean z = aVar instanceof d80.a.b;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1601866031");
        PlaceOrderViewModel$fastPayFlowDelegate$2 placeOrderViewModel$fastPayFlowDelegate$2 = this.c;
        String totalFee = null;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1601866031", new Object[]{this, Boolean.valueOf(z)});
        } else {
            g gVar = (g) placeOrderViewModel$fastPayFlowDelegate$2.invoke();
            if (gVar != null && (fVarE = gVar.e()) != null) {
                LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("result", z ? "success" : "failure")});
                for (Map.Entry<String, Object> entry : gVar.d().entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    linkedHashMapK.put(key, value != null ? value.toString() : null);
                }
                try {
                    linkedHashMapK.putAll(ke.i.p(fVarE));
                    ke.i.H(fVarE.getPage(), "FastPayAddressSaveResult", "PlaceOrder", linkedHashMapK);
                    Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        if (z) {
            f(((d80.a.b) aVar).a());
            return;
        }
        if (aVar instanceof d80.a.C0097a) {
            String strA = ((d80.a.C0097a) aVar).a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-232732674")) {
                iSurgeon3.surgeon$dispatch("-232732674", new Object[]{this, strA});
                return;
            }
            hVar.a0(strA);
            String strB = h.b(strA);
            String strI = hVar.i();
            String strQ = hVar.q();
            g gVar2 = (g) placeOrderViewModel$fastPayFlowDelegate$2.invoke();
            if (gVar2 != null && (pageConfigC = gVar2.c()) != null && (bizData = pageConfigC.getBizData()) != null) {
                totalFee = bizData.getTotalFee();
            }
            this.e.j(new d80.k(strB, strI, strQ, totalFee));
        }
    }

    public final void f(@NotNull String str) {
        PageConfig pageConfigC;
        PageConfig.BizData bizData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1449012873")) {
            iSurgeon.surgeon$dispatch("-1449012873", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "addressId");
        if (str.length() == 0) {
            TLog.loge("placeOrder", "FastPayFlowDelegate", "openFastPayOrderPage skipped: blank addressId");
            return;
        }
        a aVar = h;
        d80.h hVar = this.a;
        String strI = hVar.i();
        String strQ = hVar.q();
        g gVar = (g) invoke();
        this.d.j(aVar.c(str, strI, strQ, (gVar == null || (pageConfigC = gVar.c()) == null || (bizData = pageConfigC.getBizData()) == null) ? null : bizData.getTotalFee(), (String) invoke()));
    }
}
