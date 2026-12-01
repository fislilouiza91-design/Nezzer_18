package anet.channel;

import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3867a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantReadWriteLock.ReadLock f3868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantReadWriteLock.WriteLock f3869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient p f3870d;

    public q() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f3868b = reentrantReadWriteLock.readLock();
        this.f3869c = reentrantReadWriteLock.writeLock();
        this.f3870d = null;
    }

    public final void a(v vVar, k kVar) {
        Comparator comparator;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610762919")) {
            iSurgeon.surgeon$dispatch("610762919", new Object[]{this, vVar, kVar});
            return;
        }
        if (vVar == null || vVar.p() == null || kVar == null) {
            return;
        }
        ReentrantReadWriteLock.WriteLock writeLock = this.f3869c;
        writeLock.lock();
        HashMap map = this.f3867a;
        try {
            List arrayList = (List) map.get(vVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(vVar, arrayList);
            }
            if (arrayList.indexOf(kVar) != -1) {
                return;
            }
            arrayList.add(kVar);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1990224609")) {
                comparator = (Comparator) iSurgeon2.surgeon$dispatch("1990224609", new Object[]{this});
            } else {
                if (this.f3870d == null) {
                    this.f3870d = new p();
                }
                comparator = this.f3870d;
            }
            Collections.sort(arrayList, comparator);
            ALog.f("awcn.SessionPool", "add session", kVar.mSeq, "host", vVar.p(), "session", kVar, "sessionList", arrayList);
        } finally {
            writeLock.unlock();
        }
    }

    public final boolean b(v vVar, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-362936484")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-362936484", new Object[]{this, vVar, kVar})).booleanValue();
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f3868b;
        readLock.lock();
        try {
            List list = (List) this.f3867a.get(vVar);
            if (list == null) {
                return false;
            }
            return list.indexOf(kVar) != -1;
        } finally {
            readLock.unlock();
        }
    }

    public final List<k> c(v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123265155")) {
            return (List) iSurgeon.surgeon$dispatch("-2123265155", new Object[]{this, vVar});
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f3868b;
        readLock.lock();
        try {
            List<k> list = (List) this.f3867a.get(vVar);
            ArrayList arrayList = new ArrayList();
            if (list != null && !list.isEmpty()) {
                for (k kVar : list) {
                    if (kVar != null && kVar.isAvailable()) {
                        if (!kVar.isDeprecated) {
                            arrayList.add(kVar);
                            break;
                        }
                        ALog.e("awcn.SessionPool", "session is deprecated", kVar.mSeq, new Object[0]);
                    }
                }
                return new ArrayList(arrayList);
            }
            return null;
        } finally {
            readLock.unlock();
        }
    }

    public final List<v> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321188569")) {
            return (List) iSurgeon.surgeon$dispatch("-321188569", new Object[]{this});
        }
        List<v> list = Collections.EMPTY_LIST;
        ReentrantReadWriteLock.ReadLock readLock = this.f3868b;
        readLock.lock();
        HashMap map = this.f3867a;
        try {
            return map.isEmpty() ? list : new ArrayList(map.keySet());
        } finally {
            readLock.unlock();
        }
    }

    public final k e(v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815749268")) {
            return (k) iSurgeon.surgeon$dispatch("815749268", new Object[]{this, vVar});
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f3868b;
        readLock.lock();
        try {
            List<k> list = (List) this.f3867a.get(vVar);
            k kVar = null;
            if (list != null && !list.isEmpty()) {
                for (k kVar2 : list) {
                    if (kVar2 != null && kVar2.isAvailable()) {
                        if (!kVar2.isDeprecated) {
                            kVar = kVar2;
                            break;
                        }
                        ALog.e("awcn.SessionPool", "session is deprecated", kVar2.mSeq, new Object[0]);
                    }
                }
                return kVar;
            }
            return null;
        } finally {
            readLock.unlock();
        }
    }

    public final k f(v vVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "878572773") ? (k) iSurgeon.surgeon$dispatch("878572773", new Object[]{this, vVar, Integer.valueOf(i10)}) : g(vVar, i10, e3.d.f13024a);
    }

    public final k g(v vVar, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1468865868")) {
            return (k) iSurgeon.surgeon$dispatch("-1468865868", new Object[]{this, vVar, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f3868b;
        readLock.lock();
        try {
            List<k> list = (List) this.f3867a.get(vVar);
            k kVar = null;
            if (list != null && !list.isEmpty()) {
                for (k kVar2 : list) {
                    if (kVar2 != null && kVar2.isAvailable() && (i10 == e3.e.f13025a || kVar2.mConnType.a() == i10)) {
                        if (i11 != e3.d.f13024a) {
                            if ((kVar2.mConnType.b() ? 2 : 1) != i11) {
                                continue;
                            }
                        }
                        if (!kVar2.isDeprecated) {
                            kVar = kVar2;
                            break;
                        }
                        ALog.e("awcn.SessionPool", "session is deprecated", kVar2.mSeq, new Object[0]);
                    }
                }
                return kVar;
            }
            return null;
        } finally {
            readLock.unlock();
        }
    }

    public final List<k> h(v vVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "388911078")) {
            return (List) iSurgeon.surgeon$dispatch("388911078", new Object[]{this, vVar});
        }
        ReentrantReadWriteLock.ReadLock readLock = this.f3868b;
        readLock.lock();
        try {
            List<k> list = (List) this.f3867a.get(vVar);
            if (list == null) {
                List<k> list2 = Collections.EMPTY_LIST;
                readLock.unlock();
                return list2;
            }
            ArrayList arrayList = new ArrayList();
            for (k kVar : list) {
                if (kVar == null || !kVar.isDeprecated) {
                    arrayList.add(kVar);
                }
            }
            readLock.unlock();
            return arrayList;
        } catch (Throwable th2) {
            readLock.unlock();
            throw th2;
        }
    }

    public final void i(v vVar, k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1118956202")) {
            iSurgeon.surgeon$dispatch("-1118956202", new Object[]{this, vVar, kVar});
            return;
        }
        ReentrantReadWriteLock.WriteLock writeLock = this.f3869c;
        writeLock.lock();
        HashMap map = this.f3867a;
        try {
            List list = (List) map.get(vVar);
            if (list == null) {
                writeLock.unlock();
                return;
            }
            list.remove(kVar);
            if (list.size() == 0) {
                map.remove(vVar);
            }
            try {
                if (b.d1()) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((List) it.next()).iterator();
                        while (it2.hasNext()) {
                            k kVar2 = (k) it2.next();
                            if (kVar2 != null && kVar2.isReuse(kVar)) {
                                it2.remove();
                                ALog.f("awcn.SessionPool", "session关闭删除reuse session", null, "sessionSeq", kVar2.mSeq);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                ALog.d("awcn.SessionPool", "session关闭删除reuse session error", kVar.mSeq, th2, new Object[0]);
            }
            writeLock.unlock();
        } catch (Throwable th3) {
            writeLock.unlock();
            throw th3;
        }
    }
}
