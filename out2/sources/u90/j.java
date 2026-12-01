package u90;

import android.content.Context;
import android.content.Intent;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements Nav.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final boolean a(Context context, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546264552")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1546264552", new Object[]{this, context, intent})).booleanValue();
        }
        if (context instanceof ke.f) {
            ke.i.r(intent, (ke.f) context);
        }
        return true;
    }
}
