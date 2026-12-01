package nh;

import com.alibaba.analytics.core.model.Log;
import com.aliexpress.android.aesearch.category.module.categorynav.d;
import com.twitter.sdk.android.core.models.e;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import ph.o;
import ph.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements q.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f14890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f14891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f14892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f14893i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f14894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList f14895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<nh.a> f14896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f14897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f14898e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b.this.d();
        }
    }

    /* JADX INFO: renamed from: nh.b$b, reason: collision with other inner class name */
    public class RunnableC0167b implements Runnable {
        public RunnableC0167b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ph.e.d();
            b bVar = b.this;
            ph.e.d();
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, -3);
            long timeInMillis = calendar.getTimeInMillis();
            e eVar = bVar.f14894a;
            String strValueOf = String.valueOf(timeInMillis);
            synchronized (eVar) {
                ph.e.d();
                fh.c.E.f13375r.e(Log.class, "time< ?", new String[]{strValueOf});
            }
            int iA = b.this.f14894a.a();
            if (iA > 9000) {
                b.a(b.this, iA);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ph.e.f("LogStoreMgr", "CleanLogTask");
            b bVar = b.this;
            int iA = bVar.f14894a.a();
            if (iA > 9000) {
                b.a(bVar, iA);
            }
        }
    }

    static {
        b bVar = new b();
        bVar.f14895b = new CopyOnWriteArrayList();
        bVar.f14896c = d.b();
        bVar.f14897d = null;
        bVar.f14898e = bVar.new a();
        fh.c cVar = fh.c.E;
        bVar.f14894a = new e();
        o oVarB = o.b();
        RunnableC0167b runnableC0167b = bVar.new RunnableC0167b();
        oVarB.getClass();
        o.d(runnableC0167b);
        List<q.a> list = q.f15341b;
        if (!list.contains(bVar)) {
            list.add(bVar);
        }
        f14890f = bVar;
        f14891g = 0;
        f14892h = new Object();
        f14893i = new Object();
    }

    public static void a(b bVar, int i10) {
        int iE;
        if (i10 > 9000) {
            int i11 = i10 - 8000;
            synchronized (bVar.f14894a) {
                ph.e.d();
                fh.c cVar = fh.c.E;
                String strJ = cVar.f13375r.j(Log.class);
                iE = cVar.f13375r.e(Log.class, " _id in ( select _id from " + strJ + "  ORDER BY priority ASC , _id ASC LIMIT " + i11 + " )", null);
            }
        } else {
            bVar.getClass();
            iE = 0;
        }
        ph.e.f("LogStoreMgr", "clearOldLogByCount", Integer.valueOf(iE));
    }

    public final void b(Log log) {
        int size;
        if (ph.e.f15322a) {
            ph.e.j("LogStoreMgr", "Log", log.getContent());
        }
        synchronized (f14893i) {
            this.f14895b.add(log);
            size = this.f14895b.size();
        }
        if (size >= 45 || fh.c.E.k()) {
            o oVarB = o.b();
            a aVar = this.f14898e;
            oVarB.getClass();
            this.f14897d = o.c(null, aVar, 0L);
        } else {
            ScheduledFuture scheduledFuture = this.f14897d;
            if (scheduledFuture == null || scheduledFuture.isDone()) {
                o oVarB2 = o.b();
                ScheduledFuture scheduledFuture2 = this.f14897d;
                a aVar2 = this.f14898e;
                oVarB2.getClass();
                this.f14897d = o.c(scheduledFuture2, aVar2, 5000L);
            }
        }
        synchronized (f14892h) {
            try {
                int i10 = f14891g + 1;
                f14891g = i10;
                if (i10 > 5000) {
                    f14891g = 0;
                    o oVarB3 = o.b();
                    c cVar = new c();
                    oVarB3.getClass();
                    o.d(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int c(List<Log> list) {
        int iF;
        synchronized (this.f14894a) {
            iF = fh.c.E.f13375r.f(list);
        }
        return iF;
    }

    public final void d() {
        ArrayList arrayList;
        try {
            synchronized (f14893i) {
                try {
                    if (this.f14895b.size() > 0) {
                        arrayList = new ArrayList(this.f14895b);
                        this.f14895b.clear();
                    } else {
                        arrayList = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            this.f14894a.b(arrayList);
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                List<nh.a> list = this.f14896c;
                if (i10 >= list.size()) {
                    return;
                }
                nh.a aVar = list.get(i10);
                if (aVar != null) {
                    aVar.a(size, this.f14894a.a());
                }
                i10++;
            }
        } catch (Throwable unused) {
        }
    }

    public final void e(ArrayList arrayList) {
        synchronized (this.f14894a) {
            fh.c.E.f13375r.m(arrayList);
        }
    }

    @Override // ph.q.a
    public final void onBackground() {
        ph.e.f("LogStoreMgr", "onBackground", Boolean.TRUE);
        o oVarB = o.b();
        a aVar = this.f14898e;
        oVarB.getClass();
        this.f14897d = o.c(null, aVar, 0L);
    }

    @Override // ph.q.a
    public final void onForeground() {
    }
}
