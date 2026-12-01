package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.InvalidProductAHEFloorUseCase;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class InvalidProductAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public InvalidProductAHEFloorViewModel$onPrepare$1 f;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.InvalidProductAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1161812796")) {
            iSurgeon.surgeon$dispatch("1161812796", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        final InvalidProductAHEFloorUseCase invalidProductAHEFloorUseCase = new InvalidProductAHEFloorUseCase(getComponent(), bVarU0);
        this.f = new q<String, JSONObject, Context, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.InvalidProductAHEFloorViewModel$onPrepare$1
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
                if (InstrumentAPI.support(iSurgeon2, "1602272863")) {
                    iSurgeon2.surgeon$dispatch("1602272863", new Object[]{this, str, jSONObject, context});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "action");
                ke.f fVarV0 = this.this$0.V0();
                if (fVarV0 == null) {
                    fVarV0 = null;
                }
                invalidProductAHEFloorUseCase.c(str, jSONObject, context, fVarV0);
            }
        };
    }

    @Nullable
    public final q<String, JSONObject, Context, l> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-609663371") ? (q) iSurgeon.surgeon$dispatch("-609663371", new Object[]{this}) : this.f;
    }
}
