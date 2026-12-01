package o5;

import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.l0;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f15012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.c f15014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CopyOnWriteArrayList f15015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f15016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f15017f;

    public class a implements c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f15018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f15019b;

        public a(d dVar, long j10) {
            this.f15018a = dVar;
            this.f15019b = j10;
        }

        @Override // o5.c.a
        public final void a(AHETemplateItem aHETemplateItem, HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1425818048")) {
                iSurgeon.surgeon$dispatch("-1425818048", new Object[]{this, aHETemplateItem, map});
                return;
            }
            b bVar = b.this;
            c.a(bVar.f15017f, aHETemplateItem);
            d dVar = this.f15018a;
            dVar.f15025b = true;
            dVar.f15024a = aHETemplateItem;
            long jNanoTime = System.nanoTime() - this.f15019b;
            c.b(true, jNanoTime, map);
            c.c(bVar.f15017f, bVar.f15013b, aHETemplateItem, jNanoTime, map);
            bVar.f15015d.add(aHETemplateItem);
            bVar.f15016e.countDown();
            if (m4.a.f()) {
                AHEAppMonitor.f(map);
            }
        }

        @Override // o5.c.a
        public final void b(f0<AHETemplateItem> f0Var, HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1917285171")) {
                iSurgeon.surgeon$dispatch("-1917285171", new Object[]{this, f0Var, map});
                return;
            }
            b bVar = b.this;
            AHETemplateItem aHETemplateItem = f0Var.f5124a;
            c cVar = bVar.f15017f;
            c.a(cVar, aHETemplateItem);
            d dVar = this.f15018a;
            dVar.f15025b = false;
            dVar.f15024a = f0Var.f5124a;
            long jNanoTime = System.nanoTime() - this.f15019b;
            c.b(false, jNanoTime, map);
            c.c(bVar.f15017f, bVar.f15013b, dVar.f15024a, jNanoTime, map);
            c.d(cVar, f0Var.a());
            bVar.f15016e.countDown();
            if (m4.a.f()) {
                AHEAppMonitor.f(map);
            }
        }
    }

    public b(c cVar, ArrayList arrayList, String str, l0.c cVar2, CopyOnWriteArrayList copyOnWriteArrayList, CountDownLatch countDownLatch) {
        this.f15017f = cVar;
        this.f15012a = arrayList;
        this.f15013b = str;
        this.f15014c = cVar2;
        this.f15015d = copyOnWriteArrayList;
        this.f15016e = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355932054")) {
            iSurgeon.surgeon$dispatch("355932054", new Object[]{this});
            return;
        }
        Iterator it = this.f15012a.iterator();
        while (it.hasNext()) {
            c.e(this.f15017f, this.f15013b, (AHETemplateItem) it.next(), this.f15014c, new a(new d(), System.nanoTime()));
        }
    }
}
