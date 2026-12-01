package com.aliexpress.android.aeaicart.usecase;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.viewmodel.PageViewModel$adjustContentOffsetIfNeeded$scrolled$1;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean b;

    public final boolean b(@NotNull List list, @NotNull PageViewModel$adjustContentOffsetIfNeeded$scrolled$1 pageViewModel$adjustContentOffsetIfNeeded$scrolled$1) {
        com.aliexpress.android.aeaicart.viewmodel.a aVar;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Map<String, Object> mapI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247136173")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1247136173", new Object[]{this, list, pageViewModel$adjustContentOffsetIfNeeded$scrolled$1})).booleanValue();
        }
        kotlin.jvm.internal.i.f(list, "floorList");
        if (!this.b) {
            lu.b bVarA = a();
            Object obj = null;
            Object obj2 = (bVarA == null || (mapI = bVarA.i()) == null) ? null : mapI.get("highlightCartId");
            String str = obj2 instanceof String ? (String) obj2 : null;
            if (str != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1085759392")) {
                    aVar = (com.aliexpress.android.aeaicart.viewmodel.a) iSurgeon2.surgeon$dispatch("1085759392", new Object[]{this, list, str});
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (obj3 instanceof ProductAHEFloorViewModel) {
                            arrayList.add(obj3);
                        }
                    }
                    for (Object obj4 : arrayList) {
                        JSONObject fields = ((ProductAHEFloorViewModel) obj4).getData().getFields();
                        String string = (fields == null || (jSONObject2 = fields.getJSONObject("productBaseView")) == null) ? null : jSONObject2.getString("cartId");
                        String string2 = (fields == null || (jSONObject = fields.getJSONObject("itemView")) == null) ? null : jSONObject.getString("cartId");
                        if (kotlin.jvm.internal.i.a(string, str) || kotlin.jvm.internal.i.a(string2, str)) {
                            obj = obj4;
                            break;
                        }
                    }
                    aVar = (com.aliexpress.android.aeaicart.viewmodel.a) obj;
                }
                if (aVar != null) {
                    aVar.a1(true);
                    this.b = true;
                    pageViewModel$adjustContentOffsetIfNeeded$scrolled$1.invoke(aVar);
                    return true;
                }
            }
        }
        return false;
    }
}
