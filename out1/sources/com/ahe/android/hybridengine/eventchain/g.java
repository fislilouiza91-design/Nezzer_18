package com.ahe.android.hybridengine.eventchain;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AKAbilityEngine f5105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakHashMap<d, Integer> f5106e;

    public class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f5107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f5108b;

        public a(d dVar, int i10, String str) {
            this.f5107a = dVar;
            this.f5108b = str;
        }

        public final void a(k kVar, h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999236278")) {
                iSurgeon.surgeon$dispatch("-999236278", new Object[]{this, kVar, hVar});
                return;
            }
            if (hVar.e() == 2) {
                b5.b.a("event chain interrupt");
                return;
            }
            d dVar = this.f5107a;
            if (dVar.e() == null) {
                b5.b.a("callback AHERuntimeContext recycled");
                return;
            }
            f fVarO = dVar.o();
            if (fVarO != null) {
                fVarO.h(hVar.d());
                if (dVar.o() != null) {
                    fVarO.f(dVar.o().b());
                    fVarO.g(dVar.o().c());
                }
            }
            if (AHEngine.y()) {
                kVar.a();
                dVar.E(new com.ahe.android.hybridengine.monitor.i());
            }
            g.this.g(kVar.b(), this.f5108b, dVar);
        }
    }

    public g(@NonNull com.ahe.android.hybridengine.g gVar) {
        super(gVar);
        AKAbilityEngine aKAbilityEngineD = gVar.d().d();
        if (aKAbilityEngineD == null) {
            p7.b bVar = new p7.b(b(), "AHE");
            AKAbilityEngine aKAbilityEngine = new AKAbilityEngine();
            this.f5105d = aKAbilityEngine;
            aKAbilityEngine.setMegaEnvIfUnset(bVar);
        } else {
            this.f5105d = aKAbilityEngineD;
            aKAbilityEngineD.setMegaEnvIfUnset(new p7.b(b(), "AHE"));
        }
        this.f5106e = new WeakHashMap<>();
    }

    public static void e(int i10, h hVar, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "575686780")) {
            iSurgeon.surgeon$dispatch("575686780", new Object[]{Integer.valueOf(i10), hVar, dVar});
        } else {
            f(i(i10, null, dVar), null, hVar, dVar);
        }
    }

    public static void f(com.ahe.android.hybridengine.monitor.h hVar, b bVar, h hVar2, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "626611172")) {
            iSurgeon.surgeon$dispatch("626611172", new Object[]{hVar, bVar, hVar2, dVar});
            return;
        }
        if (hVar != null) {
            hVar.i(hVar2);
            if (bVar != null) {
                hVar.h(bVar.j());
                hVar.g(bVar.i());
                hVar.a(bVar.g());
            }
        }
        com.ahe.android.hybridengine.monitor.k.c().d(dVar != null ? dVar.l() : null, hVar);
    }

    public static com.ahe.android.hybridengine.monitor.h i(int i10, b bVar, d dVar) {
        com.ahe.android.hybridengine.monitor.h hVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-79860642")) {
            return (com.ahe.android.hybridengine.monitor.h) iSurgeon.surgeon$dispatch("-79860642", new Object[]{Integer.valueOf(i10), bVar, dVar});
        }
        if (bVar == null) {
            hVar = new com.ahe.android.hybridengine.monitor.h();
        } else {
            bVar.h();
            bVar.k().getClass();
            hVar = new com.ahe.android.hybridengine.monitor.h();
        }
        if (dVar != null) {
            hVar.f(dVar.q());
            AKAbilityRuntimeContext aKAbilityRuntimeContextH = dVar.h();
            if (aKAbilityRuntimeContextH != null) {
                hVar.b(aKAbilityRuntimeContextH.getChainStorage());
                AKAbilityEngine abilityEngine = aKAbilityRuntimeContextH.getAbilityEngine();
                if (abilityEngine != null) {
                    hVar.c(abilityEngine.getEngineStorage());
                }
            }
            f fVarO = dVar.o();
            if (fVarO != null) {
                hVar.e(fVarO.d());
                hVar.d(fVarO.b());
            }
            AHERuntimeContext aHERuntimeContextE = dVar.e();
            if (aHERuntimeContextE != null) {
                hVar.j(aHERuntimeContextE.t());
                hVar.k(aHERuntimeContextE.X());
            }
        }
        return hVar;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506395448")) {
            iSurgeon.surgeon$dispatch("-1506395448", new Object[]{this});
            return;
        }
        try {
            for (Map.Entry<d, Integer> entry : this.f5106e.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    entry.getKey().b();
                }
            }
        } catch (Throwable th2) {
            b5.b.c("AHEEventChainException", CodeInputView.EMPTY_TEXT, "cancel event chain error : " + th2.getMessage());
        }
    }

    public final h g(String str, String str2, d dVar) {
        Object objB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346168812")) {
            return (h) iSurgeon.surgeon$dispatch("-1346168812", new Object[]{this, str, str2, dVar});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return h.b(e.f5097d);
        }
        dVar.H();
        if (str.startsWith("$(") && str.endsWith(")")) {
            return h(str2, anet.channel.session.h.b(1, 2, str), dVar);
        }
        if (!str.startsWith("$$(") || !str.endsWith(")")) {
            if (str.startsWith("@") && str.endsWith("}") && (objB = dVar.m().b(str).b(null, dVar.e())) != null) {
                return g(objB.toString(), str2, dVar);
            }
            return null;
        }
        String strB = anet.channel.session.h.b(1, 3, str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1212890179")) {
            return (h) iSurgeon2.surgeon$dispatch("1212890179", new Object[]{this, strB, dVar});
        }
        if (TextUtils.isEmpty(strB)) {
            return h.b(e.f5098e);
        }
        dVar.B(strB);
        return h(strB, "main", dVar);
    }

    public final h h(String str, String str2, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1589968343")) {
            return (h) iSurgeon.surgeon$dispatch("1589968343", new Object[]{this, str, str2, dVar});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            boolean zY = AHEngine.y();
            e eVar = e.f5099f;
            if (zY) {
                e(dVar.r() + 1, h.b(eVar), dVar);
            }
            return h.b(eVar);
        }
        int i10 = dVar.i();
        b bVarD = dVar.d(str, str2);
        if (bVarD == null) {
            boolean zY2 = AHEngine.y();
            e eVar2 = e.f5100g;
            if (zY2) {
                e(i10, h.b(eVar2), dVar);
            }
            return h.b(eVar2);
        }
        com.ahe.android.hybridengine.monitor.h hVarI = AHEngine.y() ? i(i10, bVarD, dVar) : null;
        h hVarE = bVarD.e(dVar, new a(dVar, i10, str));
        if (AHEngine.y()) {
            f(hVarI, bVarD, hVarE, dVar);
        }
        if (hVarE.e() == 2) {
            b5.b.a("event chain interrupt");
            return hVarE;
        }
        AHERuntimeContext aHERuntimeContextE = dVar.e();
        if (aHERuntimeContextE == null) {
            b5.b.a("callback AHERuntimeContext recycled");
            return hVarE;
        }
        f fVarX = aHERuntimeContextE.x();
        if (fVarX != null) {
            fVarX.h(hVarE.d());
            if (dVar.o() != null) {
                fVarX.f(dVar.o().b());
                fVarX.g(dVar.o().c());
            }
        }
        if (AHEngine.y()) {
            dVar.E(new com.ahe.android.hybridengine.monitor.i());
        }
        return !TextUtils.isEmpty(bVarD.i()) ? g(bVarD.i(), str, dVar) : hVarE;
    }

    public final AKAbilityEngine j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-317125390") ? (AKAbilityEngine) iSurgeon.surgeon$dispatch("-317125390", new Object[]{this}) : this.f5105d;
    }

    public final void k(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1503886133")) {
            iSurgeon.surgeon$dispatch("1503886133", new Object[]{this, dVar});
        } else {
            this.f5106e.put(dVar, Integer.valueOf(dVar.hashCode()));
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610447630")) {
            iSurgeon.surgeon$dispatch("-610447630", new Object[]{this});
        } else {
            this.f5105d.reset();
        }
    }
}
