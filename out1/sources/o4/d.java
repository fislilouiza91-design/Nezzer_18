package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.parser.AHEIFStatement;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-377768882")) {
            return iSurgeon.surgeon$dispatch("-377768882", new Object[]{this, cVar, aHERuntimeContext});
        }
        ArrayList arrayList = this.f14998b;
        if (arrayList == null || arrayList.isEmpty()) {
            return Boolean.FALSE;
        }
        Object objB = null;
        for (int i10 = 0; i10 < this.f14998b.size(); i10++) {
            try {
                objB = ((g) this.f14998b.get(i10)).b(cVar, aHERuntimeContext);
            } catch (Throwable th2) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_ASYNC", 100008);
                hVar.f5155b = aHERuntimeContext.k();
                if (cVar != null) {
                    aVar.f5163e = "eventId: " + cVar.b() + " isPrepareBind: " + cVar.c() + "  type：ForEach   stack： " + n4.a.a(th2);
                }
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
                return new AHEIFStatement.a(true, null);
            }
        }
        return new AHEIFStatement.a(true, objB);
    }
}
