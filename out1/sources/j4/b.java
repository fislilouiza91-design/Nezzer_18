package j4;

import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends d<f0<AHERootView>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // j4.d
    public final List<i4.c> e(AHERenderOptions aHERenderOptions) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-697583231")) {
            return (List) iSurgeon.surgeon$dispatch("-697583231", new Object[]{this, aHERenderOptions});
        }
        ArrayList arrayList = new ArrayList();
        for (AHERuntimeContext aHERuntimeContext : this.f14193d) {
            arrayList.add(new v(aHERuntimeContext, aHERenderOptions, this.f14190a, aHERuntimeContext.v(), this.f14191b, d()));
        }
        return arrayList;
    }
}
