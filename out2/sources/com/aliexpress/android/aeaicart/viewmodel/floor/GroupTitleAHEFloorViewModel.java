package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.android.aeaicart.usecase.GroupTitleAHEFloorUseCase;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.i0;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class GroupTitleAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public dt.d f;
    public boolean g;

    @Nullable
    public GroupTitleAHEFloorViewModel$onPrepare$1 h;

    /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    @Nullable
    public final JSONObject X0(@Nullable Context context, @Nullable JSONObject jSONObject) {
        String str;
        JSONObject jSONObject2;
        boolean booleanValue;
        boolean zBooleanValue;
        HashMap<String, Object> mapA;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153804499")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("153804499", new Object[]{this, context, jSONObject});
        }
        lu.b bVarU0 = U0();
        CartScene cartSceneL = bVarU0 != null ? bVarU0.l() : null;
        if (cartSceneL != null) {
            str = "selectAll_" + getComponent().getType() + '_' + getComponent().getKey();
        } else {
            str = null;
        }
        Map<String, Object> mapE = (cartSceneL == null || str == null) ? i0.e() : com.aliexpress.android.aeaicart.repo.repository.a.a.n(cartSceneL, str);
        JSONObject fields = getComponent().getFields();
        String string = fields != null ? fields.getString("id") : null;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        if (mapE.isEmpty()) {
            JSONObject fields2 = getComponent().getFields();
            if (fields2 == null || (jSONObject2 = fields2.getJSONObject("checkbox")) == null) {
                booleanValue = false;
            } else {
                booleanValue = jSONObject2.getBooleanValue("selected");
            }
        } else {
            Object obj = mapE.get("checked");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                booleanValue = bool.booleanValue();
            } else {
                JSONObject fields3 = getComponent().getFields();
                if (fields3 == null || (jSONObject3 = fields3.getJSONObject("checkbox")) == null) {
                    booleanValue = false;
                } else {
                    booleanValue = jSONObject3.getBooleanValue("selected");
                }
            }
        }
        lu.b bVarU1 = U0();
        if (bVarU1 != null && (mapA = bVarU1.a()) != null) {
            mapA.put("groupCheckStatus_".concat(string), String.valueOf(booleanValue));
        }
        Object objClone = jSONObject.clone();
        JSONObject jSONObject4 = objClone instanceof JSONObject ? (JSONObject) objClone : null;
        if (jSONObject4 == null) {
            return jSONObject;
        }
        Object obj2 = jSONObject4.get(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS);
        JSONObject jSONObject5 = obj2 instanceof JSONObject ? (JSONObject) obj2 : null;
        Object objClone2 = jSONObject5 != null ? jSONObject5.clone() : null;
        JSONObject jSONObject6 = objClone2 instanceof JSONObject ? (JSONObject) objClone2 : null;
        if (jSONObject6 == null) {
            return jSONObject4;
        }
        jSONObject4.put(AHEHarnessHomeExpandCouponEventHandler.FIELD_FIELDS, jSONObject6);
        if (!mapE.isEmpty()) {
            Object obj3 = mapE.get("checked");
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
        if (context != null) {
            jSONObject4.put("progressWidth", Integer.valueOf(o6.d.k(context) - o6.d.b(70.0f, context)));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-984311478")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-984311478", new Object[]{this})).booleanValue();
        } else {
            zBooleanValue = this.g;
            this.g = false;
        }
        jSONObject4.put("needAnimation", Boolean.valueOf(zBooleanValue));
        jSONObject4.put("enableDarkMode", Boolean.TRUE);
        return jSONObject4;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1711103237")) {
            iSurgeon.surgeon$dispatch("-1711103237", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        final GroupTitleAHEFloorUseCase groupTitleAHEFloorUseCase = new GroupTitleAHEFloorUseCase(getComponent(), bVarU0);
        this.h = new q<String, JSONObject, Context, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel$onPrepare$1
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
                if (InstrumentAPI.support(iSurgeon2, "1444482048")) {
                    iSurgeon2.surgeon$dispatch("1444482048", new Object[]{this, str, jSONObject, context});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "action");
                ke.f fVarV0 = this.this$0.V0();
                if (fVarV0 == null) {
                    fVarV0 = null;
                }
                groupTitleAHEFloorUseCase.b(str, jSONObject, context, fVarV0);
            }
        };
    }

    @Nullable
    public final q<String, JSONObject, Context, l> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1760863564") ? (q) iSurgeon.surgeon$dispatch("-1760863564", new Object[]{this}) : this.h;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public final dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1640337506") ? (dt.d) iSurgeon.surgeon$dispatch("1640337506", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "660587052")) {
            iSurgeon.surgeon$dispatch("660587052", new Object[]{this, dVar});
        } else {
            this.f = dVar;
        }
    }
}
