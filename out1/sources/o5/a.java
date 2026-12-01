package o5;

import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f15004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f15006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f15008e;

    /* JADX INFO: renamed from: o5.a$a, reason: collision with other inner class name */
    public class C0172a implements c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f15009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f15010b;

        public C0172a(d dVar, long j10) {
            this.f15009a = dVar;
            this.f15010b = j10;
        }

        @Override // o5.c.a
        public final void a(AHETemplateItem aHETemplateItem, HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1375236799")) {
                iSurgeon.surgeon$dispatch("1375236799", new Object[]{this, aHETemplateItem, map});
                return;
            }
            a aVar = a.this;
            c cVar = aVar.f15008e;
            c.a(cVar, aHETemplateItem);
            d dVar = this.f15009a;
            dVar.f15025b = true;
            dVar.f15024a = aHETemplateItem;
            d5.b bVar = cVar.f15022b.get();
            if (bVar != null && aVar.f15007d) {
                bVar.f(dVar);
            }
            long jNanoTime = System.nanoTime() - this.f15010b;
            c.b(true, jNanoTime, map);
            c.c(aVar.f15008e, aVar.f15005b, aHETemplateItem, jNanoTime, map);
            if (m4.a.f()) {
                AHEAppMonitor.f(map);
            }
        }

        @Override // o5.c.a
        public final void b(f0<AHETemplateItem> f0Var, HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1510629900")) {
                iSurgeon.surgeon$dispatch("1510629900", new Object[]{this, f0Var, map});
                return;
            }
            a aVar = a.this;
            AHETemplateItem aHETemplateItem = f0Var.f5124a;
            c cVar = aVar.f15008e;
            c.a(cVar, aHETemplateItem);
            d dVar = this.f15009a;
            dVar.f15025b = false;
            dVar.f15024a = f0Var.f5124a;
            d5.b bVar = cVar.f15022b.get();
            if (bVar != null && aVar.f15007d) {
                bVar.f(dVar);
            }
            long jNanoTime = System.nanoTime() - this.f15010b;
            c.b(false, jNanoTime, map);
            c.c(aVar.f15008e, aVar.f15005b, dVar.f15024a, jNanoTime, map);
            c.d(cVar, f0Var.a());
            if (m4.a.f()) {
                AHEAppMonitor.f(map);
            }
        }
    }

    public a(c cVar, ArrayList arrayList, String str, j jVar, boolean z10) {
        this.f15008e = cVar;
        this.f15004a = arrayList;
        this.f15005b = str;
        this.f15006c = jVar;
        this.f15007d = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131580779")) {
            iSurgeon.surgeon$dispatch("-2131580779", new Object[]{this});
            return;
        }
        Iterator it = this.f15004a.iterator();
        while (it.hasNext()) {
            c.e(this.f15008e, this.f15005b, (AHETemplateItem) it.next(), this.f15006c, new C0172a(new d(), System.nanoTime()));
        }
    }
}
