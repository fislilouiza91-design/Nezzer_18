package com.ahe.android.hybridengine;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l0 extends com.ahe.android.hybridengine.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p5.c f5240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o5.c f5241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m5.e f5242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f5243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f5245i;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f5246a;

        public a(Context context) {
            this.f5246a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1231536817")) {
                iSurgeon.surgeon$dispatch("1231536817", new Object[]{this});
            } else {
                m5.d.b().c(this.f5246a);
            }
        }
    }

    public class b implements o5.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // o5.j
        public final void a(AHETemplateItem aHETemplateItem, HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "69244731")) {
                iSurgeon.surgeon$dispatch("69244731", new Object[]{this, aHETemplateItem, map});
                return;
            }
            if (map.size() > 0) {
                int size = map.size();
                AtomicInteger atomicInteger = new AtomicInteger();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    byte[] bArr = (byte[]) entry.getValue();
                    p5.b.d().g(str, bArr);
                    AHETemplateItem aHETemplateItem2 = aHETemplateItem;
                    s5.c.g(new s5.a(2, new m0(this, str, bArr, atomicInteger, size, aHETemplateItem2)));
                    aHETemplateItem = aHETemplateItem2;
                }
                AHETemplateItem aHETemplateItem3 = aHETemplateItem;
                m5.g gVarH = m5.g.h();
                l0 l0Var = l0.this;
                gVarH.t(l0Var.f4913b, l0Var.f5244h, aHETemplateItem3);
            }
        }
    }

    public class c implements o5.j {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // o5.j
        public final void a(AHETemplateItem aHETemplateItem, HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1966741497")) {
                iSurgeon.surgeon$dispatch("1966741497", new Object[]{this, aHETemplateItem, map});
                return;
            }
            if (map.size() > 0) {
                int size = map.size();
                AtomicInteger atomicInteger = new AtomicInteger();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    byte[] bArr = (byte[]) entry.getValue();
                    p5.b.d().g(str, bArr);
                    AHETemplateItem aHETemplateItem2 = aHETemplateItem;
                    s5.c.g(new s5.a(2, new p0(this, str, bArr, atomicInteger, size, aHETemplateItem2)));
                    aHETemplateItem = aHETemplateItem2;
                }
                AHETemplateItem aHETemplateItem3 = aHETemplateItem;
                m5.g gVarH = m5.g.h();
                l0 l0Var = l0.this;
                gVarH.t(l0Var.f4913b, l0Var.f5244h, aHETemplateItem3);
            }
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f5249a;
    }

    public l0(g gVar, Context context) {
        super(gVar);
        this.f5243g = context;
        this.f5244h = this.f4912a.f();
        p5.c cVar = new p5.c();
        cVar.f15280c = new HashMap();
        cVar.f15278a = new p5.a();
        this.f5240d = cVar;
        int i10 = this.f4912a.f4773d;
        m5.e eVar = new m5.e();
        eVar.f14671a = i10;
        eVar.f14672b = new HashMap();
        this.f5242f = eVar;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f5245i = concurrentHashMap;
        AHELongSparseArray<v4.a> aHELongSparseArray = j.f5178a;
        d5.b bVar = gVar.e().f4891p;
        o5.c cVar2 = new o5.c();
        cVar2.f15021a = new o5.k();
        cVar2.f15022b = new WeakReference<>(bVar);
        cVar2.f15023c = concurrentHashMap;
        this.f5241e = cVar2;
        s5.c.o(new a(context));
        p5.b.d().e(context);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850704752")) {
            iSurgeon.surgeon$dispatch("1850704752", new Object[]{this});
            return;
        }
        m5.g gVarH = m5.g.h();
        String str = this.f4913b;
        if (gVarH.o(str)) {
            m5.g.h().p(o5.e.c(str), str);
        }
    }

    public final void d(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2088995960")) {
            iSurgeon.surgeon$dispatch("-2088995960", new Object[]{this, aHETemplateItem});
        } else {
            this.f5242f.d(this.f4913b, this.f5244h, aHETemplateItem);
        }
    }

    public final void e(ArrayList arrayList, z zVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444333046")) {
            iSurgeon.surgeon$dispatch("444333046", new Object[]{this, arrayList, zVar, Boolean.FALSE});
        } else {
            this.f5241e.f(this.f4913b, i(arrayList).f5249a, new o0(this, zVar), false);
        }
    }

    public final void f(List<AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-668443121")) {
            iSurgeon.surgeon$dispatch("-668443121", new Object[]{this, list});
        } else {
            this.f5241e.f(this.f4913b, i(list).f5249a, new b(), true);
        }
    }

    public final AHETemplateItem g(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2099168122")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("2099168122", new Object[]{this, aHETemplateItem});
        }
        long jNanoTime = System.nanoTime();
        AHETemplateItem aHETemplateItemA = this.f5242f.a(this.f4913b, this.f5244h, aHETemplateItem);
        n("Template_Fetch", this.f4913b, aHETemplateItem, System.nanoTime() - jNanoTime);
        return aHETemplateItemA;
    }

    public final AHETemplateItem h(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2105004229")) {
            return (AHETemplateItem) iSurgeon.surgeon$dispatch("-2105004229", new Object[]{this, aHETemplateItem});
        }
        long jNanoTime = System.nanoTime();
        AHETemplateItem aHETemplateItemB = this.f5242f.b(this.f4913b, this.f5244h, aHETemplateItem);
        n("Template_Fetch", this.f4913b, aHETemplateItem, System.nanoTime() - jNanoTime);
        return aHETemplateItemB;
    }

    public final d i(List<AHETemplateItem> list) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7052669")) {
            return (d) iSurgeon.surgeon$dispatch("7052669", new Object[]{this, list});
        }
        d dVar = new d();
        dVar.f5249a = new ArrayList();
        if (list != null && !list.isEmpty()) {
            HashSet<AHETemplateItem> hashSet = new HashSet(list);
            if (hashSet.size() > 0) {
                for (AHETemplateItem aHETemplateItem : hashSet) {
                    if (r5.b.b(aHETemplateItem) && !k(aHETemplateItem)) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "1033437407")) {
                            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1033437407", new Object[]{this, aHETemplateItem})).booleanValue();
                        } else {
                            if (aHETemplateItem.getTemplateType() == 0) {
                                zBooleanValue = false;
                                break;
                            }
                            ConcurrentHashMap concurrentHashMap = this.f5245i;
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    concurrentHashMap.put(aHETemplateItem.getIdentifier(), aHETemplateItem);
                                    zBooleanValue = false;
                                    break;
                                }
                                if (aHETemplateItem.getIdentifier().equals(((Map.Entry) it.next()).getKey())) {
                                    if (AHEngine.y()) {
                                        b5.a.b("AHETemplateManager", aHETemplateItem.getIdentifier() + " 已在下载队列中，无需下载 " + concurrentHashMap.size());
                                    }
                                    zBooleanValue = true;
                                    break;
                                }
                            }
                        }
                        if (!zBooleanValue) {
                            dVar.f5249a.add(aHETemplateItem);
                        }
                    }
                }
            }
        }
        return dVar;
    }

    public final synchronized AHEWidgetNode j(AHERuntimeContext aHERuntimeContext) {
        String str;
        boolean z10 = false;
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-141978700")) {
                return (AHEWidgetNode) iSurgeon.surgeon$dispatch("-141978700", new Object[]{this, aHERuntimeContext});
            }
            if (aHERuntimeContext == null) {
                return null;
            }
            g gVarV = aHERuntimeContext.v();
            if (gVarV != null && gVarV.d() != null) {
                AHERuntimeContext aHERuntimeContextB = aHERuntimeContext.b(null);
                if (aHERuntimeContextB.f4861e != null) {
                    aHERuntimeContextB.f4861e = aHERuntimeContext.f4861e.a();
                }
                aHERuntimeContextB.m0(new h(this.f4912a.f4770a));
                aHERuntimeContextB.f().f5155b = aHERuntimeContext.k();
                g0 g0VarA = aHERuntimeContextB.f4874r.a();
                aHERuntimeContextB.f4874r = g0VarA;
                g0VarA.f5147q = null;
                g0VarA.f5146p = null;
                aHERuntimeContextB.s0(aHERuntimeContext.f0());
                AHETemplateItem aHETemplateItemK = aHERuntimeContextB.k();
                if (!k(aHETemplateItemK)) {
                    return null;
                }
                o5.h hVar = aHETemplateItemK.packageInfo;
                if (hVar == null || TextUtils.isEmpty(hVar.f15033a)) {
                    aHETemplateItemK.packageInfo = m5.g.h().i(aHETemplateItemK, this.f4913b);
                }
                if (aHETemplateItemK.packageInfo == null) {
                    aHERuntimeContext.f().f5156c.add(new h.a("Pipeline_Render", "Pipeline_Stage_Get_Template_Widget", 400011));
                    b5.b.a("templateItem.packageInfo == null");
                    return null;
                }
                if (m4.a.q(this.f4913b, gVarV.d().j(), aHERuntimeContext.k()) && !aHERuntimeContext.f0()) {
                    z10 = true;
                }
                AHEWidgetNode aHEWidgetNodeB = z10 ? m5.c.d().b(aHETemplateItemK, this.f4913b) : m5.h.e().c(aHETemplateItemK, this.f4913b);
                u5.f fVar = u5.f.f16403a;
                if (fVar.d()) {
                    StringBuilder sb2 = new StringBuilder("threadName: ");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(": widgetTree is  ");
                    if (aHEWidgetNodeB == null) {
                        str = "  null: " + aHETemplateItemK.getIdentifier();
                    } else {
                        str = " not null: " + aHETemplateItemK.getIdentifier();
                    }
                    sb2.append(str);
                    fVar.g("AHEBatchHotLoad", sb2.toString());
                }
                if (aHEWidgetNodeB == null) {
                    b5.b.a(" cache widgetTree == null");
                    long jNanoTime = System.nanoTime();
                    aHEWidgetNodeB = this.f5240d.a(aHETemplateItemK, aHERuntimeContextB, this.f5243g);
                    if (aHEWidgetNodeB == null) {
                        b5.b.a(" load widgetTree == null");
                        aHERuntimeContext.f().f5156c.add(new h.a("Pipeline_Render", "Pipeline_Stage_Get_Template_Widget", 400012));
                    }
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    AHEAppMonitor.l(3, this.f4913b, "Template", "Pipeline_Stage_Load_Binary", aHETemplateItemK, AHEAppMonitor.c(jNanoTime2), jNanoTime2);
                    if (aHEWidgetNodeB != null) {
                        aHEWidgetNodeB.setStatFlag(1);
                        if (z10) {
                            m5.c.d().e(this.f4913b, aHETemplateItemK, aHEWidgetNodeB);
                        } else {
                            m5.h.e().f(this.f4913b, aHETemplateItemK, aHEWidgetNodeB);
                        }
                    }
                }
                if (aHEWidgetNodeB == null && aHERuntimeContext.f() != null && aHERuntimeContext.f().f5156c != null && aHERuntimeContextB.f() != null && aHERuntimeContextB.f().f5156c != null) {
                    aHERuntimeContext.f().f5156c.addAll(aHERuntimeContextB.f().f5156c);
                }
                return aHEWidgetNodeB;
            }
            return null;
        }
    }

    public final boolean k(AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-664617464")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-664617464", new Object[]{this, aHETemplateItem})).booleanValue();
        }
        if (AHEngine.y() && m5.a.b().c(aHETemplateItem.name) != null) {
            return true;
        }
        long jNanoTime = System.nanoTime();
        boolean zN = m5.g.h().n(aHETemplateItem, this.f4913b);
        n("Template_Exist", this.f4913b, aHETemplateItem, System.nanoTime() - jNanoTime);
        return zN;
    }

    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996673545")) {
            iSurgeon.surgeon$dispatch("996673545", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5242f.c(i10);
        }
    }

    public final List<AHETemplateItem> m(List<AHETemplateItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1702344381")) {
            return (List) iSurgeon.surgeon$dispatch("1702344381", new Object[]{this, list});
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return null;
        }
        return this.f5241e.g(this.f4913b, i(list).f5249a, new c());
    }

    public final void n(String str, String str2, AHETemplateItem aHETemplateItem, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309666922")) {
            iSurgeon.surgeon$dispatch("-309666922", new Object[]{this, str, str2, aHETemplateItem, Long.valueOf(j10)});
        } else {
            AHEAppMonitor.l(2, str2, "Template", str, aHETemplateItem, AHEAppMonitor.c(j10), j10);
        }
    }
}
