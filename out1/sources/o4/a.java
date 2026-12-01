package o4;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o4.a$a, reason: collision with other inner class name */
    public class RunnableC0170a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JSONObject f14988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f14989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f14990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p4.c f14991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f14992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ AHERuntimeContext f14993f;

        /* JADX INFO: renamed from: o4.a$a$a, reason: collision with other inner class name */
        public class RunnableC0171a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Throwable f14995a;

            public RunnableC0171a(Throwable th2) {
                this.f14995a = th2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "370803108")) {
                    iSurgeon.surgeon$dispatch("370803108", new Object[]{this});
                    return;
                }
                RunnableC0170a runnableC0170a = RunnableC0170a.this;
                AHERuntimeContext aHERuntimeContext = runnableC0170a.f14993f;
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext.m());
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_ASYNC", 100005);
                if (aHERuntimeContext != null) {
                    hVar.f5155b = aHERuntimeContext.k();
                }
                p4.c cVar = runnableC0170a.f14991d;
                if (cVar != null) {
                    aVar.f5163e = "eventId: " + cVar.b() + " isPrepareBind: " + cVar.c() + "  stack： " + n4.a.a(this.f14995a);
                }
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
        }

        public RunnableC0170a(JSONObject jSONObject, ArrayList arrayList, boolean z10, p4.c cVar, AHERuntimeContext aHERuntimeContext, AHERuntimeContext aHERuntimeContext2) {
            this.f14988a = jSONObject;
            this.f14989b = arrayList;
            this.f14990c = z10;
            this.f14991d = cVar;
            this.f14992e = aHERuntimeContext;
            this.f14993f = aHERuntimeContext2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a5.e eVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-878104297")) {
                iSurgeon.surgeon$dispatch("-878104297", new Object[]{this});
                return;
            }
            try {
                JSONObject jSONObject = this.f14988a;
                if (jSONObject != null) {
                    synchronized (jSONObject) {
                        try {
                            ArrayList arrayList = this.f14989b;
                            int size = arrayList != null ? arrayList.size() : 0;
                            for (int i10 = 0; i10 < size; i10++) {
                                g gVar = (g) a.this.f14998b.get(i10);
                                if (this.f14990c && (gVar instanceof n)) {
                                    throw new Throwable("async do not use dataParser");
                                }
                                ((g) a.this.f14998b.get(i10)).b(this.f14991d, this.f14992e);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                if (AHEngine.y()) {
                    th3.printStackTrace();
                }
                new Handler(Looper.getMainLooper()).post(new RunnableC0171a(th3));
            }
            p4.c cVar = this.f14991d;
            if (!(cVar instanceof p4.o) || (eVar = ((p4.o) cVar).f15264e) == null) {
                return;
            }
            eVar.a();
        }
    }

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        p4.c cVar2;
        AHERuntimeContext aHERuntimeContext2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "680721969")) {
            return iSurgeon.surgeon$dispatch("680721969", new Object[]{this, cVar, aHERuntimeContext});
        }
        if (aHERuntimeContext != null) {
            try {
                if (aHERuntimeContext.b0() != null && aHERuntimeContext.T() != null && aHERuntimeContext.t() != null) {
                    AHERootView aHERootViewT = aHERuntimeContext.T();
                    Handler handlerFindWorkHandler = aHERootViewT.findWorkHandler();
                    ArrayList arrayList = this.f14998b;
                    AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(aHERuntimeContext.b0());
                    JSONObject jSONObjectT = aHERuntimeContext.t();
                    Map<String, g> lazyMap = aHERootViewT.getLazyMap();
                    if (lazyMap != null) {
                        aHERuntimeContextB.w0(new HashMap(lazyMap));
                    }
                    g gVar = this.f14997a;
                    boolean z10 = gVar != null && (gVar instanceof f);
                    if (handlerFindWorkHandler != null) {
                        if (cVar instanceof p4.o) {
                            ((p4.o) cVar).f15263d = true;
                        }
                        cVar2 = cVar;
                        aHERuntimeContext2 = aHERuntimeContext;
                        try {
                            handlerFindWorkHandler.post(new RunnableC0170a(jSONObjectT, arrayList, z10, cVar2, aHERuntimeContextB, aHERuntimeContext2));
                            return null;
                        } catch (Exception e10) {
                            e = e10;
                            if (AHEngine.y()) {
                                e.printStackTrace();
                            }
                            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContext2.m());
                            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("ASTNode", "ASTNode_EventHandler", 100004);
                            hVar.f5155b = aHERuntimeContext2.k();
                            if (cVar2 != null) {
                                aVar.f5163e = "eventId: " + cVar2.b() + " isPrepareBind: " + cVar2.c() + "  stack： " + n4.a.a(e);
                            }
                            hVar.f5156c.add(aVar);
                            AHEAppMonitor.h(hVar);
                            return null;
                        }
                    }
                }
            } catch (Exception e11) {
                e = e11;
                cVar2 = cVar;
                aHERuntimeContext2 = aHERuntimeContext;
            }
        }
        return null;
    }
}
