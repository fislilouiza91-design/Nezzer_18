package r3;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet<a> f15603a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r3.b f15604b = new r3.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f15605c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<String> f15606d = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TreeSet f15607e = new TreeSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TreeSet f15608f = new TreeSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f15609g = new AtomicBoolean();

    public interface a {
        void onEvent(e eVar);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f15610a = new g();
    }

    public g() {
        c();
    }

    public static g f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1711731178") ? (g) iSurgeon.surgeon$dispatch("1711731178", new Object[0]) : b.f15610a;
    }

    public static void k(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696333641")) {
            iSurgeon.surgeon$dispatch("-1696333641", new Object[]{list});
        } else if (list != null) {
            c.f15588a = (String[]) list.toArray(new String[0]);
        }
    }

    public final synchronized void a(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2048222010")) {
            iSurgeon.surgeon$dispatch("-2048222010", new Object[]{this, arrayList});
        } else {
            this.f15607e.addAll(arrayList);
            this.f15606d.clear();
        }
    }

    public final void b(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1682701219")) {
            iSurgeon.surgeon$dispatch("-1682701219", new Object[]{this, aVar});
        } else {
            this.f15603a.add(aVar);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205622803")) {
            iSurgeon.surgeon$dispatch("205622803", new Object[]{this});
            return;
        }
        AtomicBoolean atomicBoolean = this.f15609g;
        if (atomicBoolean.get() || anet.channel.g.d() == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        String strA = c.a();
        TreeSet treeSet = this.f15607e;
        treeSet.add(strA);
        if (anet.channel.g.o()) {
            treeSet.addAll(Arrays.asList(c.f15588a));
        }
    }

    public final void d(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1417147950")) {
            iSurgeon.surgeon$dispatch("1417147950", new Object[]{this, eVar});
            return;
        }
        Iterator<a> it = this.f15603a.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEvent(eVar);
            } catch (Exception unused) {
            }
        }
    }

    public final synchronized Set<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769535191")) {
            return (Set) iSurgeon.surgeon$dispatch("-769535191", new Object[]{this});
        }
        c();
        return new HashSet(this.f15607e);
    }

    public final synchronized Set<String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309941279")) {
            return (Set) iSurgeon.surgeon$dispatch("-1309941279", new Object[]{this});
        }
        return new HashSet(this.f15608f);
    }

    public final boolean h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341888074")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1341888074", new Object[]{this, str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Set<String> set = this.f15606d;
        boolean zContains = set.contains(str);
        if (!zContains) {
            set.add(str);
        }
        return !zContains;
    }

    public final void i(Set set) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1578584877")) {
            iSurgeon.surgeon$dispatch("-1578584877", new Object[]{this, set, 0});
        } else {
            j(set, 0, null, null);
        }
    }

    public final void j(Set set, int i10, String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2126190088")) {
            iSurgeon.surgeon$dispatch("2126190088", new Object[]{this, set, Integer.valueOf(i10), str, map});
            return;
        }
        if (!this.f15605c || set == null || set.isEmpty()) {
            ALog.e("awcn.HttpDispatcher", "invalid parameter", null, new Object[0]);
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!r3.a.d(str2)) {
                ALog.e("awcn.HttpDispatcher", "Not allow to send send amdc request.", null, "host", str2);
                it.remove();
            }
        }
        if (set.isEmpty()) {
            return;
        }
        ALog.f("awcn.HttpDispatcher", "sendAmdcRequest", null, "hosts", set.toString());
        HashMap map2 = new HashMap();
        map2.put("hosts", set);
        map2.put("cv", String.valueOf(i10));
        if (str != null) {
            map2.put("amdcDelayTime", str);
        }
        if (map != null) {
            map2.putAll(map);
        }
        this.f15604b.a(map2);
    }

    public final void l(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1335541393")) {
            iSurgeon.surgeon$dispatch("-1335541393", new Object[]{this, list});
        } else {
            this.f15608f.addAll(list);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314840910")) {
            iSurgeon.surgeon$dispatch("-1314840910", new Object[]{this});
            return;
        }
        this.f15606d.clear();
        this.f15607e.clear();
        this.f15609g.set(false);
        this.f15608f.clear();
    }
}
