package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.InvalidHeaderAHEFloorUseCase;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class InvalidHeaderAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public dt.d f;

    @Nullable
    public InvalidHeaderAHEFloorViewModel$onPrepare$1 g;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.InvalidHeaderAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041016272")) {
            iSurgeon.surgeon$dispatch("1041016272", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        final InvalidHeaderAHEFloorUseCase invalidHeaderAHEFloorUseCase = new InvalidHeaderAHEFloorUseCase(getComponent(), bVarU0);
        this.g = new q<String, JSONObject, Context, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.InvalidHeaderAHEFloorViewModel$onPrepare$1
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
                if (InstrumentAPI.support(iSurgeon2, "-33507253")) {
                    iSurgeon2.surgeon$dispatch("-33507253", new Object[]{this, str, jSONObject, context});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "action");
                ke.f fVarV0 = this.this$0.V0();
                if (fVarV0 == null) {
                    fVarV0 = null;
                }
                invalidHeaderAHEFloorUseCase.c(str, jSONObject, context, fVarV0);
            }
        };
    }

    @Nullable
    public final q<String, JSONObject, Context, l> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "677336841") ? (q) iSurgeon.surgeon$dispatch("677336841", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel, dt.a
    @Nullable
    public final dt.d getStickyInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "995622125") ? (dt.d) iSurgeon.surgeon$dispatch("995622125", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.android.aeaicart.viewmodel.a, com.aliexpress.anc.core.container.vm.n, com.aliexpress.anc.core.container.pojo.IAncItemModel
    public final void setStickyInfo(@Nullable dt.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145720575")) {
            iSurgeon.surgeon$dispatch("-2145720575", new Object[]{this, dVar});
        } else {
            this.f = dVar;
        }
    }
}
