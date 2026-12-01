package com.aliexpress.android.placeorder.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.collectorder.CollectOrderData;
import com.aliexpress.android.placeorder.types.collectorder.CollectOrderItem;
import com.aliexpress.android.placeorder.usecase.floors.CollectOrderUseCase;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CollectOrderData d;

    @Nullable
    public CollectOrderUseCase e;

    @NotNull
    public final ArrayList f;

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull CollectOrderData collectOrderData) {
        super(iGalaxyComponent);
        this.d = collectOrderData;
        this.f = new ArrayList();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        Object obj;
        int iIntValue;
        int length;
        int length2;
        d80.h hVarA;
        Map<String, Object> mapA;
        d80.h hVarA2;
        Map<String, Object> mapA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "531121856")) {
            iSurgeon.surgeon$dispatch("531121856", new Object[]{this, gVar});
            return;
        }
        super.W0(gVar);
        this.e = new CollectOrderUseCase(getData(), gVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "790791642");
        ArrayList arrayList = this.f;
        Integer num = null;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("790791642", new Object[]{this});
        } else {
            arrayList.clear();
            CollectOrderData collectOrderData = this.d;
            JSONArray fusionItemsArray = collectOrderData.getFusionItemsArray();
            if (fusionItemsArray != null) {
                int iMin = Math.min(collectOrderData.getDisplayItemCount(), fusionItemsArray.size());
                for (int i = 0; i < iMin; i++) {
                    JSONObject jSONObject = fusionItemsArray.getJSONObject(i);
                    if (jSONObject != null) {
                        try {
                            obj = Result.constructor-impl((CollectOrderItem) JSON.toJavaObject(jSONObject, CollectOrderItem.class));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        CollectOrderItem collectOrderItem = (CollectOrderItem) obj;
                        if (collectOrderItem != null) {
                            arrayList.add(collectOrderItem);
                        }
                    }
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "2009603482")) {
            iSurgeon3.surgeon$dispatch("2009603482", new Object[]{this});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "69675130")) {
                iIntValue = ((Integer) iSurgeon4.surgeon$dispatch("69675130", new Object[]{this})).intValue();
            } else {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    List<CollectOrderItem.PriceView> list = ((CollectOrderItem) it.next()).priceViews;
                    if (list != null && list.size() >= 2) {
                        String str = list.get(0).formattedAmount;
                        if (str == null) {
                            str = InitSecurityBridge.BLANK_STRING;
                        }
                        String str2 = list.get(1).formattedAmount;
                        if (str2 == null) {
                            str2 = InitSecurityBridge.BLANK_STRING;
                        }
                        length = str2.length() + str.length();
                    } else {
                        length = 0;
                    }
                    Integer numValueOf = Integer.valueOf(length);
                    loop0: while (true) {
                        num = numValueOf;
                        do {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            List<CollectOrderItem.PriceView> list2 = ((CollectOrderItem) it.next()).priceViews;
                            if (list2 != null && list2.size() >= 2) {
                                String str3 = list2.get(0).formattedAmount;
                                if (str3 == null) {
                                    str3 = InitSecurityBridge.BLANK_STRING;
                                }
                                String str4 = list2.get(1).formattedAmount;
                                if (str4 == null) {
                                    str4 = InitSecurityBridge.BLANK_STRING;
                                }
                                length2 = str4.length() + str3.length();
                            } else {
                                length2 = 0;
                            }
                            numValueOf = Integer.valueOf(length2);
                        } while (num.compareTo(numValueOf) >= 0);
                    }
                }
                iIntValue = num != null ? num.intValue() : 0;
            }
            int i2 = iIntValue <= 12 ? 1 : 2;
            g gVarT0 = T0();
            if (gVarT0 != null && (hVarA = gVarT0.a()) != null && (mapA = hVarA.A()) != null) {
                mapA.put("collectOrderPriceLines", Integer.valueOf(i2));
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-636264976")) {
            iSurgeon5.surgeon$dispatch("-636264976", new Object[]{this});
            return;
        }
        int size = arrayList.size();
        g gVarT1 = T0();
        if (gVarT1 == null || (hVarA2 = gVarT1.a()) == null || (mapA2 = hVarA2.A()) == null) {
            return;
        }
        mapA2.put("collectOrderItemSize", Integer.valueOf(size));
    }

    public final void a1(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        CollectOrderUseCase collectOrderUseCase;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412544400")) {
            iSurgeon.surgeon$dispatch("-412544400", new Object[]{this, jSONObject, jSONObject2});
        } else {
            if (jSONObject == null || (collectOrderUseCase = this.e) == null) {
                return;
            }
            collectOrderUseCase.a(jSONObject, jSONObject2);
        }
    }

    @Nullable
    public final String b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2037599024") ? (String) iSurgeon.surgeon$dispatch("-2037599024", new Object[]{this}) : this.d.backgroundImage;
    }

    @NotNull
    public final CollectOrderData c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2053856282") ? (CollectOrderData) iSurgeon.surgeon$dispatch("-2053856282", new Object[]{this}) : this.d;
    }

    @Nullable
    public final String d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-520159799") ? (String) iSurgeon.surgeon$dispatch("-520159799", new Object[]{this}) : this.d.getDisplayTitle();
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1553483275") ? (String) iSurgeon.surgeon$dispatch("1553483275", new Object[]{this}) : this.d.subTitle;
    }

    public final void f1(@Nullable JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574254188")) {
            iSurgeon.surgeon$dispatch("-1574254188", new Object[]{this, jSONArray});
            return;
        }
        CollectOrderUseCase collectOrderUseCase = this.e;
        if (collectOrderUseCase != null) {
            collectOrderUseCase.d(jSONArray);
        }
    }
}
