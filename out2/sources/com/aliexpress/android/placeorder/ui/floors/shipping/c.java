package com.aliexpress.android.placeorder.ui.floors.shipping;

import android.content.Context;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.api.d;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.LoginRefererHolder;
import com.aliexpress.android.placeorder.types.WithUtParams;
import com.aliexpress.android.placeorder.types.shipping.usshipping.DeliveryAddressInfoExt;
import com.aliexpress.android.placeorder.types.shipping.usshipping.FreightInfo;
import com.aliexpress.android.placeorder.types.shipping.usshipping.POAmount;
import com.aliexpress.android.placeorder.types.shipping.usshipping.ProductInfoExt;
import com.aliexpress.android.placeorder.types.shipping.usshipping.ShippingOption;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.pojo.Amount;
import com.aliexpress.component.ship.TradeShippingMethodInputParams;
import com.aliexpress.component.ship.TradeShippingMethodOutputParams;
import com.aliexpress.service.nav.Nav;
import d80.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ShippingOption d;
    public final boolean e;
    public boolean f;

    public static final class a implements jt.c.InterfaceC0150c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.InterfaceC0150c
        @Nullable
        public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1382805530")) {
                return (jt.b) iSurgeon.surgeon$dispatch("-1382805530", new Object[]{this, iGalaxyComponent});
            }
            String compName = iGalaxyComponent.getCompName();
            if (compName == null || (!compName.equals("aeg_shipping_options_std") && !compName.equals("aeg_group_ship_options_std"))) {
                return null;
            }
            try {
                ShippingOption shippingOption = (ShippingOption) JSON.toJavaObject(iGalaxyComponent.getFields(), ShippingOption.class);
                if (shippingOption == null) {
                    shippingOption = new ShippingOption();
                }
                obj = Result.constructor-impl(new c(iGalaxyComponent, shippingOption));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            return (jt.b) (Result.isFailure-impl(obj) ? null : obj);
        }
    }

    public c(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull ShippingOption shippingOption) {
        super(iGalaxyComponent);
        this.d = shippingOption;
        JSONObject fields = iGalaxyComponent.getFields();
        Boolean bool = fields != null ? fields.getBoolean("disableShippingClick") : null;
        this.e = bool == null ? false : bool.booleanValue();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031630661")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2031630661", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.f) {
            e80.a.f fVar = (e80.a.f) aVar;
            String strC = fVar.c();
            int iB = fVar.b();
            Object objA = fVar.a();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "143242919")) {
                iSurgeon2.surgeon$dispatch("143242919", new Object[]{this, strC, Integer.valueOf(iB), objA});
            } else {
                kotlin.jvm.internal.i.f(strC, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
                if (strC.equals("UpdateShippingMethodEvent") && iB == 101 && (objA instanceof TradeShippingMethodOutputParams)) {
                    ShippingOption shippingOption = this.d;
                    ProductInfoExt productInfoExt = shippingOption.getProductInfoExt();
                    TradeShippingMethodOutputParams tradeShippingMethodOutputParams = (TradeShippingMethodOutputParams) objA;
                    if (kotlin.jvm.internal.i.a(tradeShippingMethodOutputParams.shopCartId, productInfoExt != null ? productInfoExt.shopCartId : null)) {
                        FreightInfo selectedFreightService = shippingOption.getSelectedFreightService();
                        if (selectedFreightService != null) {
                            selectedFreightService.serviceName = tradeShippingMethodOutputParams.newServiceName;
                        }
                        P0("ChangeLogisticsLine", new kv1.a<l>() { // from class: com.aliexpress.android.placeorder.ui.floors.shipping.USShippingOptionViewModelWithAHE$handleShippingOptionsEventCenter$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m890invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m890invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1430477027")) {
                                    iSurgeon3.surgeon$dispatch("1430477027", new Object[]{this});
                                } else {
                                    this.this$0.getData().writeFields("selectedFreightService", JSON.toJSON(this.this$0.c1().getSelectedFreightService()));
                                }
                            }
                        });
                    }
                }
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        FreightInfo selectedFreightService;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075022802")) {
            iSurgeon.surgeon$dispatch("-1075022802", new Object[]{this, gVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1639621896");
        ShippingOption shippingOption = this.d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1639621896", new Object[]{this});
        } else {
            com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
            f fVarE = gVarT0 != null ? gVarT0.e() : null;
            if (fVarE == null) {
                fVarE = null;
            }
            if (fVarE != null) {
                FreightInfo selectedFreightService2 = shippingOption.getSelectedFreightService();
                ke.i.B(fVarE, false, i0.g(new Pair[]{new Pair("shippingFee", selectedFreightService2 != null ? selectedFreightService2.shippingCostContent : null)}));
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1516606473")) {
            iSurgeon3.surgeon$dispatch("-1516606473", new Object[]{this});
        } else {
            try {
                FreightInfo selectedFreightService3 = shippingOption.getSelectedFreightService();
                String str2 = selectedFreightService3 != null ? selectedFreightService3.shippingUTParams : null;
                JSONObject object = str2 != null ? JSON.parseObject(str2) : null;
                if (object == null) {
                    object = new JSONObject();
                }
                String freightExt = shippingOption.getFreightExt();
                if (freightExt != null) {
                    object.put("skuId", JSON.parseObject(freightExt).get("p0"));
                }
                ProductInfoExt productInfoExt = shippingOption.getProductInfoExt();
                object.put("productId", productInfoExt != null ? productInfoExt.productId : null);
                com.aliexpress.android.placeorder.viewmodel.g gVarT1 = T0();
                if (gVarT1 != null) {
                    Object obj = gVarT1.d().get("shippingUTParamsList");
                    ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(JSON.toJSONString(object));
                    gVarT1.d().put("shippingUTParamsList", arrayList);
                }
            } catch (Throwable th) {
                com.aliexpress.service.utils.l.b("ShippingTrack", "prepare ut params error", th, new Object[0]);
            }
        }
        if (V0()) {
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1037370792")) {
            iSurgeon4.surgeon$dispatch("-1037370792", new Object[]{this});
            return;
        }
        if (this.f) {
            return;
        }
        h hVarU0 = U0();
        if (hVarU0 == null || !hVarU0.D()) {
            com.aliexpress.android.placeorder.viewmodel.g gVarT2 = T0();
            f fVarE2 = gVarT2 != null ? gVarT2.e() : null;
            f fVar = fVarE2 != null ? fVarE2 : null;
            if (fVar == null || (selectedFreightService = shippingOption.getSelectedFreightService()) == null || (str = selectedFreightService.shippingUTParams) == null || w.E(str)) {
                return;
            }
            String str3 = selectedFreightService.shippingUTParams;
            kotlin.jvm.internal.i.c(str3);
            Map<String, String> mapD1 = d1(str3);
            if (mapD1 == null || mapD1.isEmpty()) {
                return;
            }
            try {
                ke.i.h(fVar.getPage(), "PlaceOrderShipping_exp_v2", "af", mapD1);
                Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
            this.f = true;
        }
    }

    public final void a1(@NotNull Context context) {
        String str;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1482167630")) {
            iSurgeon.surgeon$dispatch("-1482167630", new Object[]{this, context});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2097838733")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("2097838733", new Object[]{this})).booleanValue();
        } else {
            DeliveryAddressInfoExt deliveryAddressInfoExt = this.d.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt == null || (str = deliveryAddressInfoExt.addressType) == null) {
                str = InitSecurityBridge.BLANK_STRING;
            }
            zBooleanValue = "delivery_method_official_store".equalsIgnoreCase(str) || this.e;
        }
        if (zBooleanValue) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-353037274")) {
            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-353037274", new Object[]{this})).booleanValue();
        } else {
            h hVarU0 = U0();
            if (hVarU0 != null && hVarU0.z()) {
                z = true;
            }
            zBooleanValue2 = true ^ z;
        }
        if (zBooleanValue2) {
            return;
        }
        try {
            e1();
            Nav.d(context).C(b1()).z("https://m.aliexpress.com/app/shipping.htm");
            f1();
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0138  */
    /* JADX WARN: Code duplicated, block: B:102:0x013b  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:89:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0127  */
    /* JADX WARN: Code duplicated, block: B:97:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0130  */
    public final Bundle b1() {
        int i;
        int i2;
        int i3;
        ProductInfoExt productInfoExt;
        String str;
        ProductInfoExt productInfoExt2;
        String str2;
        ProductInfoExt productInfoExt3;
        Amount amount;
        DeliveryAddressInfoExt deliveryAddressInfoExt;
        boolean z;
        DeliveryAddressInfoExt deliveryAddressInfoExt2;
        boolean z2;
        DeliveryAddressInfoExt deliveryAddressInfoExt3;
        String str3;
        FreightInfo selectedFreightService;
        String str4;
        DeliveryAddressInfoExt deliveryAddressInfoExt4;
        String str5;
        DeliveryAddressInfoExt deliveryAddressInfoExt5;
        String str6;
        DeliveryAddressInfoExt deliveryAddressInfoExt6;
        String str7;
        DeliveryAddressInfoExt deliveryAddressInfoExt7;
        String str8;
        String freightExt;
        String str9;
        FreightInfo selectedFreightService2;
        boolean z3;
        String str10;
        POAmount pOAmount;
        Object obj;
        String str11;
        int i4 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618191615")) {
            return (Bundle) iSurgeon.surgeon$dispatch("618191615", new Object[]{this});
        }
        Bundle bundle = new Bundle();
        ShippingOption shippingOption = this.d;
        if (shippingOption != null) {
            ProductInfoExt productInfoExt4 = shippingOption.getProductInfoExt();
            String str12 = productInfoExt4 != null ? productInfoExt4.shopCartId : null;
            ProductInfoExt productInfoExt5 = shippingOption.getProductInfoExt();
            String str13 = productInfoExt5 != null ? productInfoExt5.productId : null;
            try {
                ProductInfoExt productInfoExt6 = shippingOption.getProductInfoExt();
                int i5 = productInfoExt6 != null ? (int) productInfoExt6.productCount : 1;
                try {
                    ProductInfoExt productInfoExt7 = shippingOption.getProductInfoExt();
                    if (productInfoExt7 != null && (str11 = productInfoExt7.productMaxLimit) != null) {
                        i4 = Integer.parseInt(str11);
                    }
                    try {
                        Result.constructor-impl(l.a);
                        i3 = i4;
                        i2 = i5;
                    } catch (Throwable th) {
                        th = th;
                        int i6 = i5;
                        i = i4;
                        i4 = i6;
                        Result.constructor-impl(g.a(th));
                        i2 = i4;
                        i3 = i;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i4 = i5;
                    i = 1;
                    Result.constructor-impl(g.a(th));
                    i2 = i4;
                    i3 = i;
                    productInfoExt = shippingOption.getProductInfoExt();
                    if (productInfoExt != null) {
                        str = productInfoExt.shipFromID;
                    } else {
                        str = null;
                    }
                    productInfoExt2 = shippingOption.getProductInfoExt();
                    if (productInfoExt2 != null) {
                        str2 = productInfoExt2.shipFromCountry;
                    } else {
                        str2 = null;
                    }
                    productInfoExt3 = shippingOption.getProductInfoExt();
                    if (productInfoExt3 != null) {
                        amount = null;
                    } else {
                        amount = null;
                    }
                    String allProductIdAndCountStr = shippingOption.getAllProductIdAndCountStr();
                    deliveryAddressInfoExt = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt != null) {
                        z = deliveryAddressInfoExt.supportPickup;
                    } else {
                        z = false;
                    }
                    deliveryAddressInfoExt2 = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt2 != null) {
                        z2 = deliveryAddressInfoExt2.supportPostOffice;
                    } else {
                        z2 = false;
                    }
                    deliveryAddressInfoExt3 = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt3 != null) {
                        str3 = deliveryAddressInfoExt3.selectedServiceGroupName;
                    } else {
                        str3 = null;
                    }
                    selectedFreightService = shippingOption.getSelectedFreightService();
                    if (selectedFreightService != null) {
                        str4 = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str4 = InitSecurityBridge.BLANK_STRING;
                    }
                    deliveryAddressInfoExt4 = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt4 != null) {
                        str5 = deliveryAddressInfoExt4.shipToProvince;
                    } else {
                        str5 = null;
                    }
                    deliveryAddressInfoExt5 = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt5 != null) {
                        str6 = deliveryAddressInfoExt5.shipToCity;
                    } else {
                        str6 = null;
                    }
                    DeliveryAddressInfoExt deliveryAddressInfoExt8 = shippingOption.getDeliveryAddressInfoExt();
                    String str14 = deliveryAddressInfoExt8 != null ? deliveryAddressInfoExt8.shipToCountry : null;
                    deliveryAddressInfoExt6 = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt6 != null) {
                        str7 = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str7 = InitSecurityBridge.BLANK_STRING;
                    }
                    deliveryAddressInfoExt7 = shippingOption.getDeliveryAddressInfoExt();
                    if (deliveryAddressInfoExt7 != null) {
                        str8 = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str8 = InitSecurityBridge.BLANK_STRING;
                    }
                    freightExt = shippingOption.getFreightExt();
                    if (freightExt == null) {
                        str9 = InitSecurityBridge.BLANK_STRING;
                    } else {
                        str9 = freightExt;
                    }
                    selectedFreightService2 = shippingOption.getSelectedFreightService();
                    if (selectedFreightService2 != null) {
                        z3 = selectedFreightService2.usingNewDxShipping;
                    } else {
                        z3 = false;
                    }
                    TradeShippingMethodInputParams tradeShippingMethodInputParams = new TradeShippingMethodInputParams(d.b(str12, InitSecurityBridge.BLANK_STRING), str13, str, str2, amount, str4, null, i2, i3, 5, false, InitSecurityBridge.BLANK_STRING, str14, z2, z, allProductIdAndCountStr);
                    tradeShippingMethodInputParams.setSelectedServiceGroupName(str3);
                    tradeShippingMethodInputParams.setShipToProvince(str5);
                    tradeShippingMethodInputParams.setShipToCity(str6);
                    tradeShippingMethodInputParams.setShipToProvinceId(str7);
                    tradeShippingMethodInputParams.setShipToCityId(str8);
                    bundle.putSerializable("keyTradeShippingMethodInputParams", tradeShippingMethodInputParams);
                    bundle.putString("keyFromScene", "changeShippingMethodByOrderScene");
                    bundle.putString(LoginRefererHolder.EXT_PARAM, str9);
                    bundle.putBoolean("usingNewDXShipping", z3);
                    return bundle;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            productInfoExt = shippingOption.getProductInfoExt();
            if (productInfoExt != null) {
                str = productInfoExt.shipFromID;
            } else {
                str = null;
            }
            productInfoExt2 = shippingOption.getProductInfoExt();
            if (productInfoExt2 != null) {
                str2 = productInfoExt2.shipFromCountry;
            } else {
                str2 = null;
            }
            productInfoExt3 = shippingOption.getProductInfoExt();
            if (productInfoExt3 != null || (pOAmount = productInfoExt3.sellingAmount) == null) {
                amount = null;
            } else {
                Amount amount2 = new Amount();
                amount2.currency = pOAmount.getCurrency();
                try {
                    amount2.value = pOAmount.getValue();
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th4) {
                    obj = Result.constructor-impl(g.a(th4));
                }
                Result.box-impl(obj);
                amount = amount2;
            }
            String allProductIdAndCountStr2 = shippingOption.getAllProductIdAndCountStr();
            deliveryAddressInfoExt = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt != null) {
                z = deliveryAddressInfoExt.supportPickup;
            } else {
                z = false;
            }
            deliveryAddressInfoExt2 = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt2 != null) {
                z2 = deliveryAddressInfoExt2.supportPostOffice;
            } else {
                z2 = false;
            }
            deliveryAddressInfoExt3 = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt3 != null) {
                str3 = deliveryAddressInfoExt3.selectedServiceGroupName;
            } else {
                str3 = null;
            }
            selectedFreightService = shippingOption.getSelectedFreightService();
            if (selectedFreightService != null || (str10 = selectedFreightService.serviceName) == null) {
                str4 = InitSecurityBridge.BLANK_STRING;
            } else {
                str4 = str10;
            }
            deliveryAddressInfoExt4 = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt4 != null) {
                str5 = deliveryAddressInfoExt4.shipToProvince;
            } else {
                str5 = null;
            }
            deliveryAddressInfoExt5 = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt5 != null) {
                str6 = deliveryAddressInfoExt5.shipToCity;
            } else {
                str6 = null;
            }
            DeliveryAddressInfoExt deliveryAddressInfoExt9 = shippingOption.getDeliveryAddressInfoExt();
            String str15 = deliveryAddressInfoExt9 != null ? deliveryAddressInfoExt9.shipToCountry : null;
            deliveryAddressInfoExt6 = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt6 != null || (str7 = deliveryAddressInfoExt6.shipToProvinceId) == null) {
                str7 = InitSecurityBridge.BLANK_STRING;
            }
            deliveryAddressInfoExt7 = shippingOption.getDeliveryAddressInfoExt();
            if (deliveryAddressInfoExt7 != null || (str8 = deliveryAddressInfoExt7.shipToCityId) == null) {
                str8 = InitSecurityBridge.BLANK_STRING;
            }
            freightExt = shippingOption.getFreightExt();
            if (freightExt == null) {
                str9 = InitSecurityBridge.BLANK_STRING;
            } else {
                str9 = freightExt;
            }
            selectedFreightService2 = shippingOption.getSelectedFreightService();
            if (selectedFreightService2 != null) {
                z3 = selectedFreightService2.usingNewDxShipping;
            } else {
                z3 = false;
            }
            TradeShippingMethodInputParams tradeShippingMethodInputParams2 = new TradeShippingMethodInputParams(d.b(str12, InitSecurityBridge.BLANK_STRING), str13, str, str2, amount, str4, null, i2, i3, 5, false, InitSecurityBridge.BLANK_STRING, str15, z2, z, allProductIdAndCountStr2);
            tradeShippingMethodInputParams2.setSelectedServiceGroupName(str3);
            tradeShippingMethodInputParams2.setShipToProvince(str5);
            tradeShippingMethodInputParams2.setShipToCity(str6);
            tradeShippingMethodInputParams2.setShipToProvinceId(str7);
            tradeShippingMethodInputParams2.setShipToCityId(str8);
            bundle.putSerializable("keyTradeShippingMethodInputParams", tradeShippingMethodInputParams2);
            bundle.putString("keyFromScene", "changeShippingMethodByOrderScene");
            bundle.putString(LoginRefererHolder.EXT_PARAM, str9);
            bundle.putBoolean("usingNewDXShipping", z3);
        }
        return bundle;
    }

    @NotNull
    public final ShippingOption c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1633738977") ? (ShippingOption) iSurgeon.surgeon$dispatch("-1633738977", new Object[]{this}) : this.d;
    }

    public final Map<String, String> d1(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-948878500")) {
            return (Map) iSurgeon.surgeon$dispatch("-948878500", new Object[]{this, str});
        }
        try {
            JSONObject object = JSON.parseObject(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str2 : object.keySet()) {
                Object obj = object.get(str2);
                if (obj != null) {
                    kotlin.jvm.internal.i.e(str2, "key");
                    linkedHashMap.put(str2, obj.toString());
                }
            }
            return linkedHashMap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void e1() {
        WithUtParams.UtParams utParams;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1640253851")) {
            iSurgeon.surgeon$dispatch("-1640253851", new Object[]{this});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        if (fVarE == null) {
            fVarE = null;
        }
        if (fVarE == null || (utParams = this.d.utParams) == null || (str = utParams.clickName) == null) {
            return;
        }
        if (str.length() <= 0) {
            str = null;
        }
        if (str == null) {
            return;
        }
        HashMap<String, String> map = utParams.args;
        String str2 = map != null ? map.get("spm-cnt") : null;
        ke.i.E(fVarE.getPage(), str, str2 != null ? str2 : null, map);
    }

    public final void f1() {
        FreightInfo selectedFreightService;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1191417482")) {
            iSurgeon.surgeon$dispatch("1191417482", new Object[]{this});
            return;
        }
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        f fVar = fVarE != null ? fVarE : null;
        if (fVar == null || (selectedFreightService = this.d.getSelectedFreightService()) == null || (str = selectedFreightService.shippingUTParams) == null || w.E(str)) {
            return;
        }
        String str2 = selectedFreightService.shippingUTParams;
        kotlin.jvm.internal.i.c(str2);
        Map<String, String> mapD1 = d1(str2);
        if (mapD1 == null || mapD1.isEmpty()) {
            return;
        }
        ke.i.H(fVar.getPage(), "PlaceOrderShipping_clk_v2", "af", mapD1);
    }
}
