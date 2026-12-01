package com.aliexpress.android.moduleaisku.util;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.legacy.detail.data.kerneldata.GalaxyAmount;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxySKUPrice;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUInfo;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.dto.GalaxySkuPath;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final x a = new x();

    @NotNull
    public final GalaxySKUInfo a(@NotNull GalaxySKUPrice galaxySKUPrice, @Nullable List list, @Nullable List list2, boolean z, @Nullable JSONObject jSONObject) {
        GalaxySkuPath galaxySkuPath;
        int i;
        boolean z2;
        Object next;
        int i2 = 6;
        boolean z3 = true;
        int i3 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195823834")) {
            return (GalaxySKUInfo) iSurgeon.surgeon$dispatch("-1195823834", new Object[]{this, galaxySKUPrice, list, list2, Boolean.valueOf(z), jSONObject, null});
        }
        kotlin.jvm.internal.i.f(galaxySKUPrice, "dto");
        ISurgeon iSurgeon2 = $surgeonFlag;
        GalaxyAmount galaxyAmount = InstrumentAPI.support(iSurgeon2, "1292778876") ? (GalaxyAmount) iSurgeon2.surgeon$dispatch("1292778876", new Object[]{this, galaxySKUPrice}) : galaxySKUPrice.skuAmount;
        List<GalaxySKUProperty> listB = b(list, z, jSONObject);
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            galaxySkuPath = null;
            while (it.hasNext()) {
                GalaxySkuPath galaxySkuPath2 = (GalaxySkuPath) it.next();
                Iterator it2 = it;
                if (galaxySKUPrice.skuId == galaxySkuPath2.skuId) {
                    galaxySkuPath = galaxySkuPath2;
                }
                it = it2;
            }
        } else {
            galaxySkuPath = null;
        }
        if (galaxySkuPath != null) {
            for (GalaxySKUProperty galaxySKUProperty : listB) {
                String str = galaxySkuPath.path;
                if (str != null) {
                    for (String str2 : kotlin.text.w.M(str, new String[]{";"}, 0, i2)) {
                        String str3 = (String) kotlin.collections.y.J(0, kotlin.text.w.M(str2, new String[]{":"}, 0, i2));
                        String str4 = (String) kotlin.collections.y.J(1, kotlin.text.w.M(str2, new String[]{":"}, 0, i2));
                        if (kotlin.jvm.internal.i.a(galaxySKUProperty.getSkuPropertyId(), str3)) {
                            Iterator<T> it3 = galaxySKUProperty.getPropValues().iterator();
                            do {
                                if (!it3.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it3.next();
                            } while (!kotlin.jvm.internal.i.a(((GalaxySKUPropertyValue) next).getPropertyValueId(), str4));
                            GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) next;
                            if (galaxySKUPropertyValue != null) {
                                arrayList.add(galaxySKUPropertyValue);
                            }
                            if (str4 != null) {
                                linkedHashSet.add(str4);
                            }
                            if (str4 != null) {
                                arrayList2.add(str4);
                            }
                        }
                        i2 = 6;
                    }
                }
                i2 = 6;
            }
        }
        String strN = z.a.x1() ? kotlin.collections.y.N(arrayList2, ",", (String) null, (String) null, (kv1.l) null, 62) : kotlin.collections.y.N(linkedHashSet, ",", (String) null, (String) null, (kv1.l) null, 62);
        if (list2 != null) {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                GalaxySkuPath galaxySkuPath3 = (GalaxySkuPath) it4.next();
                if (galaxySKUPrice.skuId == galaxySkuPath3.skuId) {
                    boolean z4 = galaxySkuPath3.salable;
                    i3 = galaxySkuPath3.skuStock;
                    z3 = z4;
                }
            }
            z2 = z3;
            i = i3;
        } else {
            i = 0;
            z2 = true;
        }
        String str5 = galaxySKUPrice.skuAttr;
        long j = galaxySKUPrice.skuId;
        GalaxyAmount galaxyAmount2 = galaxySKUPrice.skuAmount;
        return new GalaxySKUInfo(j, str5, galaxyAmount, galaxySKUPrice.skuBulkAmount, galaxySKUPrice.bigSaleSkuPriceAmount, galaxyAmount2, galaxyAmount2, i, strN, galaxySKUPrice.stockExtraInfo, arrayList, galaxySKUPrice.freightExt, linkedHashSet, z2, galaxySKUPrice.hideOriPrice, galaxySKUPrice.skuDailyAmount, galaxySKUPrice.skuDailyAmountLocal, galaxySKUPrice.salePriceColor, galaxySKUPrice.skuExtraTips, galaxySKUPrice.limitBuyInfo);
    }

    @NotNull
    public final List b(@Nullable List list, boolean z, @Nullable JSONObject jSONObject) {
        ArrayList arrayList;
        GalaxySKUProperty galaxySKUProperty;
        JSONObject jSONObject2;
        char c = 4;
        char c2 = 3;
        char c3 = 2;
        char c4 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701681821")) {
            return (List) iSurgeon.surgeon$dispatch("1701681821", new Object[]{this, list, Boolean.valueOf(z), jSONObject, null});
        }
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GalaxyProductDetail.GalaxySkuProperty galaxySkuProperty = (GalaxyProductDetail.GalaxySkuProperty) it.next();
                x xVar = a;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-331011732")) {
                    Boolean boolValueOf = Boolean.valueOf(z);
                    Object[] objArr = new Object[5];
                    objArr[0] = xVar;
                    objArr[c4] = galaxySkuProperty;
                    objArr[c3] = boolValueOf;
                    objArr[c2] = jSONObject;
                    objArr[c] = null;
                    galaxySKUProperty = (GalaxySKUProperty) iSurgeon2.surgeon$dispatch("-331011732", objArr);
                } else {
                    ArrayList<GalaxyProductDetail.GalaxySkuPropertyValue> arrayList3 = galaxySkuProperty.skuPropertyValues;
                    if (arrayList3 != null) {
                        arrayList = new ArrayList(kotlin.collections.s.m(arrayList3));
                        Iterator<T> it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(xVar.c((GalaxyProductDetail.GalaxySkuPropertyValue) it2.next(), String.valueOf(galaxySkuProperty.skuPropertyId), galaxySkuProperty.showTypeColor, (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("i18n")) == null) ? null : jSONObject2.getString("sku_hot_image")));
                        }
                    } else {
                        arrayList = EmptyList.INSTANCE;
                    }
                    galaxySKUProperty = new GalaxySKUProperty(String.valueOf(galaxySkuProperty.skuPropertyId), galaxySkuProperty.skuPropertyName, arrayList, galaxySkuProperty.sizeInfo, galaxySkuProperty.showTypeColor, galaxySkuProperty.hasSkuImage, galaxySkuProperty.defaultCountry, galaxySkuProperty.countryList, galaxySkuProperty.skuSizePanelButtonText, galaxySkuProperty.skuSizePanelTitle, galaxySkuProperty.propertySizeChartInfoTitle, false, 2048, null);
                    if (z && kotlin.jvm.internal.i.a(galaxySKUProperty.getSkuPropertyId(), "200007763")) {
                        galaxySKUProperty.setNeedToDisplay(false);
                    }
                }
                arrayList2.add(galaxySKUProperty);
                c = 4;
                c2 = 3;
                c3 = 2;
                c4 = 1;
            }
        }
        return arrayList2;
    }

    @NotNull
    public final GalaxySKUPropertyValue c(@NotNull GalaxyProductDetail.GalaxySkuPropertyValue galaxySkuPropertyValue, @NotNull String str, boolean z, @Nullable String str2) {
        String str3;
        Integer num = null;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "131383819")) {
            return (GalaxySKUPropertyValue) iSurgeon.surgeon$dispatch("131383819", new Object[]{this, galaxySkuPropertyValue, str, Boolean.valueOf(z), str2, null});
        }
        kotlin.jvm.internal.i.f(galaxySkuPropertyValue, "dto");
        kotlin.jvm.internal.i.f(str, "parentId");
        if (z) {
            String str4 = galaxySkuPropertyValue.skuColor;
            if (kotlin.jvm.internal.i.a(str4, "mutil")) {
                num = 2131233868;
            } else if (kotlin.jvm.internal.i.a(str4, "clear")) {
                num = 2131233867;
            }
        }
        Integer num2 = num;
        String str5 = galaxySkuPropertyValue.definitionName;
        if (str5 == null || !(!kotlin.text.w.E(str5))) {
            str3 = galaxySkuPropertyValue.name;
            if (str3 == null) {
                str3 = InitSecurityBridge.BLANK_STRING;
            }
        } else {
            str3 = galaxySkuPropertyValue.definitionName;
            kotlin.jvm.internal.i.c(str3);
        }
        String str6 = str3;
        String strValueOf = String.valueOf(galaxySkuPropertyValue.propertyValueId);
        String str7 = galaxySkuPropertyValue.imagePath;
        EmptyList emptyList = galaxySkuPropertyValue.images;
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        return new GalaxySKUPropertyValue(str7, emptyList, str7, str, strValueOf, str6, galaxySkuPropertyValue.skuColor, galaxySkuPropertyValue.skuPropertyTips, z, galaxySkuPropertyValue.skuPropertySendGoodsCountryCode, galaxySkuPropertyValue.propertySizeChartInfo, num2, galaxySkuPropertyValue.showHot, str2, galaxySkuPropertyValue.topSalesCornerIcon, null, null, null, 229376, null);
    }
}
