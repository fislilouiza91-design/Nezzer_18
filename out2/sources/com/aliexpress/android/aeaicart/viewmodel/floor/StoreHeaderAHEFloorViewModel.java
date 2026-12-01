package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.usecase.StoreHeaderAHEFloorUseCase;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StoreHeaderAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public StoreHeaderAHEFloorViewModel$onPrepare$1 f;

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    @Nullable
    public final JSONObject X0(@Nullable Context context, @Nullable JSONObject jSONObject) {
        CartScene cartSceneL;
        JSONObject jSONObject2;
        HashMap<String, Object> mapA;
        JSONObject jSONObject3;
        boolean booleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821788600")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-821788600", new Object[]{this, context, jSONObject});
        }
        lu.b bVarU0 = U0();
        if (bVarU0 != null && (cartSceneL = bVarU0.l()) != null) {
            Map<String, Object> mapN = com.aliexpress.android.aeaicart.repo.repository.a.a.n(cartSceneL, "selectAll_" + getComponent().getType() + '_' + getComponent().getKey());
            String id = getComponent().getId();
            if (id == null) {
                id = InitSecurityBridge.BLANK_STRING;
            }
            if (mapN.isEmpty()) {
                JSONObject fields = getComponent().getFields();
                if (fields != null && (jSONObject2 = fields.getJSONObject("checkbox")) != null) {
                    booleanValue = jSONObject2.getBooleanValue("selected");
                }
            } else {
                Object obj = mapN.get("checked");
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else {
                    JSONObject fields2 = getComponent().getFields();
                    if (fields2 != null && (jSONObject3 = fields2.getJSONObject("checkbox")) != null) {
                        booleanValue = jSONObject3.getBooleanValue("selected");
                    }
                }
            }
            lu.b bVarU1 = U0();
            if (bVarU1 != null && (mapA = bVarU1.a()) != null) {
                mapA.put("shopCheckStatus_".concat(id), String.valueOf(booleanValue));
            }
            if (!mapN.isEmpty()) {
                Object objClone = jSONObject.clone();
                JSONObject jSONObject4 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
                if (jSONObject4 != null) {
                    Object obj2 = jSONObject4.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
                    JSONObject jSONObject5 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
                    Object objClone2 = jSONObject5 != null ? jSONObject5.clone() : null;
                    JSONObject jSONObject6 = objClone2 instanceof JSONObject ? (JSONObject) objClone2 : null;
                    if (jSONObject6 != null) {
                        jSONObject4.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject6);
                        Object obj3 = mapN.get("checked");
                        Boolean bool2 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
                        if (bool2 != null) {
                            Object obj4 = jSONObject6.get("checkbox");
                            JSONObject jSONObject7 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                            Object objClone3 = jSONObject7 != null ? jSONObject7.clone() : null;
                            JSONObject jSONObject8 = objClone3 instanceof JSONObject ? (JSONObject) objClone3 : null;
                            if (jSONObject8 != null) {
                                jSONObject8.put("selected", bool2);
                            }
                            if (jSONObject8 != null) {
                                jSONObject6.put("checkbox", jSONObject8);
                            }
                        }
                    }
                    return jSONObject4;
                }
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.StoreHeaderAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541137190")) {
            iSurgeon.surgeon$dispatch("541137190", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        final StoreHeaderAHEFloorUseCase storeHeaderAHEFloorUseCase = new StoreHeaderAHEFloorUseCase(getComponent(), bVarU0);
        this.f = new q<String, JSONObject, Context, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.StoreHeaderAHEFloorViewModel$onPrepare$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, (JSONObject) obj2, (Context) obj3);
                return l.a;
            }

            public final void invoke(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1184463179")) {
                    iSurgeon2.surgeon$dispatch("-1184463179", new Object[]{this, str, jSONObject, context});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "action");
                ke.f fVarV0 = this.this$0.V0();
                if (fVarV0 == null) {
                    fVarV0 = null;
                }
                storeHeaderAHEFloorUseCase.b(str, jSONObject, context, fVarV0);
            }
        };
    }

    @Nullable
    public final q<String, JSONObject, Context, l> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-17344673") ? (q) iSurgeon.surgeon$dispatch("-17344673", new Object[]{this}) : this.f;
    }
}
