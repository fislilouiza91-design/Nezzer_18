package j4;

import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.w;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends d<Void> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // j4.d
    public final List<i4.c> e(AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811362205")) {
            return (List) iSurgeon.surgeon$dispatch("-811362205", new Object[]{this, aHERenderOptions});
        }
        ArrayList arrayList = new ArrayList();
        for (AHERuntimeContext aHERuntimeContext : this.f14193d) {
            arrayList.add(new w(aHERuntimeContext, aHERenderOptions, this.f14190a, aHERuntimeContext.v(), this.f14191b, d()));
        }
        return arrayList;
    }
}
