package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final h a;

    @NotNull
    public final k b;

    public b() {
        h hVar = h.a;
        c cVar = new c(0);
        this.a = hVar;
        this.b = cVar;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.k
    @Nullable
    public final gy.f a() {
        List<gy.l> listB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1428970624")) {
            return (gy.f) iSurgeon.surgeon$dispatch("1428970624", new Object[]{this});
        }
        gy.g gVarA = this.a.a();
        if (gVarA != null && (listB = gVarA.b()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listB) {
                if (c((gy.l) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(gy.l.a((gy.l) it.next()));
                }
                return new gy.f(arrayList2);
            }
        }
        return this.b.a();
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.repo.k
    @Nullable
    public final gy.l b() {
        List<gy.l> listB;
        Object next;
        gy.l lVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1037524930")) {
            return (gy.l) iSurgeon.surgeon$dispatch("-1037524930", new Object[]{this});
        }
        gy.g gVarA = this.a.a();
        if (gVarA != null && (listB = gVarA.b()) != null) {
            Iterator<T> it = listB.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!c((gy.l) next));
            gy.l lVar = (gy.l) next;
            if (lVar != null && (lVarA = gy.l.a(lVar)) != null) {
                return lVarA;
            }
        }
        return this.b.b();
    }

    public final boolean c(gy.l lVar) {
        String strD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "280382468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("280382468", new Object[]{this, lVar})).booleanValue();
        }
        String strE = lVar.e();
        return ((strE == null || w.E(strE)) && ((strD = lVar.d()) == null || w.E(strD))) ? false : true;
    }
}
