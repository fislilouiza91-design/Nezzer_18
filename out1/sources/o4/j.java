package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929578041")) {
            return iSurgeon.surgeon$dispatch("-929578041", new Object[]{this, cVar, aHERuntimeContext});
        }
        ArrayList arrayList = this.f14998b;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        try {
            Object objB = ((g) this.f14998b.get(0)).b(cVar, aHERuntimeContext);
            if (!(objB instanceof JSONArray)) {
                return null;
            }
            JSONArray jSONArray = (JSONArray) objB;
            int size = this.f14998b.size();
            for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                aHERuntimeContext.x0(i10, jSONArray.get(i10));
                for (int i11 = 1; i11 < size; i11++) {
                    ((g) this.f14998b.get(i11)).b(cVar, aHERuntimeContext);
                }
            }
            return null;
        } catch (Throwable th2) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_ASYNC", 100007);
            hVar.f5155b = aHERuntimeContext.k();
            if (cVar != null) {
                aVar.f5163e = "eventId: " + cVar.b() + " isPrepareBind: " + cVar.c() + "  type：ForEach   stack： " + n4.a.a(th2);
            }
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
            return null;
        }
    }
}
