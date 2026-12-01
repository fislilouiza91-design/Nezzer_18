package n5;

import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f14863a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f14864b = new ConcurrentHashMap();

    public final void a(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253108701")) {
            iSurgeon.surgeon$dispatch("253108701", new Object[]{this, cVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        i iVar = InstrumentAPI.support(iSurgeon2, "-11101808") ? (i) iSurgeon2.surgeon$dispatch("-11101808", new Object[]{this, cVar}) : cVar.f14855a.isEmpty() ? null : (i) ah1.c.a(1, cVar.f14855a);
        if (iVar == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f14863a;
        String str = iVar.f14866b;
        short s10 = iVar.f14865a;
        if (s10 == 1) {
            b(concurrentHashMap, str, cVar);
        } else if (s10 == 2) {
            b(this.f14864b, str, cVar);
        }
        for (i iVar2 : cVar.f14855a) {
            if (1 == iVar2.f14865a) {
                b(concurrentHashMap, iVar2.f14866b, cVar);
            }
        }
    }

    public final void b(ConcurrentHashMap concurrentHashMap, String str, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698090821")) {
            iSurgeon.surgeon$dispatch("-698090821", new Object[]{this, concurrentHashMap, str, cVar});
            return;
        }
        Set hashSet = (Set) concurrentHashMap.get(str);
        if (hashSet == null) {
            hashSet = new HashSet();
            concurrentHashMap.put(str, hashSet);
        }
        hashSet.add(cVar);
    }

    public final Set<c> c(AHEWidgetNode aHEWidgetNode) {
        Set set;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "135313868")) {
            return (Set) iSurgeon.surgeon$dispatch("135313868", new Object[]{this, aHEWidgetNode});
        }
        HashSet hashSet = new HashSet();
        String className = aHEWidgetNode.getClassName();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "761674367")) {
            set = (Set) iSurgeon2.surgeon$dispatch("761674367", new Object[]{this, className});
        } else {
            HashSet hashSet2 = new HashSet();
            if (className != null) {
                for (String str : className.trim().split("\\s+")) {
                    if (!str.isEmpty()) {
                        hashSet2.add(str);
                    }
                }
            }
            set = hashSet2;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Set set2 = (Set) this.f14863a.get((String) it.next());
            if (set2 != null) {
                hashSet.addAll(set2);
            }
        }
        return hashSet;
    }
}
