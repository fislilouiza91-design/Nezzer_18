package com.aliexpress.android.moduleaidetail.ui.event;

import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaisku.util.z;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AIProductDetailFragment a;

    @NotNull
    public final AIProductDetailViewModel b;
    public boolean c;
    public boolean d;
    public long e;

    @Nullable
    public HashMap<String, String> f;

    @Nullable
    public HashMap<String, String> g;

    public l(@NotNull AIProductDetailFragment aIProductDetailFragment, @NotNull AIProductDetailViewModel aIProductDetailViewModel) {
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "viewModel");
        this.a = aIProductDetailFragment;
        this.b = aIProductDetailViewModel;
    }

    public static void a(l lVar, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1611514316")) {
            iSurgeon.surgeon$dispatch("-1611514316", new Object[]{lVar, bool});
            return;
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        if (kotlin.jvm.internal.i.a(bool, Boolean.TRUE)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1551861445")) {
                iSurgeon2.surgeon$dispatch("-1551861445", new Object[]{lVar});
            } else {
                ke.i.f("Page_ProductDetail", "detail_tti_stage", i0.k(new Pair[]{new Pair("stage", "page_ready"), new Pair("cost_ms", String.valueOf((System.nanoTime() - lVar.e) / 1000000))}));
            }
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "218292865")) {
            iSurgeon.surgeon$dispatch("218292865", new Object[]{this});
        }
    }

    public final void c(@Nullable String str) {
        String string;
        String string2;
        String string3;
        double d;
        String strE;
        String strE2;
        String str2;
        String string4;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strN;
        String strV;
        String strY;
        String strH;
        String strP;
        String strZ;
        String strC0;
        String strY2;
        String strA0;
        String strF;
        String strD0;
        String strI;
        String strW;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        JSONObject jSONObject7;
        String string5;
        JSONObject jSONObject8;
        JSONObject jSONObject9;
        String string6;
        JSONObject jSONObject10;
        String string7;
        AIProductDetailViewModel aIProductDetailViewModel = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "973444035")) {
            iSurgeon.surgeon$dispatch("973444035", new Object[]{this, str});
            return;
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject11 = (JSONObject) aIProductDetailViewModel.r2().d();
            y50.i iVarN2 = aIProductDetailViewModel.N2();
            String str3 = InitSecurityBridge.BLANK_STRING;
            if (jSONObject11 == null || (jSONObject10 = jSONObject11.getJSONObject("sellerInfo")) == null || (string7 = jSONObject10.getString("sellerId")) == null || (string = string7.toString()) == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
            map.put("sellerAdminSeq", string);
            if (jSONObject11 == null || (jSONObject9 = jSONObject11.getJSONObject("itemInfo")) == null || (string6 = jSONObject9.getString("categoryId")) == null || (string2 = string6.toString()) == null) {
                string2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("categoryId", string2);
            map.put("topCategoryId", (jSONObject11 == null || (jSONObject8 = jSONObject11.getJSONObject("itemInfo")) == null) ? null : jSONObject8.getString("topCategoryId"));
            if (jSONObject11 == null || (jSONObject7 = jSONObject11.getJSONObject("productInfo")) == null || (string5 = jSONObject7.getString("productType")) == null || (string3 = string5.toString()) == null) {
                string3 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("productType", string3);
            Amount amount = (jSONObject11 == null || (jSONObject5 = jSONObject11.getJSONObject("priceInfo")) == null || (jSONObject6 = jSONObject5.getJSONObject("saleMaxPrice")) == null) ? null : (Amount) jSONObject6.toJavaObject(Amount.class);
            if (amount != null) {
                d = 0.0d;
                if (amount.value > 0.0d && amount.currency != null) {
                    map.put("maxProductPrice", amount.currency + '_' + amount.value);
                }
            } else {
                d = 0.0d;
            }
            Amount amount2 = (jSONObject11 == null || (jSONObject3 = jSONObject11.getJSONObject("priceInfo")) == null || (jSONObject4 = jSONObject3.getJSONObject("saleMinPrice")) == null) ? null : (Amount) jSONObject4.toJavaObject(Amount.class);
            if (amount2 != null && amount2.value > d && amount2.currency != null) {
                map.put("minProductPrice", amount2.currency + '_' + amount2.value);
            }
            map.put("buriedData", jSONObject11 != null ? jSONObject11.getString("buriedData") : null);
            if (iVarN2 == null || (strE = iVarN2.D()) == null) {
                strE = iVarN2 != null ? iVarN2.E() : null;
            }
            map.put("priceConsistencyInfo", p50.a.a.b(jSONObject11, aIProductDetailViewModel.j2(), strE, this.f));
            map.put("logisticsConsistencyInfo", p50.c.a.b(jSONObject11, aIProductDetailViewModel.j2(), iVarN2 != null ? iVarN2.B() : null, this.g));
            if (iVarN2 != null && (strW = iVarN2.W()) != null) {
                if (strW.length() <= 0) {
                    strW = null;
                }
                if (strW != null) {
                    map.put("sourceType", strW);
                    kotlin.l lVar = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strI = iVarN2.i()) != null) {
                if (strI.length() <= 0) {
                    strI = null;
                }
                if (strI != null) {
                    map.put("sourceChannel", strI);
                    kotlin.l lVar2 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strD0 = iVarN2.d0()) != null) {
                if (strD0.length() <= 0) {
                    strD0 = null;
                }
                if (strD0 != null) {
                    map.put("trackParams", strD0);
                    kotlin.l lVar3 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strF = iVarN2.F()) != null) {
                if (strF.length() <= 0) {
                    strF = null;
                }
                if (strF != null) {
                    map.put("pdp_src", strF);
                    kotlin.l lVar4 = kotlin.l.a;
                }
            }
            map.put("sku_count", String.valueOf(aIProductDetailViewModel.X2().A().size()));
            y50.a aVar = (y50.a) aIProductDetailViewModel.U1().d();
            if (aVar == null || (strE2 = aVar.e()) == null) {
                strE2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("firstRenderSkuId", strE2);
            if (iVarN2 != null && (strA0 = iVarN2.a0()) != null) {
                str3 = strA0;
            }
            map.put("targetPage", str3);
            if (jSONObject11 != null) {
                str2 = "success";
            } else {
                str2 = (aIProductDetailViewModel.k2().d() == null && !kotlin.jvm.internal.i.a(aIProductDetailViewModel.n2().d(), Boolean.TRUE)) ? "loadingBack" : "failed";
            }
            map.put("pdp_render_status", str2);
            if (iVarN2 != null && (strY2 = iVarN2.y()) != null) {
                if (strY2.length() <= 0) {
                    strY2 = null;
                }
                if (strY2 != null) {
                    map.put("md", strY2);
                    kotlin.l lVar5 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strC0 = iVarN2.c0()) != null) {
                if (strC0.length() <= 0) {
                    strC0 = null;
                }
                if (strC0 != null) {
                    map.put(InitSecurityBridge.ARGS_TID, strC0);
                    kotlin.l lVar6 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strZ = iVarN2.Z()) != null) {
                if (strZ.length() <= 0) {
                    strZ = null;
                }
                if (strZ != null) {
                    map.put("srcSns", strZ);
                    kotlin.l lVar7 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strP = iVarN2.P()) != null) {
                if (strP.length() <= 0) {
                    strP = null;
                }
                if (strP != null) {
                    map.put("_t", strP);
                    kotlin.l lVar8 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strH = iVarN2.h()) != null) {
                if (strH.length() <= 0) {
                    strH = null;
                }
                if (strH != null) {
                    map.put("businessType", strH);
                    kotlin.l lVar9 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strY = iVarN2.Y()) != null) {
                if (strY.length() <= 0) {
                    strY = null;
                }
                if (strY != null) {
                    map.put("spreadType", strY);
                    kotlin.l lVar10 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strV = iVarN2.v()) != null) {
                if (strV.length() <= 0) {
                    strV = null;
                }
                if (strV != null) {
                    map.put("invitationCode", strV);
                    kotlin.l lVar11 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strN = iVarN2.n()) != null) {
                if (strN.length() <= 0) {
                    strN = null;
                }
                if (strN != null) {
                    map.put("customShareIcon", strN);
                    kotlin.l lVar12 = kotlin.l.a;
                }
            }
            z zVar = z.a;
            if (zVar.y1() && str != null && str.length() != 0) {
                map.put("productId", str);
            }
            JSONObject jSONObject12 = (jSONObject11 == null || (jSONObject = jSONObject11.getJSONObject("buriedLogInfo")) == null || (jSONObject2 = jSONObject.getJSONObject("buriedDataMap")) == null) ? null : jSONObject2.getJSONObject("tabRelation");
            if (jSONObject12 != null && !zVar.g0() && (string4 = jSONObject12.getString("originalProductId")) != null) {
                String str4 = string4.length() > 0 ? string4 : null;
                if (str4 != null) {
                    map.put("productId", str4);
                    kotlin.l lVar13 = kotlin.l.a;
                }
            }
            if (jSONObject12 != null) {
                String string8 = jSONObject12.getString("wholesaleItemPreFixString");
                if (string8 != null) {
                    map.put("wholesale_item_id", string8 + ':' + aIProductDetailViewModel.g3());
                    kotlin.l lVar14 = kotlin.l.a;
                }
                String string9 = jSONObject12.getString("retailItemPreFixString");
                if (string9 != null) {
                    map.put("retail_item_id", string9 + ':' + aIProductDetailViewModel.M2());
                    kotlin.l lVar15 = kotlin.l.a;
                }
            }
            ke.i.B(this.a, true, map);
        } catch (Exception unused) {
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62213921")) {
            iSurgeon.surgeon$dispatch("-62213921", new Object[]{this});
            return;
        }
        this.e = System.nanoTime();
        this.c = false;
        this.d = false;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823489610")) {
            iSurgeon.surgeon$dispatch("823489610", new Object[]{this});
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            i("price_ready");
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118456193")) {
            iSurgeon.surgeon$dispatch("-118456193", new Object[]{this});
        } else {
            if (this.d) {
                return;
            }
            this.d = true;
            i("shipping_ready");
        }
    }

    public final void g(@NotNull x xVar, @NotNull e0 e0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282963794")) {
            iSurgeon.surgeon$dispatch("282963794", new Object[]{this, xVar, e0Var});
        } else {
            kotlin.jvm.internal.i.f(e0Var, "finishLiveData");
            e0Var.f(xVar, new com.alibaba.aliexpress.android.search.activate.nav.activate.k(this, 2));
        }
    }

    public final void h() {
        String str;
        AIProductDetailViewModel aIProductDetailViewModel = this.b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846664629")) {
            iSurgeon.surgeon$dispatch("-1846664629", new Object[]{this});
            return;
        }
        try {
            long jNanoTime = (System.nanoTime() - this.e) / 1000000;
            JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jSONObject != null) {
                str = "success";
            } else {
                str = aIProductDetailViewModel.k2().d() != null ? "failed" : "loadingBack";
            }
            linkedHashMap.put("renderStatus", str);
            linkedHashMap.put("shipto", tg0.e.q().g());
            linkedHashMap.put("productId", aIProductDetailViewModel.F2());
            linkedHashMap.put("totalCost", String.valueOf(jNanoTime));
            ke.i.t("Page_Detail", "CostStatistics", linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("TTI", Double.valueOf(jNanoTime));
            linkedHashMap2.put("networkCost", Double.valueOf(aIProductDetailViewModel.A2()));
            ke.i.k("Page_Detail", (LinkedHashMap) null, linkedHashMap2);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-522122462")) {
            iSurgeon.surgeon$dispatch("-522122462", new Object[]{this, str});
        } else {
            ke.i.f("Page_ProductDetail", "detail_tti_stage", i0.k(new Pair[]{new Pair("stage", str), new Pair("cost_ms", String.valueOf((System.nanoTime() - this.e) / 1000000))}));
        }
    }

    public final void j(@NotNull HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-573847509")) {
            iSurgeon.surgeon$dispatch("-573847509", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "info");
        HashMap<String, String> map2 = this.f;
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.putAll(map);
        this.f = map2;
    }

    public final void k(@NotNull HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869368100")) {
            iSurgeon.surgeon$dispatch("869368100", new Object[]{this, map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "info");
        HashMap<String, String> map2 = this.g;
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.putAll(map);
        this.g = map2;
    }
}
