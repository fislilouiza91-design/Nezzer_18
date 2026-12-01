package uo1;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class f<T> extends b<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final p<T> m = new p<>(this);

    @Override // uo1.b
    public final void f(@NonNull x xVar, @NonNull f0<? super T> f0Var) {
        x xVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237731073")) {
            iSurgeon.surgeon$dispatch("1237731073", new Object[]{this, xVar, f0Var});
            return;
        }
        p<T> pVar = this.m;
        pVar.getClass();
        LiveData.a("observe");
        f0<? super T> f0Var2 = null;
        if (xVar.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            f fVar = pVar.b;
            f0<? super T> aVar = new p.a<>(fVar, xVar, f0Var, ((LiveData) fVar).g);
            p.a aVar2 = (p.a) pVar.a.c(f0Var, aVar);
            if (aVar2 != null && ((xVar2 = aVar2.b) == null || xVar2 != xVar)) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (aVar2 == null) {
                f0Var2 = aVar;
            }
        }
        if (f0Var2 == null) {
            return;
        }
        super.f(xVar, f0Var2);
    }

    @Override // uo1.b
    public final void g(@NonNull f0<? super T> f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950637909")) {
            iSurgeon.surgeon$dispatch("-1950637909", new Object[]{this, f0Var});
            return;
        }
        p<T> pVar = this.m;
        pVar.getClass();
        LiveData.a("observeForever");
        f fVar = pVar.b;
        f0<? super T> aVar = new p.a<>(fVar, (x) null, f0Var, ((LiveData) fVar).g);
        p.a aVar2 = (p.a) pVar.a.c(f0Var, aVar);
        if (aVar2 != null && aVar2.b != null) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (aVar2 != null) {
            aVar = null;
        }
        if (aVar == null) {
            return;
        }
        super.g(aVar);
    }

    @Override // uo1.b
    public final void k(@NonNull f0<? super T> f0Var) {
        p.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1635954822")) {
            iSurgeon.surgeon$dispatch("-1635954822", new Object[]{this, f0Var});
            return;
        }
        p<T> pVar = this.m;
        pVar.getClass();
        LiveData.a("removeObserver");
        boolean z = f0Var instanceof p.a;
        g1.b bVar = pVar.a;
        if (z) {
            aVar = (p.a) f0Var;
            p.a aVar2 = (p.a) bVar.d(aVar.c);
            if (aVar != aVar2) {
                Objects.toString(aVar2);
            }
        } else {
            aVar = (p.a) bVar.d(f0Var);
        }
        if (aVar == null) {
            return;
        }
        super.k(aVar);
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827010802")) {
            iSurgeon.surgeon$dispatch("-1827010802", new Object[]{this});
            return;
        }
        p<T> pVar = this.m;
        int i = ((LiveData) pVar.b).g;
        g1.b.d dVarB = pVar.a.b();
        while (dVarB.hasNext()) {
            ((p.a) ((Map.Entry) dVarB.next()).getValue()).d = i;
        }
    }
}
