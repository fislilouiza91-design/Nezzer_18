package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.usecase.q;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FilterAHEFloorViewModel extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public FilterAHEFloorViewModel$onPrepare$1 f;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aeaicart.viewmodel.floor.FilterAHEFloorViewModel$onPrepare$1] */
    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952705348")) {
            iSurgeon.surgeon$dispatch("-952705348", new Object[]{this});
            return;
        }
        lu.b bVarU0 = U0();
        if (bVarU0 == null) {
            return;
        }
        final q qVar = new q(bVarU0);
        this.f = new l<String, kotlin.l>() { // from class: com.aliexpress.android.aeaicart.viewmodel.floor.FilterAHEFloorViewModel$onPrepare$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "356762311")) {
                    iSurgeon2.surgeon$dispatch("356762311", new Object[]{this, str});
                } else {
                    qVar.b(str);
                }
            }
        };
    }

    @Nullable
    public final l<String, kotlin.l> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1182496329") ? (l) iSurgeon.surgeon$dispatch("-1182496329", new Object[]{this}) : this.f;
    }
}
