package com.ahe.android.hybridengine.eventchain;

import android.text.TextUtils;
import com.ahe.android.annotation.EventHandler;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHETraceUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@EventHandler(id = AHEEventChainEventHandler.AHE_EVENT_EVENTCHAIN)
public class AHEEventChainEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_EVENTCHAIN = -812009131795779670L;
    private static final String TAG = "AHEEventChainEventHandler";
    private static final AtomicInteger chainExecutionId = new AtomicInteger(0);
    a callback;

    public interface a {
    }

    public AHEEventChainEventHandler(a aVar) {
    }

    private static void recordChainInfo(String str, d dVar, String str2, p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "376922150")) {
            iSurgeon.surgeon$dispatch("376922150", new Object[]{str, dVar, str2, cVar});
            return;
        }
        if (AHEngine.y()) {
            chainExecutionId.incrementAndGet();
            if (dVar != null) {
                dVar.u();
                AHERuntimeContext aHERuntimeContextE = dVar.e();
                if (aHERuntimeContextE != null) {
                    aHERuntimeContextE.k();
                }
            }
            com.ahe.android.hybridengine.monitor.g gVar = new com.ahe.android.hybridengine.monitor.g();
            if (dVar != null) {
                dVar.A(gVar);
            }
            com.ahe.android.hybridengine.monitor.k.c().e(gVar);
        }
    }

    public void after(String str, h hVar, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1836388462")) {
            iSurgeon.surgeon$dispatch("1836388462", new Object[]{this, str, hVar, dVar});
        }
    }

    public void before(String str, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2042800548")) {
            iSurgeon.surgeon$dispatch("-2042800548", new Object[]{this, str, dVar});
        }
    }

    public j buildAbilityRuntimeContext(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1742154933") ? (j) iSurgeon.surgeon$dispatch("-1742154933", new Object[]{this, cVar, objArr, aHERuntimeContext}) : new j();
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, s4.g
    public String getAHEFunctionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-7510711") ? (String) iSurgeon.surgeon$dispatch("-7510711", new Object[]{this}) : "AHEEventHandler";
    }

    @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
    public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
        Map<String, s4.d> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1116327790")) {
            iSurgeon.surgeon$dispatch("1116327790", new Object[]{this, cVar, objArr, aHERuntimeContext});
            return;
        }
        if (objArr == null || objArr.length == 0 || TextUtils.isEmpty(objArr[0].toString())) {
            b5.a.f(TAG, "AHE evnetchain handle error : Missing the necessary parameters（args）");
            return;
        }
        if (aHERuntimeContext == null || aHERuntimeContext.v() == null || aHERuntimeContext.v().e() == null || aHERuntimeContext.v().e().q() == null) {
            b5.a.f(TAG, "AHE evnetchain handle error : Missing the necessary parameters(eventChainManage)");
            return;
        }
        d dVar = null;
        try {
            j jVarBuildAbilityRuntimeContext = buildAbilityRuntimeContext(cVar, objArr, aHERuntimeContext);
            jVarBuildAbilityRuntimeContext.setContext(aHERuntimeContext.q());
            jVarBuildAbilityRuntimeContext.setView(aHERuntimeContext.K());
            String string = objArr[0].toString();
            Object obj = objArr.length > 1 ? objArr[1] : null;
            AHETraceUtil.a(2, "AHE-EventChain-Start", " : ", string);
            g gVarQ = aHERuntimeContext.v().e().q();
            d dVar2 = new d();
            try {
                dVar2.F(aHERuntimeContext.K());
                dVar2.w(aHERuntimeContext);
                dVar2.x(jVarBuildAbilityRuntimeContext);
                dVar2.v(gVarQ);
                jVarBuildAbilityRuntimeContext.setAbilityEngine(gVarQ.j());
                jVarBuildAbilityRuntimeContext.a(aHERuntimeContext.T());
                jVarBuildAbilityRuntimeContext.b(aHERuntimeContext.b0());
                gVarQ.k(dVar2);
                JSONObject jSONObject = new JSONObject();
                if (cVar != null && (mapA = cVar.a()) != null) {
                    for (Map.Entry<String, s4.d> entry : mapA.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue().r());
                    }
                }
                f fVar = new f();
                fVar.e(jVarBuildAbilityRuntimeContext);
                fVar.f(obj);
                fVar.g(jSONObject);
                aHERuntimeContext.u0(fVar);
                dVar2.C(fVar);
                if (AHEngine.y()) {
                    recordChainInfo(string, dVar2, aHERuntimeContext.b0() != null ? aHERuntimeContext.b0().getClass().getName() : null, cVar);
                }
                dVar2.B(string);
                before(string, dVar2);
                after(string, gVarQ.g("$(main)", string, dVar2), dVar2);
                AHETraceUtil.d(2);
            } catch (Throwable th2) {
                th = th2;
                dVar = dVar2;
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("AHE_EventChain", "AHE_EventChain_Crash", 123002);
                aVar.f5163e = n4.a.a(th);
                aHERuntimeContext.f().f5156c.add(aVar);
                if (AHEngine.y()) {
                    g.e(dVar != null ? dVar.r() : -1, h.a(-1, th.getMessage()), dVar);
                }
                n4.a.b(th);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public AHEEventChainEventHandler() {
    }
}
