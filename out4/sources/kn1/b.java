package kn1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // kn1.a
    public final void a(@NonNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1628930747")) {
            iSurgeon.surgeon$dispatch("-1628930747", new Object[]{this, cVar});
        } else {
            d dVarC = cVar.c();
            Nav.d(cVar.a()).C(dVarC.b).z(dVarC.b().toString());
        }
    }
}
