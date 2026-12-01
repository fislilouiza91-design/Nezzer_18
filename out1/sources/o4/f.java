package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.a1;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        AHERuntimeContext aHERuntimeContext2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-16735198")) {
            return iSurgeon.surgeon$dispatch("-16735198", new Object[]{this, cVar, aHERuntimeContext});
        }
        if (aHERuntimeContext != null) {
            try {
                if (aHERuntimeContext.b0() != null) {
                    a1 a1VarA = l4.b.a(this.f14999c, aHERuntimeContext);
                    if (a1VarA != null) {
                        ArrayList arrayList = this.f14998b;
                        int size = arrayList != null ? arrayList.size() : 0;
                        Object[] objArr = new Object[size];
                        for (int i10 = 0; i10 < size; i10++) {
                            objArr[i10] = ((g) this.f14998b.get(i10)).b(cVar, aHERuntimeContext);
                        }
                        try {
                            if (cVar == null || !cVar.c()) {
                                aHERuntimeContext2 = aHERuntimeContext;
                                a1VarA.handleEvent(cVar, objArr, aHERuntimeContext2.b0().getAHERuntimeContext());
                            } else {
                                a1VarA.prepareBindEventWithArgs(objArr, aHERuntimeContext.b0().getAHERuntimeContext());
                                aHERuntimeContext2 = aHERuntimeContext;
                                x4.a.d(cVar.b(), this.f14999c, objArr, aHERuntimeContext2);
                            }
                        } catch (Exception e10) {
                            e = e10;
                            if (AHEngine.y()) {
                                e.printStackTrace();
                            }
                            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext2.m());
                            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_EventHandler", 100004);
                            hVar.f5155b = aHERuntimeContext2.k();
                            if (cVar != null) {
                                aVar.f5163e = "eventId: " + cVar.b() + " isPrepareBind: " + cVar.c() + "  stack： " + n4.a.a(e);
                            }
                            hVar.f5156c.add(aVar);
                            AHEAppMonitor.h(hVar);
                        }
                        if (aHERuntimeContext2.g0()) {
                            return new Object();
                        }
                    } else if (cVar != null && !cVar.c()) {
                        com.ahe.android.hybridengine.h hVar2 = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                        if (aHERuntimeContext.k() != null) {
                            hVar2.f5155b = aHERuntimeContext.k();
                        }
                        boolean z10 = aHERuntimeContext.A() == null;
                        com.ahe.android.hybridengine.h.a aVar2 = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_EventHandler", 100003);
                        aVar2.f5163e = "找不到用户注册的eventHandle  hashcode 为: " + this.f14999c + " isRecycler " + z10;
                        hVar2.f5156c.add(aVar2);
                        AHEAppMonitor.h(hVar2);
                        return null;
                    }
                }
            } catch (Exception e11) {
                e = e11;
                aHERuntimeContext2 = aHERuntimeContext;
            }
        }
        return null;
    }
}
