package uo1;

import androidx.annotation.NonNull;
import androidx.lifecycle.IMFullLifeHelper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class b<T> extends e0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final IMFullLifeHelper<T> l = new IMFullLifeHelper<>(this);

    public void f(@NonNull x xVar, @NonNull f0<? super T> f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-617899439")) {
            iSurgeon.surgeon$dispatch("-617899439", new Object[]{this, xVar, f0Var});
            return;
        }
        IMFullLifeHelper<T> iMFullLifeHelper = this.l;
        iMFullLifeHelper.getClass();
        LiveData.a("observe");
        w wVar = null;
        if (xVar.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            w autoRemover = new IMFullLifeHelper.AutoRemover(iMFullLifeHelper, xVar, f0Var);
            IMFullLifeHelper.AutoRemover autoRemover2 = (IMFullLifeHelper.AutoRemover) iMFullLifeHelper.b.c(f0Var, autoRemover);
            if (autoRemover2 != null && autoRemover2.a != xVar) {
                throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
            }
            if (autoRemover2 == null) {
                wVar = autoRemover;
            }
        }
        if (wVar == null) {
            return;
        }
        super/*androidx.lifecycle.LiveData*/.g(f0Var);
        xVar.getLifecycle().a(wVar);
    }

    public void g(@NonNull f0<? super T> f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448604677")) {
            iSurgeon.surgeon$dispatch("-1448604677", new Object[]{this, f0Var});
            return;
        }
        IMFullLifeHelper<T> iMFullLifeHelper = this.l;
        iMFullLifeHelper.getClass();
        LiveData.a("observeForever");
        if (((IMFullLifeHelper.AutoRemover) iMFullLifeHelper.b.e(f0Var)) != null) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        super/*androidx.lifecycle.LiveData*/.g(f0Var);
    }

    public void k(@NonNull f0<? super T> f0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133921590")) {
            iSurgeon.surgeon$dispatch("-1133921590", new Object[]{this, f0Var});
            return;
        }
        super/*androidx.lifecycle.LiveData*/.k(f0Var);
        IMFullLifeHelper.AutoRemover autoRemover = (IMFullLifeHelper.AutoRemover) this.l.b.d(f0Var);
        if (autoRemover != null) {
            autoRemover.a.getLifecycle().c(autoRemover);
        }
    }

    public final void l(@NonNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-368805076")) {
            iSurgeon.surgeon$dispatch("-368805076", new Object[]{this, xVar});
            return;
        }
        super/*androidx.lifecycle.LiveData*/.l(xVar);
        IMFullLifeHelper<T> iMFullLifeHelper = this.l;
        g1.b.e it = iMFullLifeHelper.b.iterator();
        while (true) {
            g1.b.e eVar = it;
            if (!eVar.hasNext()) {
                return;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            if (((IMFullLifeHelper.AutoRemover) entry.getValue()).a == xVar) {
                iMFullLifeHelper.a.k((f0) entry.getKey());
            }
        }
    }
}
