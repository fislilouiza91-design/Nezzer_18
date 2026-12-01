package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614154945")) {
            return iSurgeon.surgeon$dispatch("614154945", new Object[]{this, cVar, aHERuntimeContext});
        }
        ArrayList arrayList = this.f14998b;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            Object objB = ((g) this.f14998b.get(i10)).b(cVar, aHERuntimeContext);
            if (objB != null) {
                arrayList2.add(objB.toString());
            }
        }
        return arrayList2;
    }
}
