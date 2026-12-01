package com.aliexpress.android.aeaicart.viewmodel.floor;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.EmptyCartAHEFloorUseCase$navigator$1;
import com.aliexpress.android.aeaicart.usecase.p;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class EmptyCartAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public EmptyCartAHEFloorViewModel$onPrepare$1 f;

    /* JADX WARN: Type inference failed for: r1v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.EmptyCartAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1179658745")) {
            iSurgeon.surgeon$dispatch("-1179658745", new Object[]{this});
            return;
        }
        final p pVar = new p();
        pVar.a = EmptyCartAHEFloorUseCase$navigator$1.INSTANCE;
        this.f = new q<String, JSONObject, Context, l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.EmptyCartAHEFloorViewModel$onPrepare$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((String) obj, (JSONObject) obj2, (Context) obj3);
                return l.a;
            }

            public final void invoke(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable Context context) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "6346868")) {
                    iSurgeon2.surgeon$dispatch("6346868", new Object[]{this, str, jSONObject, context});
                    return;
                }
                kotlin.jvm.internal.i.f(str, "<anonymous parameter 0>");
                if (context != null) {
                    pVar.a(context, jSONObject);
                }
            }
        };
    }

    @Nullable
    public final q<String, JSONObject, Context, l> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2134439872") ? (q) iSurgeon.surgeon$dispatch("2134439872", new Object[]{this}) : this.f;
    }
}
