package com.aliexpress.android.aehome.modules.floorList.ui;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import nt.c;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements ac0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ItemAHEDelegate a;

    public a(ItemAHEDelegate itemAHEDelegate) {
        this.a = itemAHEDelegate;
    }

    @Override // ac0.a
    public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
        ac0.a aVarO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1991938575")) {
            iSurgeon.surgeon$dispatch("1991938575", new Object[]{this, aHESnapshotModel});
            return;
        }
        c cVar = this.a.d;
        if (cVar == null || (aVarO = cVar.o()) == null) {
            return;
        }
        aVarO.a(aHESnapshotModel);
    }
}
