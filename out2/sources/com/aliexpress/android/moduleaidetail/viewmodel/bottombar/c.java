package com.aliexpress.android.moduleaidetail.viewmodel.bottombar;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.alibaba.arch.i;
import com.alibaba.global.payment.ui.pojo.BillingAddressFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.EventMode;
import com.aliexpress.android.moduleaisku.util.a0;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;
import com.aliexpress.service.nav.Nav;
import i70.k;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final t60.a a;

    @NotNull
    public final d0<i<AddToShopcartResult>> b;

    @NotNull
    public final d0 c;

    @NotNull
    public final e0<String> d;

    @NotNull
    public final e0 e;
    public long f;

    @Nullable
    public a g;

    public c(@NotNull t60.a aVar) {
        this.a = aVar;
        d0<i<AddToShopcartResult>> d0Var = new d0<>();
        this.b = d0Var;
        this.c = d0Var;
        e0<String> e0Var = new e0<>();
        this.d = e0Var;
        this.e = e0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(d0 d0Var, c cVar, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245725087")) {
            iSurgeon.surgeon$dispatch("1245725087", new Object[]{d0Var, cVar, iVar});
            return;
        }
        kotlin.jvm.internal.i.f(d0Var, "$this_apply");
        kotlin.jvm.internal.i.f(cVar, "this$0");
        d0Var.m(iVar);
        kotlin.jvm.internal.i.e(iVar, "resource");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1037840178")) {
            iSurgeon2.surgeon$dispatch("-1037840178", new Object[]{cVar, iVar});
        } else {
            try {
                AddToShopcartResult addToShopcartResult = (AddToShopcartResult) iVar.b;
                if (addToShopcartResult == null || !addToShopcartResult.isSuccess) {
                    String str = addToShopcartResult != null ? addToShopcartResult.cartId : null;
                    if (str == null || str.length() == 0) {
                        Object obj = addToShopcartResult != null ? addToShopcartResult.exception : null;
                        AeResultException aeResultException = obj instanceof AeResultException ? (AeResultException) obj : null;
                        String str2 = aeResultException != null ? aeResultException.code : null;
                        if (str2 == null) {
                            str2 = "PdpAddCartError";
                        }
                        String message = aeResultException != null ? aeResultException.getMessage() : null;
                        a aVar = cVar.g;
                        k.a("Detail", "AddCart", str2, message, null, aVar != null ? aVar.e() : null, 16);
                    }
                    Result.constructor-impl(l.a);
                }
                a0.a.a();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("userTextType", "Success");
                long jCurrentTimeMillis = System.currentTimeMillis() - cVar.f;
                Object obj2 = addToShopcartResult != null ? addToShopcartResult.describe : null;
                if (obj2 == null) {
                    obj2 = "Added to cart";
                }
                k.b("Detail", "AddCart", jCurrentTimeMillis, obj2, null, jSONObject, 16);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        d0Var.o(d0Var);
    }

    public final void b(@NotNull a aVar, @Nullable Activity activity) {
        String strP;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1213456048")) {
            iSurgeon.surgeon$dispatch("1213456048", new Object[]{this, aVar, activity});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        t60.g.a aVarA = t60.g.a.a(aVar.m(), aVar.s(), aVar.n(), aVar.i(), aVar.j(), aVar.x(), aVar.h());
        boolean z = aVarA instanceof t60.g.a.b;
        e0<String> e0Var = this.d;
        if (z) {
            String strX = aVar.x();
            if (strX != null) {
                strP = t.p(strX, "{0}", String.valueOf(((t60.g.a.b) aVarA).a()));
            } else {
                strP = "Stock: " + ((t60.g.a.b) aVarA).a();
            }
            e0Var.m(strP);
            i(jCurrentTimeMillis);
            return;
        }
        if (aVarA instanceof t60.g.a.c) {
            e0Var.m(((t60.g.a.c) aVarA).a());
            i(jCurrentTimeMillis);
            return;
        }
        if (aVarA instanceof t60.g.a.C0206a) {
            e0Var.m(((t60.g.a.C0206a) aVarA).a());
            i(jCurrentTimeMillis);
            return;
        }
        boolean z2 = aVarA instanceof t60.g.a.d;
        final d0<i<AddToShopcartResult>> d0Var = this.b;
        d0Var.m(new i(com.alibaba.arch.h.e, (Object) null));
        this.f = System.currentTimeMillis();
        this.g = aVar;
        d0Var.n(this.a.a(aVar.l(), String.valueOf(aVar.m()), aVar.r(), aVar.q(), aVar.d(), t60.d.a.a(aVar.f(), aVar.p(), aVar.b(), aVar.g(), aVar.k(), aVar.c(), aVar.u(), aVar.t(), aVar.o(), aVar.a()), aVar.v(), aVar.w(), activity), new f0() { // from class: com.aliexpress.android.moduleaidetail.viewmodel.bottombar.b
            public final void onChanged(Object obj) {
                switch (i) {
                    case 0:
                        c.a((d0) d0Var, (c) this, (i) obj);
                        break;
                    default:
                        AEPaymentBillingAddressViewHolder.V((AEPaymentBillingAddressViewHolder) d0Var, (lo0.a) this, (BillingAddressFieldData) obj);
                        break;
                }
            }
        });
    }

    public final void c(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773338524")) {
            iSurgeon.surgeon$dispatch("-1773338524", new Object[]{this, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("productId", hVar.d());
        linkedHashMap.put("skuId", hVar.f());
        linkedHashMap.put("quantity", hVar.e());
        linkedHashMap.put("business", hVar.a());
        if (hVar.g()) {
            linkedHashMap.put("isFreeGift", "true");
        }
        String strC = hVar.c();
        if (strC != null && strC.length() != 0) {
            linkedHashMap.put("fromPageHash", hVar.c());
        }
        String strB = hVar.b();
        if (strB != null) {
            linkedHashMap.put("eventId", strB);
        }
        f(linkedHashMap);
    }

    public final void d(@Nullable String str, @Nullable String str2, @Nullable String str3, int i, boolean z, @Nullable String str4, @NotNull FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-896172931")) {
            iSurgeon.surgeon$dispatch("-896172931", new Object[]{this, str, str2, str3, Integer.valueOf(i), Boolean.valueOf(z), str4, fragmentActivity});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "navContext");
        if (str == null) {
            return;
        }
        String strA = str + "&productId=" + str2 + "&skuId=" + str3 + "&quantity=" + i;
        if (z) {
            strA = android.taobao.windvane.jsbridge.api.d.b(strA, "&isFreeGift=true");
        }
        if (str4 != null && str4.length() > 0) {
            strA = com.aliexpress.framework.base.a.a(strA, "&business=", str4);
        }
        Nav.d(fragmentActivity).z(strA);
    }

    public final void e(@NotNull h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867461361")) {
            iSurgeon.surgeon$dispatch("-1867461361", new Object[]{this, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("productId", hVar.d());
        linkedHashMap.put("skuId", hVar.f());
        linkedHashMap.put("quantity", hVar.e());
        linkedHashMap.put("business", hVar.a());
        String strC = hVar.c();
        if (strC != null && strC.length() != 0) {
            linkedHashMap.put("fromPageHash", hVar.c());
        }
        f(linkedHashMap);
    }

    public final void f(LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715106617")) {
            iSurgeon.surgeon$dispatch("715106617", new Object[]{this, linkedHashMap});
            return;
        }
        xm.a aVar = new xm.a();
        aVar.a = "AEDetailNPieceAddedToCart";
        aVar.b = linkedHashMap;
        vm.e.a().e(aVar, EventMode.BROADCAST);
        com.aliexpress.android.moduleaisku.util.k.a.a(linkedHashMap, "AEDetailNPieceAddedToCart");
    }

    @NotNull
    public final LiveData<i<AddToShopcartResult>> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-187443224") ? (LiveData) iSurgeon.surgeon$dispatch("-187443224", new Object[]{this}) : this.c;
    }

    @NotNull
    public final LiveData<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-465858414") ? (LiveData) iSurgeon.surgeon$dispatch("-465858414", new Object[]{this}) : this.e;
    }

    public final void i(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175439500")) {
            iSurgeon.surgeon$dispatch("-1175439500", new Object[]{this, Long.valueOf(j)});
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("userTextType", "StockNotEnough");
            k.b("Detail", "AddCart", System.currentTimeMillis() - j, (String) this.d.d(), null, jSONObject, 16);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
