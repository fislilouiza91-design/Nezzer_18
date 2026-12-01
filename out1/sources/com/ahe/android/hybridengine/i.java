package com.ahe.android.hybridengine;

import android.text.TextUtils;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, s4.g> f5171a;

    public i() {
        throw null;
    }

    public final s4.d a(AHERuntimeContext aHERuntimeContext, p4.c cVar, long j10, int i10, int i11, s4.d[] dVarArr) {
        Object[] objArr;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103375225")) {
            return (s4.d) iSurgeon.surgeon$dispatch("2103375225", new Object[]{this, aHERuntimeContext, cVar, Long.valueOf(j10), Integer.valueOf(i10), Integer.valueOf(i11), dVarArr});
        }
        Object[] objArr2 = null;
        if (i10 != 0) {
            if (i10 != 1) {
                AHEAppMonitor.j(aHERuntimeContext, 124005, "调用为不认识的type：  " + i10);
                return null;
            }
            v4.a aVarA = l4.a.a(j10, aHERuntimeContext);
            if (aVarA == null) {
                AHEAppMonitor.j(aHERuntimeContext, 124008, "表达式: " + j10 + "找不到");
                return null;
            }
            if (i11 >= 0) {
                objArr2 = new Object[i11];
                while (i12 < i11) {
                    objArr2[i12] = dVarArr[i12].r();
                    i12++;
                }
            }
            return s4.d.d(aVarA.evalWithArgs(objArr2, aHERuntimeContext));
        }
        a1 a1VarA = l4.b.a(j10, aHERuntimeContext);
        if (a1VarA == null) {
            AHEAppMonitor.j(aHERuntimeContext, 124007, "事件: " + j10 + "找不到");
            return null;
        }
        if (i11 < 0 || dVarArr.length != i11) {
            objArr = null;
        } else {
            objArr = new Object[i11];
            while (i12 < i11) {
                objArr[i12] = dVarArr[i12].r();
                i12++;
            }
        }
        if (cVar == null || !cVar.c()) {
            a1VarA.handleEvent(cVar, objArr, aHERuntimeContext.b0().getAHERuntimeContext());
            return null;
        }
        a1VarA.prepareBindEventWithArgs(objArr, aHERuntimeContext.b0().getAHERuntimeContext());
        return null;
    }

    public final void b(AHERuntimeContext aHERuntimeContext, p4.c cVar, String str, String str2, int i10, s4.d[] dVarArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "784241823")) {
            iSurgeon.surgeon$dispatch("784241823", new Object[]{this, aHERuntimeContext, cVar, str, str2, Integer.valueOf(i10), dVarArr});
        } else {
            b5.a.f("AEHybridX", "call js 失败 iAHEjsEngine == null");
        }
    }

    public final s4.d c(String str, AHERuntimeContext aHERuntimeContext) {
        HashMap<String, s4.g> map;
        s4.g gVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233703254")) {
            return (s4.d) iSurgeon.surgeon$dispatch("233703254", new Object[]{this, aHERuntimeContext, str});
        }
        if (TextUtils.isEmpty(str) || (map = this.f5171a) == null || map.size() == 0 || (gVar = map.get(str)) == null) {
            return null;
        }
        return s4.d.F(gVar);
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110895849")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1110895849", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
