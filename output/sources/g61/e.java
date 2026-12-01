package g61;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e implements za0.f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // za0.f
    public final int B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1363078706") ? ((Integer) iSurgeon.surgeon$dispatch("1363078706", new Object[]{this})).intValue() : wa0.b.b();
    }

    @Override // za0.f
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1542045151")) {
            return (String) iSurgeon.surgeon$dispatch("1542045151", new Object[]{this});
        }
        String strC = wa0.b.c();
        kotlin.jvm.internal.i.e(strC, "getVersionName(...)");
        return strC;
    }

    @Override // za0.c
    public final /* synthetic */ Context getApplication() {
        throw null;
    }
}
