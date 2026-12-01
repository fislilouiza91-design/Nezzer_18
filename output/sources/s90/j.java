package s90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements com.alibaba.droid.ripper.d.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.droid.ripper.d.a
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76482104")) {
            iSurgeon.surgeon$dispatch("-76482104", new Object[]{this, str});
            return;
        }
        try {
            com.aliexpress.service.utils.l.e("RipperService", str.concat(" is null"), new Object[0]);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
