package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import android.os.Bundle;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.recommend.CartReducePriceItem;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.usecase.ProductAHEFloorUseCase;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.common.util.s;
import com.aliexpress.component.ship.TradeShippingMethodInputParams;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.l;
import kotlin.text.w;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ProductAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public ProductAHEFloorViewModel$onPrepare$1 f;

    @NotNull
    public ProductAHEFloorViewModel$navigator$1 g;
    public boolean h;

    @NotNull
    public ProductAHEFloorViewModel$couponRefreshDelegate$1 i;

    @NotNull
    public ProductAHEFloorViewModel$couponCheckboxDelegate$1 j;

    @NotNull
    public ProductAHEFloorViewModel$loadingDialogFactory$1 k;

    @NotNull
    public ProductAHEFloorViewModel$shippingNavigator$1 l;

    @NotNull
    public ProductAHEFloorViewModel$bundleFactory$1 m;

    public static final void b1(ProductAHEFloorViewModel productAHEFloorViewModel, boolean z) {
        lu.a aVarC;
        lu.a aVarC2;
        productAHEFloorViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555905306")) {
            iSurgeon.surgeon$dispatch("1555905306", new Object[]{productAHEFloorViewModel, Boolean.valueOf(z)});
            return;
        }
        JSONObject jSONObjectP1 = productAHEFloorViewModel.p1();
        if (jSONObjectP1 == null) {
            return;
        }
        jSONObjectP1.put("checked", Boolean.valueOf(z));
        productAHEFloorViewModel.getComponent().record();
        JSONObject jSONObject = jSONObjectP1.getJSONObject("checkbox");
        if (jSONObject != null) {
            jSONObject.put("selected", Boolean.valueOf(z));
            productAHEFloorViewModel.getComponent().writeFields("checkbox", jSONObject);
        }
        productAHEFloorViewModel.getComponent().writeFields("operationType", "CHECKBOX");
        productAHEFloorViewModel.getComponent().writeFields("itemView", jSONObjectP1);
        Pair pair = new Pair("operationType", "CHECKBOX");
        JSONObject fields = productAHEFloorViewModel.getComponent().getFields();
        LinkedHashMap linkedHashMapK = i0.k(new Pair[]{pair, new Pair("checkbox", fields != null ? fields.getJSONObject("checkbox") : null)});
        lu.b bVarU0 = productAHEFloorViewModel.U0();
        if (bVarU0 != null && (aVarC2 = bVarU0.c()) != null) {
            aVarC2.a("async", i0.k(new Pair[]{new Pair("action", "select_item"), new Pair("cartId", jSONObjectP1.getString("cartId")), new Pair("checked", Boolean.valueOf(z)), new Pair("operationType", "CHECKBOX"), new Pair("asyncObject", productAHEFloorViewModel.getComponent()), new Pair("asyncParam", linkedHashMapK)}));
        }
        EventCenter eventCenterB = EventCenter.b();
        EventType eventTypeBuild = EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cartId", jSONObjectP1.getString("cartId"));
        l lVar = l.a;
        eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject2));
        lu.b bVarU1 = productAHEFloorViewModel.U0();
        if (bVarU1 == null || (aVarC = bVarU1.c()) == null) {
            return;
        }
        aVarC.a("refresh_summary", null);
    }

    public static final void c1(ProductAHEFloorViewModel productAHEFloorViewModel) {
        productAHEFloorViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683865835")) {
            iSurgeon.surgeon$dispatch("-1683865835", new Object[]{productAHEFloorViewModel});
            return;
        }
        JSONObject jSONObjectP1 = productAHEFloorViewModel.p1();
        if (jSONObjectP1 == null) {
            return;
        }
        EventCenter.b().d(EventBean.build(EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001), jSONObjectP1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$collectStoreCoupon$3] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$collectStoreCoupon$2] */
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
    public static void g1(final ProductAHEFloorViewModel productAHEFloorViewModel, final Context context) {
        JSONObject fields;
        JSONObject jSONObject;
        boolean z = true;
        productAHEFloorViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        final kv1.a aVar = null;
        if (InstrumentAPI.support(iSurgeon, "-200506545")) {
            iSurgeon.surgeon$dispatch("-200506545", new Object[]{productAHEFloorViewModel, context, null});
            return;
        }
        if (productAHEFloorViewModel.h || (fields = productAHEFloorViewModel.getComponent().getFields()) == null || (jSONObject = fields.getJSONObject("cartPriceReductionItem")) == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("extendDTO");
        String string = jSONObject2 != null ? jSONObject2.getString("encryptAssignInfo") : null;
        if (string == null || string.length() == 0) {
            return;
        }
        try {
            wu.d dVar = wu.d.a;
            ke.f fVarV0 = productAHEFloorViewModel.V0();
            if (fVarV0 == null) {
                z = false;
            }
            wu.d.j(dVar, z ? fVarV0 : null, "Click_coupon_collect", productAHEFloorViewModel.d1(jSONObject), null, 24);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        final ou.b bVar = (ou.b) productAHEFloorViewModel.k.invoke(context);
        bVar.show();
        iu.c.a.b(h0.b(new Pair("bizExtension", string)), new p<JSONObject, Map<String, ? extends Object>, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$collectStoreCoupon$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((JSONObject) obj, (Map<String, ? extends Object>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject3, @NotNull Map<String, ? extends Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1463975673")) {
                    iSurgeon2.surgeon$dispatch("1463975673", new Object[]{this, jSONObject3, map});
                    return;
                }
                kotlin.jvm.internal.i.f(jSONObject3, "result");
                kotlin.jvm.internal.i.f(map, "<anonymous parameter 1>");
                bVar.dismiss();
                String string2 = jSONObject3.getString("resultMSG");
                if (string2 != null && string2.length() != 0) {
                    ToastUtil.b(context.getApplicationContext(), 0, string2);
                }
                if (!jSONObject3.getBooleanValue("resultFlag")) {
                    LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("result_code", jSONObject3.getString("resultCode")), new Pair("result_msg", string2)});
                    wu.d dVar2 = wu.d.a;
                    ke.f fVarV1 = productAHEFloorViewModel.V0();
                    wu.d.f(dVar2, fVarV1 != null ? fVarV1 : null, "Cart_collect_failure", linkedHashMapK);
                    return;
                }
                productAHEFloorViewModel.q1();
                productAHEFloorViewModel.m1().invoke();
                kv1.a<l> aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                productAHEFloorViewModel.j1().invoke(Boolean.TRUE);
                JSONObject jSONObjectP1 = productAHEFloorViewModel.p1();
                productAHEFloorViewModel.n1(jSONObjectP1 != null ? jSONObjectP1.getString("cartId") : null);
                wu.d dVar3 = wu.d.a;
                ke.f fVarV2 = productAHEFloorViewModel.V0();
                wu.d.f(dVar3, fVarV2 != null ? fVarV2 : null, "Cart_collect_success", new LinkedHashMap());
            }
        }, new kv1.l<Exception, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$collectStoreCoupon$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Exception) obj);
                return l.a;
            }

            public final void invoke(@NotNull Exception exc) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-349037405")) {
                    iSurgeon2.surgeon$dispatch("-349037405", new Object[]{this, exc});
                    return;
                }
                kotlin.jvm.internal.i.f(exc, "<anonymous parameter 0>");
                bVar.dismiss();
                wu.d dVar2 = wu.d.a;
                ke.f fVarV1 = productAHEFloorViewModel.V0();
                if (!(fVarV1 != null)) {
                    fVarV1 = null;
                }
                wu.d.f(dVar2, fVarV1, "Cart_collect_failure", i0.k(new Pair[]{new Pair("result_code", (Object) null), new Pair("result_msg", (Object) null)}));
            }
        });
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    @Nullable
    public final JSONObject X0(@Nullable Context context, @Nullable JSONObject jSONObject) {
        CartScene cartSceneL;
        Map<String, CartReducePriceItem> mapK;
        CartReducePriceItem cartReducePriceItem;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        HashMap<String, Object> mapA;
        JSONObject jSONObject4;
        boolean booleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721008727")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-721008727", new Object[]{this, context, jSONObject});
        }
        lu.b bVarU0 = U0();
        if (bVarU0 != null && (cartSceneL = bVarU0.l()) != null) {
            JSONObject jSONObjectP1 = p1();
            String string = jSONObjectP1 != null ? jSONObjectP1.getString("cartId") : null;
            if (string != null) {
                Map<String, Object> mapN = com.aliexpress.android.aeaicart.repo.repository.a.a.n(cartSceneL, string);
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "202235714")) {
                    iSurgeon2.surgeon$dispatch("202235714", new Object[]{this, string});
                } else {
                    lu.b bVarU1 = U0();
                    if (bVarU1 == null || (mapK = bVarU1.k()) == null || (cartReducePriceItem = mapK.get(string)) == null) {
                        JSONObject fields = getComponent().getFields();
                        if (fields != null) {
                            fields.remove("cartPriceReductionItem");
                        }
                    } else {
                        if (cartReducePriceItem.getHasCollected()) {
                            this.h = true;
                        }
                        JSONObject object = JSON.parseObject(JSON.toJSONString(cartReducePriceItem));
                        JSONObject fields2 = getComponent().getFields();
                        if (fields2 != null) {
                            fields2.put("cartPriceReductionItem", object);
                        }
                    }
                }
                if (mapN.isEmpty()) {
                    JSONObject fields3 = getComponent().getFields();
                    if (fields3 != null && (jSONObject2 = fields3.getJSONObject("checkbox")) != null) {
                        booleanValue = jSONObject2.getBooleanValue("selected");
                    }
                } else {
                    Object obj = mapN.get("checked");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    if (bool != null) {
                        booleanValue = bool.booleanValue();
                    } else {
                        JSONObject fields4 = getComponent().getFields();
                        if (fields4 != null && (jSONObject4 = fields4.getJSONObject("checkbox")) != null) {
                            booleanValue = jSONObject4.getBooleanValue("selected");
                        }
                    }
                }
                lu.b bVarU2 = U0();
                if (bVarU2 != null && (mapA = bVarU2.a()) != null) {
                    mapA.put("checkStatus_".concat(string), String.valueOf(booleanValue));
                }
                Object objClone = jSONObject.clone();
                JSONObject jSONObject5 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
                if (jSONObject5 != null) {
                    Object obj2 = jSONObject5.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                    JSONObject jSONObject6 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    Object objClone2 = jSONObject6 != null ? jSONObject6.clone() : null;
                    JSONObject jSONObject7 = objClone2 instanceof JSONObject ? (JSONObject) objClone2 : null;
                    if (jSONObject7 != null) {
                        jSONObject5.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject7);
                        if (!mapN.isEmpty()) {
                            Object obj3 = mapN.get("checked");
                            Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                            if (bool2 != null) {
                                Object obj4 = jSONObject7.get("checkbox");
                                JSONObject jSONObject8 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                                Object objClone3 = jSONObject8 != null ? jSONObject8.clone() : null;
                                JSONObject jSONObject9 = objClone3 instanceof JSONObject ? (JSONObject) objClone3 : null;
                                if (jSONObject9 != null) {
                                    jSONObject9.put("selected", bool2);
                                }
                                if (jSONObject9 != null) {
                                    jSONObject7.put("checkbox", jSONObject9);
                                }
                            }
                            Object obj5 = mapN.get("quantity");
                            Integer num = obj5 instanceof Integer ? (Integer) obj5 : null;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                Object obj6 = jSONObject7.get("quantityView");
                                JSONObject jSONObject10 = obj6 instanceof JSONObject ? (JSONObject) obj6 : null;
                                Object objClone4 = jSONObject10 != null ? jSONObject10.clone() : null;
                                JSONObject jSONObject11 = objClone4 instanceof JSONObject ? (JSONObject) objClone4 : null;
                                if (jSONObject11 != null) {
                                    jSONObject11.put("current", String.valueOf(iIntValue));
                                }
                                if (jSONObject11 != null) {
                                    jSONObject7.put("quantityView", jSONObject11);
                                }
                            }
                        }
                        jSONObject5.put("hasCollectCoupon", Boolean.valueOf(this.h));
                        JSONObject fields5 = getComponent().getFields();
                        if (fields5 != null && (jSONObject3 = fields5.getJSONObject("cartPriceReductionItem")) != null) {
                            jSONObject5.put("cartPriceReductionItem", JSON.parseObject(JSON.toJSONString(jSONObject3)));
                        }
                    }
                    return jSONObject5;
                }
            }
        }
        return jSONObject;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35629665")) {
            iSurgeon.surgeon$dispatch("-35629665", new Object[]{this});
        } else {
            super.Y0();
            EventCenter.b().f(this);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383827227")) {
            iSurgeon.surgeon$dispatch("-383827227", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        final ProductAHEFloorUseCase productAHEFloorUseCase = new ProductAHEFloorUseCase(getComponent(), bVarU0);
        this.f = new q<String, JSONObject, Context, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel$onPrepare$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public final void invoke(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2118431318")) {
                    iSurgeon2.surgeon$dispatch("2118431318", new Object[]{this, str, jSONObject, context});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "action");
                if (str.equals("changeSku") && context != null) {
                    this.this$0.f1(context);
                    return;
                }
                if (str.equals("updateFreight") && context != null) {
                    this.this$0.e1(context);
                    return;
                }
                if (!str.equals("collectCoupon") || context == null) {
                    Boolean boolV0 = this.this$0.V0();
                    productAHEFloorUseCase.e(str, jSONObject, context, boolV0 != null ? boolV0 : null);
                    return;
                }
                Boolean bool = jSONObject != null ? jSONObject.getBoolean("isSubvention") : null;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                ProductAHEFloorViewModel productAHEFloorViewModel = this.this$0;
                if (zBooleanValue) {
                    productAHEFloorViewModel.h1();
                } else {
                    ProductAHEFloorViewModel.g1(productAHEFloorViewModel, context);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, (JSONObject) obj2, (Context) obj3);
                return l.a;
            }
        };
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1604716356")) {
            iSurgeon2.surgeon$dispatch("1604716356", new Object[]{this});
            return;
        }
        try {
            JSONObject fields = getComponent().getFields();
            JSONObject jSONObject = fields != null ? fields.getJSONObject("cartPriceReductionItem") : null;
            if (jSONObject != null) {
                JSONObject jSONObjectP1 = p1();
                String string = jSONObjectP1 != null ? jSONObjectP1.getString("cartId") : null;
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                N0("reduce".concat(string), !kotlin.jvm.internal.i.a(jSONObject.getString("businessType"), CartReducePriceItem.REDUCE_TYPE_RECOMMEND) ? "Show_coupon_collect" : "Cart_sameItems_detail", null, d1(jSONObject));
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final Map<String, String> d1(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746763738")) {
            return (Map) iSurgeon.surgeon$dispatch("1746763738", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("popInfo");
        Pair pair = new Pair("sameSku_id", jSONObject2 != null ? jSONObject2.getString("skuId") : null);
        Pair pair2 = new Pair("sameItem_id", jSONObject2 != null ? jSONObject2.getString("itemId") : null);
        JSONObject fields = getComponent().getFields();
        Pair pair3 = new Pair("sku_id", fields != null ? fields.getString("skuId") : null);
        JSONObject fields2 = getComponent().getFields();
        return i0.k(new Pair[]{pair, pair2, pair3, new Pair("item_id", fields2 != null ? fields2.getString("itemId") : null), new Pair("business_type", jSONObject.getString("businessType")), new Pair("sub_business_type", jSONObject.getString("subBizType"))});
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final void e1(@NotNull Context context) {
        Amount amount;
        Object obj;
        Bundle bundle;
        JSONObject jSONObject;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569918986")) {
            iSurgeon.surgeon$dispatch("1569918986", new Object[]{this, context});
            return;
        }
        ke.f fVarV0 = V0();
        try {
            wu.d.j(wu.d.a, fVarV0 != null ? fVarV0 : null, "Click_logistic", null, null, 28);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        JSONObject jSONObjectO1 = o1();
        if (jSONObjectO1 != null && kotlin.jvm.internal.i.a(jSONObjectO1.getString("showType"), "SHOW_AND_SWITCH")) {
            JSONObject jSONObjectP1 = p1();
            com.aliexpress.android.aeaicart.repo.repository.b.a.a(jSONObjectP1 != null ? jSONObjectP1.getString("cartId") : null, this);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "904541273")) {
                bundle = (Bundle) iSurgeon2.surgeon$dispatch("904541273", new Object[]{this, context});
            } else {
                Bundle bundle2 = (Bundle) this.m.invoke();
                JSONObject jSONObjectO2 = o1();
                String string = jSONObjectO2 != null ? jSONObjectO2.getString("chosenFreightService") : null;
                String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
                boolean booleanValue = jSONObjectO2 != null ? jSONObjectO2.getBooleanValue("freeShipping") : false;
                String string2 = jSONObjectO2 != null ? jSONObjectO2.getString("freightExt") : null;
                String str2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
                JSONObject jSONObjectP2 = p1();
                String string3 = jSONObjectP2 != null ? jSONObjectP2.getString("cartId") : null;
                String str3 = string3 == null ? InitSecurityBridge.BLANK_STRING : string3;
                String string4 = jSONObjectP2 != null ? jSONObjectP2.getString("itemId") : null;
                String str4 = string4 == null ? InitSecurityBridge.BLANK_STRING : string4;
                boolean booleanValue2 = jSONObjectP2 != null ? jSONObjectP2.getBooleanValue("checked") : false;
                JSONObject fields = getComponent().getFields();
                JSONObject jSONObject2 = fields != null ? fields.getJSONObject("quantityView") : null;
                int intValue = jSONObject2 != null ? jSONObject2.getIntValue("current") : 1;
                int intValue2 = jSONObject2 != null ? jSONObject2.getIntValue("max") : intValue;
                JSONObject jSONObject3 = jSONObjectP2 != null ? jSONObjectP2.getJSONObject("sku") : null;
                String string5 = jSONObject3 != null ? jSONObject3.getString("shipFromId") : null;
                String string6 = jSONObject3 != null ? jSONObject3.getString("shipFromCountry") : null;
                if (jSONObjectP2 == null || (jSONObject = jSONObjectP2.getJSONObject("retailPriceJSON")) == null) {
                    amount = null;
                } else {
                    amount = new Amount();
                    amount.currency = jSONObject.getString("currency");
                    try {
                        amount.value = jSONObject.getDoubleValue("value");
                        obj2 = Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        obj2 = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    Result.box-impl(obj2);
                }
                try {
                    obj = Result.constructor-impl(tg0.e.q().g());
                } catch (Throwable th3) {
                    obj = Result.constructor-impl(kotlin.g.a(th3));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                String str5 = (String) obj;
                String str6 = str2;
                String str7 = string5;
                String str8 = string6;
                TradeShippingMethodInputParams tradeShippingMethodInputParams = new TradeShippingMethodInputParams(str3, str4, str7, str8, amount, str, null, intValue, intValue2, 4, booleanValue2, InitSecurityBridge.BLANK_STRING, str5 == null ? InitSecurityBridge.BLANK_STRING : str5, false, false, null);
                String str9 = str;
                tradeShippingMethodInputParams.setCanChangeShipTo(false);
                bundle2.putSerializable("keyTradeShippingMethodInputParams", tradeShippingMethodInputParams);
                bundle2.putString("keyFromScene", "changeShippingMethodByTradeScene");
                bundle2.putString(LoginRefererHolder.EXT_PARAM, str6);
                bundle2.putBoolean("usingNewDXShipping", true);
                try {
                    String strB = ne.a.b(context);
                    bundle2.putString("shippingCostConsistencyTid", strB);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    kotlin.jvm.internal.i.e(strB, "shippingCostTrackId");
                    linkedHashMap.put("shippingCostConsistencyTid", strB);
                    linkedHashMap.put("productId", str4);
                    linkedHashMap.put("shopCartId", str3);
                    linkedHashMap.put("quantity", String.valueOf(intValue));
                    linkedHashMap.put("isChecked", String.valueOf(booleanValue2));
                    String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
                    kotlin.jvm.internal.i.e(appCurrencyCode, "getInstance().appCurrencyCode");
                    linkedHashMap.put("currency", appCurrencyCode);
                    if (str8 == null) {
                        str8 = r10;
                    }
                    linkedHashMap.put("shipFromId", str8);
                    linkedHashMap.put("shipFromCountry", str7 == null ? r10 : str7);
                    String strG = tg0.e.q().g();
                    kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
                    linkedHashMap.put("shipToCountry", strG);
                    Province provinceB = k.a().b();
                    String str10 = provinceB != null ? provinceB.code : null;
                    if (str10 == null) {
                        str10 = r10;
                    }
                    linkedHashMap.put("shipToProvince", str10);
                    City cityA = tg0.b.c().a();
                    String str11 = cityA != null ? cityA.code : null;
                    if (str11 == null) {
                        str11 = r10;
                    }
                    linkedHashMap.put("shipToCity", str11);
                    linkedHashMap.put("freightService", str9);
                    linkedHashMap.put("freeShipping", String.valueOf(booleanValue));
                    ke.i.u("cartShippingCostConsistentTrack", linkedHashMap);
                    Result.constructor-impl(l.a);
                } catch (Throwable th4) {
                    Result.constructor-impl(kotlin.g.a(th4));
                }
                bundle = bundle2;
            }
            this.l.invoke(context, bundle, "https://m.aliexpress.com/app/shipping.htm");
            EventCenter.b().e(this, new EventType[]{EventType.build("shipping_method_update_event", 2195)});
        }
    }

    public final void f1(@NotNull Context context) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090039848")) {
            iSurgeon.surgeon$dispatch("1090039848", new Object[]{this, context});
            return;
        }
        try {
            wu.d dVar = wu.d.a;
            ke.f fVarV0 = V0();
            wu.d.j(dVar, fVarV0 != null ? fVarV0 : null, "Click_sku", null, null, 28);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        JSONObject fields = getComponent().getFields();
        if (fields == null) {
            return;
        }
        JSONObject jSONObject = fields.getJSONObject("itemView");
        String str = InitSecurityBridge.BLANK_STRING;
        if (jSONObject == null || (string = jSONObject.getString("itemId")) == null) {
            string = jSONObject != null ? jSONObject.getString("id") : null;
            if (string == null) {
                string = InitSecurityBridge.BLANK_STRING;
            }
        }
        String string2 = jSONObject != null ? jSONObject.getString("skuId") : null;
        if (string2 != null) {
            str = string2;
        }
        JSONObject jSONObject2 = fields.getJSONObject("quantityView");
        int intValue = jSONObject2 != null ? jSONObject2.getIntValue("current") : 1;
        JSONObject jSONObject3 = fields.getJSONObject("cart2PdpParams");
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        String string3 = jSONObject != null ? jSONObject.getString("channelCode") : null;
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("cart2PdpParams", jSONObject3);
        StringBuilder sbC = ag0.i.c("https://m.aliexpress.com/app/sku.html?productId=", string, "&type=cart&selectedSkuId=", str, "&intent_extra_sku_from=from_add_to_shopcart&pdp_ext_f=");
        sbC.append(jSONObject4.toJSONString());
        sbC.append("&quantity=");
        sbC.append(intValue);
        String string4 = sbC.toString();
        if (string3 != null && string3.length() != 0) {
            string4 = s.b(string4, "sourceType", string3);
            kotlin.jvm.internal.i.e(string4, "addParamToUrl(skuUrl, \"sourceType\", channelCode)");
        }
        this.g.invoke(context, string4);
        EventCenter.b().e(this, new EventType[]{EventType.build("sku_info_exchanged", 2194)});
    }

    public final void h1() {
        l lVar;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653323498")) {
            iSurgeon.surgeon$dispatch("653323498", new Object[]{this});
            return;
        }
        try {
            JSONObject fields = getComponent().getFields();
            if (fields == null || (jSONObject = fields.getJSONObject("cartPriceReductionItem")) == null) {
                lVar = null;
            } else {
                wu.d dVar = wu.d.a;
                ke.f fVarV0 = V0();
                if (!(fVarV0 != null)) {
                    fVarV0 = null;
                }
                wu.d.j(dVar, fVarV0, "Click_coupon_collect", d1(jSONObject), null, 24);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        this.h = true;
        invoke();
        invoke(Boolean.TRUE);
        JSONObject jSONObjectP1 = p1();
        String string = jSONObjectP1 != null ? jSONObjectP1.getString("cartId") : null;
        JSONObject fields2 = getComponent().getFields();
        if ((fields2 != null ? fields2.getJSONObject("cartPriceReductionItem") : null) != null) {
            n1(string);
        }
    }

    @Nullable
    public final q<String, JSONObject, Context, l> i1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1142174306") ? (q) iSurgeon.surgeon$dispatch("-1142174306", new Object[]{this}) : this.f;
    }

    @NotNull
    public final kv1.l<Boolean, l> j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334766638") ? (kv1.l) iSurgeon.surgeon$dispatch("-334766638", new Object[]{this}) : this.j;
    }

    @NotNull
    public final kv1.a<l> m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1287173219") ? (kv1.a) iSurgeon.surgeon$dispatch("1287173219", new Object[]{this}) : this.i;
    }

    public final void n1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1253426445")) {
            iSurgeon.surgeon$dispatch("1253426445", new Object[]{this, str});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 != null) {
            bVarU0.p(str);
        }
        com.aliexpress.android.aeaicart.repo.repository.a.a.j(str);
    }

    public final JSONObject o1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694836686")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-694836686", new Object[]{this});
        }
        JSONObject jSONObjectP1 = p1();
        if (jSONObjectP1 != null) {
            return jSONObjectP1.getJSONObject("freightInfo");
        }
        return null;
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        lu.a aVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1497380508")) {
            iSurgeon.surgeon$dispatch("1497380508", new Object[]{this, eventBean});
            return;
        }
        l lVar = null;
        String eventName = eventBean != null ? eventBean.getEventName() : null;
        if (!kotlin.jvm.internal.i.a(eventName, "sku_info_exchanged")) {
            if (kotlin.jvm.internal.i.a(eventName, "shipping_method_update_event")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1733588641")) {
                    iSurgeon2.surgeon$dispatch("1733588641", new Object[]{this, eventBean});
                    return;
                }
                try {
                    boolean z = eventBean.object instanceof h;
                    Result.constructor-impl(l.a);
                    return;
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                    return;
                }
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "304167785")) {
            iSurgeon3.surgeon$dispatch("304167785", new Object[]{this, eventBean});
            return;
        }
        try {
            Object obj = eventBean.object;
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String?>");
            Map mapC = kotlin.jvm.internal.p.c(obj);
            String str = (String) mapC.get("skuId");
            JSONObject fields = getComponent().getFields();
            JSONObject jSONObject = fields != null ? fields.getJSONObject("itemView") : null;
            getComponent().record();
            getComponent().writeFields("operationType", "update_sku");
            if (jSONObject != null) {
                jSONObject.put("skuId", str);
            }
            getComponent().writeFields("itemView", jSONObject);
            getComponent().writeFields("skuId", str);
            JSONObject jSONObject2 = fields != null ? fields.getJSONObject("cartFeatures") : null;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            String str2 = (String) mapC.get("customizeInfoId");
            if (str2 != null && (!w.E(str2))) {
                IGalaxyComponent component = getComponent();
                jSONObject2.put("customizeInfoId", mapC.get("customizeInfoId"));
                l lVar2 = l.a;
                component.writeFields("cartFeatures", jSONObject2);
            }
            LinkedHashMap linkedHashMapK = i0.k(new Pair[]{new Pair("action", "update_sku"), new Pair("cartId", jSONObject != null ? jSONObject.getString("cartId") : null), new Pair("skuId", str), new Pair("customizeInfoId", mapC.get("customizeInfoId")), new Pair("asyncObject", getComponent())});
            lu.b bVarU0 = U0();
            if (bVarU0 != null && (aVarC = bVarU0.c()) != null) {
                aVarC.a("async", linkedHashMapK);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final JSONObject p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "888900143")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("888900143", new Object[]{this});
        }
        JSONObject fields = getComponent().getFields();
        if (fields == null) {
            return null;
        }
        return fields.getJSONObject("itemView");
    }

    public final void q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "786183775")) {
            iSurgeon.surgeon$dispatch("786183775", new Object[]{this, Boolean.TRUE});
        } else {
            this.h = true;
        }
    }
}
