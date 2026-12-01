package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "3721549")) {
            return iSurgeon.surgeon$dispatch("3721549", new Object[]{this, cVar, aHERuntimeContext});
        }
        ArrayList arrayList = this.f14998b;
        if (arrayList != null && !arrayList.isEmpty() && aHERuntimeContext != null) {
            try {
                Object objB = ((g) this.f14998b.get(0)).b(cVar, aHERuntimeContext);
                if (objB instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objB;
                    int size = this.f14998b.size();
                    JSONArray jSONArray2 = new JSONArray();
                    for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                        Object obj = jSONArray.get(i10);
                        aHERuntimeContext.x0(i10, obj);
                        for (int i11 = 1; i11 < size; i11++) {
                            if (i11 == size - 1) {
                                g gVar = (g) this.f14998b.get(i11);
                                ISurgeon iSurgeon2 = $surgeonFlag;
                                if (!(InstrumentAPI.support(iSurgeon2, "-406196484") ? ((Boolean) iSurgeon2.surgeon$dispatch("-406196484", new Object[]{this, gVar, cVar, aHERuntimeContext})).booleanValue() : o.d(gVar.b(cVar, aHERuntimeContext)))) {
                                    break;
                                }
                                jSONArray2.add(obj);
                                break;
                            }
                            ((g) this.f14998b.get(i11)).b(cVar, aHERuntimeContext);
                        }
                    }
                    return jSONArray2;
                }
            } catch (Throwable th2) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_ASYNC", 100007);
                hVar.f5155b = aHERuntimeContext.k();
                if (cVar != null) {
                    aVar.f5163e = "eventId: " + cVar.b() + " isPrepareBind: " + cVar.c() + "  type：Filter   stack： " + n4.a.a(th2);
                }
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
        }
        return null;
    }
}
