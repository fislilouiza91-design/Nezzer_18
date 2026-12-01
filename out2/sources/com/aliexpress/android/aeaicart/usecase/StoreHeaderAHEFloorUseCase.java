package com.aliexpress.android.aeaicart.usecase;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StoreHeaderAHEFloorUseCase extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final IGalaxyComponent b;

    @NotNull
    public final StoreHeaderAHEFloorUseCase$navigator$1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreHeaderAHEFloorUseCase(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull lu.b bVar) {
        super(bVar);
        kotlin.jvm.internal.i.f(iGalaxyComponent, "component");
        this.b = iGalaxyComponent;
        this.c = StoreHeaderAHEFloorUseCase$navigator$1.INSTANCE;
    }

    public final void b(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context, @Nullable ke.f fVar) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "230672851")) {
            iSurgeon.surgeon$dispatch("230672851", new Object[]{this, str, jSONObject, context, fVar});
            return;
        }
        int iHashCode = str.hashCode();
        StoreHeaderAHEFloorUseCase$navigator$1 storeHeaderAHEFloorUseCase$navigator$1 = this.c;
        IGalaxyComponent iGalaxyComponent = this.b;
        if (iHashCode == -39386344) {
            if (str.equals("jumpToStore")) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1349524351")) {
                    iSurgeon2.surgeon$dispatch("1349524351", new Object[]{this, context, fVar});
                    return;
                }
                if (context == null) {
                    return;
                }
                JSONObject fields = iGalaxyComponent.getFields();
                string = fields != null ? fields.getString(DialogData.ActionBtn.ACTION_URL) : null;
                if (string == null || string.length() == 0) {
                    return;
                }
                wu.d.j(wu.d.a, fVar, "Click_store", new LinkedHashMap(), null, 24);
                storeHeaderAHEFloorUseCase$navigator$1.invoke(context, string);
                return;
            }
            return;
        }
        if (iHashCode == 92660288) {
            if (str.equals("addon")) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1102795871")) {
                    iSurgeon3.surgeon$dispatch("1102795871", new Object[]{this, jSONObject, context, fVar});
                    return;
                }
                if (context == null) {
                    return;
                }
                string = jSONObject != null ? jSONObject.getString("actionUrl") : null;
                if (string == null || string.length() == 0) {
                    return;
                }
                wu.d.j(wu.d.a, fVar, "Click_store_gather_items", new LinkedHashMap(), null, 24);
                storeHeaderAHEFloorUseCase$navigator$1.invoke(context, string);
                return;
            }
            return;
        }
        if (iHashCode == 204378437 && str.equals("selectStore")) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-548706678")) {
                iSurgeon4.surgeon$dispatch("-548706678", new Object[]{this, jSONObject, fVar});
                return;
            }
            lu.b bVarA = a();
            if (bVarA == null) {
                return;
            }
            Boolean bool = jSONObject != null ? jSONObject.getBoolean("isSelected") : null;
            if (bool == null) {
                return;
            }
            boolean zBooleanValue = bool.booleanValue();
            iGalaxyComponent.record();
            iGalaxyComponent.writeFields("operationType", "CHECKBOX");
            JSONObject fields2 = iGalaxyComponent.getFields();
            JSONObject jSONObject2 = fields2 != null ? fields2.getJSONObject("checkbox") : null;
            if (jSONObject2 != null) {
                jSONObject2.put("selected", bool);
            }
            iGalaxyComponent.writeFields("checkbox", jSONObject2);
            bVarA.c().a("async", i0.k(new Pair[]{new Pair("action", "select_store"), new Pair("asyncObject", iGalaxyComponent), new Pair("asyncParam", i0.k(new Pair[]{new Pair("checkbox", jSONObject2), new Pair("operationType", "CHECKBOX")}))}));
            EventCenter eventCenterB = EventCenter.b();
            EventType eventTypeBuild = EventType.build("AHE_PRODUCT_REFRESH_EVENT", 10000001);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("storeHeader", Boolean.TRUE);
            kotlin.l lVar = kotlin.l.a;
            eventCenterB.d(EventBean.build(eventTypeBuild, jSONObject3));
            bVarA.c().a("refresh_summary", null);
            Pair pair = new Pair("select_type", String.valueOf(zBooleanValue));
            JSONObject fields3 = iGalaxyComponent.getFields();
            wu.d.j(wu.d.a, fVar, "Select_store", i0.k(new Pair[]{pair, new Pair("group_type", fields3 != null ? fields3.getString("ceilingTag") : null)}), null, 24);
        }
    }
}
