package d5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12786e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12785d = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<d5.b>> f12782a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<j6.b>> f12783b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<Object>> f12784c = new CopyOnWriteArrayList<>();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f12787a = new e();
    }

    public interface b {
        void a();
    }

    public e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-516109699")) {
            iSurgeon.surgeon$dispatch("-516109699", new Object[]{this});
        } else {
            s5.c.q().scheduleAtFixedRate(new d(this), 0L, 50, TimeUnit.MILLISECONDS);
        }
    }

    public static void a(e eVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943666425")) {
            iSurgeon.surgeon$dispatch("1943666425", new Object[]{eVar});
            return;
        }
        while (true) {
            CopyOnWriteArrayList<WeakReference<d5.b>> copyOnWriteArrayList = eVar.f12782a;
            if (i10 >= copyOnWriteArrayList.size()) {
                return;
            }
            d5.b bVar = copyOnWriteArrayList.get(i10).get();
            if (bVar != null) {
                bVar.a();
                i10++;
            } else {
                copyOnWriteArrayList.remove(i10);
            }
        }
    }

    public static void b(e eVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176641383")) {
            iSurgeon.surgeon$dispatch("1176641383", new Object[]{eVar});
            return;
        }
        while (true) {
            CopyOnWriteArrayList<WeakReference<j6.b>> copyOnWriteArrayList = eVar.f12783b;
            if (i10 >= copyOnWriteArrayList.size()) {
                return;
            }
            j6.b bVar = copyOnWriteArrayList.get(i10).get();
            if (bVar != null) {
                bVar.a();
                i10++;
            } else {
                copyOnWriteArrayList.remove(i10);
            }
        }
    }

    public static void c(e eVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-813178439")) {
            iSurgeon.surgeon$dispatch("-813178439", new Object[]{eVar});
            return;
        }
        while (true) {
            CopyOnWriteArrayList<WeakReference<Object>> copyOnWriteArrayList = eVar.f12784c;
            if (i10 >= copyOnWriteArrayList.size()) {
                return;
            }
            b bVar = (b) copyOnWriteArrayList.get(i10).get();
            if (bVar != null) {
                bVar.a();
                i10++;
            } else {
                copyOnWriteArrayList.remove(i10);
            }
        }
    }

    public static e d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1072759851") ? (e) iSurgeon.surgeon$dispatch("-1072759851", new Object[0]) : a.f12787a;
    }

    public final void e(j6.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938214247")) {
            iSurgeon.surgeon$dispatch("-938214247", new Object[]{this, bVar});
        } else {
            this.f12783b.add(new WeakReference<>(bVar));
        }
    }

    public final void f(d5.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1717459843")) {
            iSurgeon.surgeon$dispatch("-1717459843", new Object[]{this, bVar});
        } else if (bVar != null) {
            this.f12782a.add(new WeakReference<>(bVar));
        }
    }

    public final void g(d5.b bVar) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1960596778")) {
            iSurgeon.surgeon$dispatch("-1960596778", new Object[]{this, bVar});
            return;
        }
        if (bVar == null) {
            return;
        }
        while (true) {
            CopyOnWriteArrayList<WeakReference<d5.b>> copyOnWriteArrayList = this.f12782a;
            if (i10 >= copyOnWriteArrayList.size()) {
                return;
            }
            if (copyOnWriteArrayList.get(i10).get() == bVar) {
                copyOnWriteArrayList.remove(i10);
                return;
            }
            i10++;
        }
    }
}
