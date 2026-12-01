package y5;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends x5.a<w5.c, z5.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // x5.a
    public final List g(List list, w5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619508084")) {
            return (List) iSurgeon.surgeon$dispatch("-1619508084", new Object[]{this, list, cVar});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w5.c cVar2 = (w5.c) it.next();
            if (cVar2.b() != cVar.b()) {
                arrayList.add(cVar2);
            }
        }
        arrayList.add(cVar);
        return arrayList;
    }

    @Override // x5.a
    @NonNull
    public final x5.b<z5.a> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "186290288") ? (x5.b) iSurgeon.surgeon$dispatch("186290288", new Object[]{this}) : new a();
    }

    @Override // x5.a
    public final List i(List list, w5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1546402725")) {
            return (List) iSurgeon.surgeon$dispatch("-1546402725", new Object[]{this, list, cVar});
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w5.c cVar2 = (w5.c) it.next();
            if (cVar2.b() != cVar.b()) {
                arrayList.add(cVar2);
            }
        }
        return arrayList;
    }

    @Override // x5.a
    public final List<z5.a> j(@NonNull w5.c cVar, @NonNull List<w5.c> list, @NonNull x5.b<z5.a> bVar) {
        w5.c cVar2 = cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86064931")) {
            return (List) iSurgeon.surgeon$dispatch("86064931", new Object[]{this, cVar2, list, bVar});
        }
        ArrayList arrayList = new ArrayList();
        for (z5.a aVar : bVar.h()) {
            Integer numD = bVar.d(aVar);
            if (numD == null || numD.intValue() < 0 || numD.intValue() > list.size() - 1) {
                return null;
            }
            if (cVar2.b() == list.get(numD.intValue()).b()) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // x5.a
    public final boolean n(@NonNull List<w5.c> list, @NonNull List<w5.c> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1334860336")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1334860336", new Object[]{this, list, list2})).booleanValue();
        }
        if (list2.size() != list.size()) {
            return true;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).b() != list2.get(i10).b()) {
                return true;
            }
        }
        return false;
    }
}
