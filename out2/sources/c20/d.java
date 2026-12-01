package c20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ConcurrentHashMap<Integer, a> a = new ConcurrentHashMap<>();

    @NotNull
    public final ConcurrentHashMap<String, Set<Integer>> b = new ConcurrentHashMap<>();

    @NotNull
    public final List<a> a(@NotNull String str) {
        List listI0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "130950463")) {
            return (List) iSurgeon.surgeon$dispatch("130950463", new Object[]{this, str});
        }
        Set<Integer> set = this.b.get(str);
        if (set == null) {
            return EmptyList.INSTANCE;
        }
        synchronized (set) {
            listI0 = y.i0(set);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            a aVar = this.a.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final void b(@NotNull a aVar) {
        Set<Integer> setPutIfAbsent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806716650")) {
            iSurgeon.surgeon$dispatch("-806716650", new Object[]{this, aVar});
            return;
        }
        this.a.put(Integer.valueOf(aVar.d()), aVar);
        String strJ = aVar.j();
        if (strJ == null) {
            return;
        }
        ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = this.b;
        Set<Integer> setSynchronizedSet = concurrentHashMap.get(strJ);
        if (setSynchronizedSet == null && (setPutIfAbsent = concurrentHashMap.putIfAbsent(strJ, (setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet())))) != null) {
            setSynchronizedSet = setPutIfAbsent;
        }
        setSynchronizedSet.add(Integer.valueOf(aVar.d()));
    }

    public final void c(int i) {
        String strJ;
        ConcurrentHashMap<String, Set<Integer>> concurrentHashMap;
        Set<Integer> set;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771305164")) {
            iSurgeon.surgeon$dispatch("-771305164", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        a aVarRemove = this.a.remove(Integer.valueOf(i));
        if (aVarRemove == null || (strJ = aVarRemove.j()) == null || (set = (concurrentHashMap = this.b).get(strJ)) == null) {
            return;
        }
        set.remove(Integer.valueOf(i));
        if (set.isEmpty()) {
            concurrentHashMap.remove(strJ);
        }
    }
}
