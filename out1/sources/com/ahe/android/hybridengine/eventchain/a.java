package com.ahe.android.hybridengine.eventchain;

import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.FalcoAbilitySpan;
import com.taobao.android.abilitykit.AKAbilityErrorResult;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements AKIAbilityCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FalcoAbilitySpan f5067a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g.a f5068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f5069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f5070d;

    /* JADX INFO: renamed from: com.ahe.android.hybridengine.eventchain.a$a, reason: collision with other inner class name */
    public class RunnableC0053a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f5071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AKAbilityExecuteResult f5072b;

        public RunnableC0053a(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
            this.f5071a = str;
            this.f5072b = aKAbilityExecuteResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1871187269")) {
                iSurgeon.surgeon$dispatch("-1871187269", new Object[]{this});
                return;
            }
            a aVar = a.this;
            g.a aVar2 = aVar.f5068b;
            HashMap map = aVar.f5070d.f5077d;
            String str = this.f5071a;
            aVar2.a(new k(str, (String) map.get(str)), h.c(this.f5072b));
        }
    }

    public a(b bVar, g.a aVar, d dVar) {
        this.f5070d = bVar;
        this.f5068b = aVar;
        this.f5069c = dVar;
    }

    public final AKIAbilityCallback a(FalcoAbilitySpan falcoAbilitySpan) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282378260")) {
            return (AKIAbilityCallback) iSurgeon.surgeon$dispatch("-282378260", new Object[]{this, falcoAbilitySpan});
        }
        this.f5067a = falcoAbilitySpan;
        return this;
    }

    public final void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
        FalcoAbilitySpan falcoAbilitySpan;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353277597")) {
            iSurgeon.surgeon$dispatch("-353277597", new Object[]{this, str, aKAbilityExecuteResult});
            return;
        }
        g.a aVar = this.f5068b;
        b bVar = this.f5070d;
        if (aKAbilityExecuteResult == null) {
            bVar.getClass();
            b5.a.f("AHEAtomicEventNode", "eventchain callback is null or abilityExecuteResult is null [ null");
            return;
        }
        HashMap map = bVar.f5077d;
        d dVar = this.f5069c;
        dVar.G();
        if (dVar.j() != null && dVar.k() != null && (falcoAbilitySpan = this.f5067a) != null) {
            if (aKAbilityExecuteResult instanceof AKAbilityErrorResult) {
                c5.a.p(falcoAbilitySpan, "AHEEventChain_AbilityResult", JSON.toJSONString(aKAbilityExecuteResult));
            }
            AKBaseAbility aKBaseAbility = bVar.f5079f;
            if (aKBaseAbility != null && aKBaseAbility.shouldFinishAbilitySpan()) {
                c5.a.k(this.f5067a);
            }
        }
        if (dVar.j() != null && dVar.k() != null && TextUtils.isEmpty(str) && dVar.s() <= 0) {
            b5.a.f("AHEFullTrace", "EvnetChian finish callback ", " ", null);
            bVar.f(dVar);
        }
        if (dVar.t()) {
            b5.a.b("AHEAtomicEventNode", "eventchain callback: event cancle");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            aVar.a(new k(str, (String) bVar.f5077d.get(str)), h.c(aKAbilityExecuteResult));
        } else {
            s5.c.m(new RunnableC0053a(str, aKAbilityExecuteResult));
        }
    }
}
