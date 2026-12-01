package sm0;

import com.aliexpress.module.cointask.account.data.RefreshReason;
import com.aliexpress.module.cointask.account.data.RefreshResult;
import com.aliexpress.module.cointask.account.model.CoinAccountModel;
import com.aliexpress.module.cointask.account.model.DataStatus;
import com.aliexpress.service.utils.l;
import com.facebook.u;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xm0.a f68371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wm0.c f68372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f68373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rm0.b f68374d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f68378h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f68381k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f68375e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f68376f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f68377g = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f68379i = "anonymous";

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f68382a;

        public a(d dVar) {
            this.f68382a = dVar;
        }
    }

    public interface b {
        void onComplete();
    }

    public interface c {
        void a(String str);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f68384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f68385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f68386c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f68387d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f68388e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f68389f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList f68390g = new ArrayList();

        public d(String str, long j12, String str2) {
            this.f68384a = str;
            this.f68385b = j12;
            this.f68386c = str2;
        }
    }

    /* JADX INFO: renamed from: sm0.e$e, reason: collision with other inner class name */
    public static final class C0928e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f68391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f68392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f68393c;

        public C0928e(b bVar) {
            this.f68391a = bVar;
        }

        public final synchronized void a() {
            this.f68392b = true;
        }

        public final synchronized boolean b() {
            if (!this.f68392b && !this.f68393c) {
                this.f68393c = true;
                return true;
            }
            return false;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f68394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f68395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f68396c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Long f68397d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f68398e;

        public f(String str, String str2, long j12, Long l12, String str3) {
            this.f68394a = str;
            this.f68395b = str2;
            this.f68396c = j12;
            this.f68397d = l12;
            this.f68398e = str3;
        }
    }

    public interface g {
        void a(f fVar);
    }

    public interface h {
        void a(boolean z12);
    }

    public e(xm0.a aVar, wm0.c cVar, u uVar, rm0.b bVar) {
        this.f68371a = aVar;
        this.f68372b = cVar;
        this.f68373c = uVar;
        this.f68374d = bVar;
    }

    public static void a(e eVar, d dVar, CoinAccountModel coinAccountModel, String str) {
        ArrayList arrayList;
        RefreshResult refreshResult;
        d dVar2;
        String str2;
        synchronized (eVar) {
            try {
                if (eVar.f68381k == dVar && dVar.f68385b == eVar.f68378h && dVar.f68384a.equals(eVar.f68379i)) {
                    dVar2 = dVar.f68389f;
                    eVar.f68381k = dVar2;
                    arrayList = new ArrayList(dVar.f68390g);
                    if (coinAccountModel != null) {
                        CoinAccountModel coinAccountModelWithGrantAvailableTime = coinAccountModel.coinGrantAvailableTimeMs != null ? coinAccountModel : coinAccountModel.withGrantAvailableTime(eVar.f68371a.b().coinGrantAvailableTimeMs);
                        xm0.a aVar = eVar.f68371a;
                        eVar.f68373c.getClass();
                        aVar.c(coinAccountModelWithGrantAvailableTime, System.currentTimeMillis());
                        eVar.f68380j = true;
                        refreshResult = RefreshResult.SUCCESS;
                    } else {
                        CoinAccountModel coinAccountModelB = eVar.f68371a.b();
                        xm0.a aVar2 = eVar.f68371a;
                        CoinAccountModel coinAccountModelWithStatus = coinAccountModelB.withStatus(DataStatus.ERROR, str);
                        eVar.f68373c.getClass();
                        aVar2.c(coinAccountModelWithStatus, System.currentTimeMillis());
                        refreshResult = RefreshResult.FAILURE;
                    }
                } else {
                    arrayList = new ArrayList(dVar.f68390g);
                    refreshResult = RefreshResult.CANCELLED_ACCOUNT_CHANGED;
                    dVar2 = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        RefreshResult refreshResult2 = RefreshResult.SUCCESS;
        if (refreshResult == refreshResult2) {
            StringBuilder sb2 = new StringBuilder("refresh finished -> SUCCESS grantRefresh=");
            sb2.append(dVar.f68387d);
            sb2.append(" hasBalance=");
            sb2.append((coinAccountModel == null || coinAccountModel.coinBalance == null) ? false : true);
            sb2.append(" hasAmountText=");
            sb2.append((coinAccountModel == null || (str2 = coinAccountModel.amountText) == null || str2.length() <= 0) ? false : true);
            sb2.append(" redDot=");
            sb2.append(coinAccountModel != null ? coinAccountModel.showRedDot : null);
            ol.g.a(sb2.toString());
        } else {
            StringBuilder sb3 = new StringBuilder("refresh finished -> ");
            sb3.append(refreshResult);
            sb3.append(" hasError=");
            sb3.append(str != null && str.length() > 0);
            ol.g.a(sb3.toString());
        }
        if (refreshResult == refreshResult2 && dVar.f68387d) {
            String str3 = dVar.f68388e;
            CopyOnWriteArrayList copyOnWriteArrayList = eVar.f68375e;
            if (!copyOnWriteArrayList.isEmpty()) {
                ol.g.a("grant refresh landed -> notify " + copyOnWriteArrayList.size() + " listener(s)");
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((c) it.next()).a(str3);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        d(arrayList, refreshResult);
        if (dVar2 == null || !eVar.f(dVar2)) {
            return;
        }
        ol.g.a("starting queued grant refresh");
        eVar.e(dVar2);
    }

    public static void d(ArrayList arrayList, RefreshResult refreshResult) {
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0928e c0928e = (C0928e) it.next();
            if (c0928e.f68391a != null && c0928e.b()) {
                c0928e.f68391a.onComplete();
            }
        }
    }

    public final synchronized String b() {
        return this.f68379i;
    }

    public final void c(String str) {
        ArrayList arrayList;
        synchronized (this) {
            this.f68378h++;
            this.f68379i = str;
            this.f68380j = "anonymous".equals(str);
            d dVar = this.f68381k;
            if (dVar != null) {
                arrayList = new ArrayList(dVar.f68390g);
                while (true) {
                    dVar = dVar.f68389f;
                    if (dVar == null) {
                        break;
                    } else {
                        arrayList.addAll(dVar.f68390g);
                    }
                }
            } else {
                arrayList = null;
            }
            this.f68381k = null;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("session changed anonymous=");
            sb2.append("anonymous".equals(str));
            sb2.append(" cancelledInFlightCount=");
            sb2.append(arrayList == null ? 0 : arrayList.size());
            ol.g.a(sb2.toString());
        }
        xm0.a aVar = this.f68371a;
        this.f68373c.getClass();
        aVar.a(System.currentTimeMillis());
        d(arrayList, RefreshResult.CANCELLED_ACCOUNT_CHANGED);
        boolean zEquals = "anonymous".equals(str);
        CopyOnWriteArrayList copyOnWriteArrayList = this.f68377g;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        ol.g.a("session changed -> notify " + copyOnWriteArrayList.size() + " listener(s), anonymous=" + zEquals);
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                ((h) it.next()).a(zEquals);
            } catch (Throwable unused) {
            }
        }
    }

    public final void e(d dVar) {
        String str = dVar.f68384a;
        String str2 = dVar.f68386c;
        a aVar = new a(dVar);
        this.f68372b.getClass();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        try {
            wm0.a aVar2 = new wm0.a("queryCoinNotDrawCount", "mtop.aliexpress.coin.not.draw.count.query", "1.0", "GET");
            aVar2.putRequest("newVersion", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            if (str2 != null && str2.length() > 0) {
                aVar2.putRequest("source", str2);
            }
            aVar2.asyncRequest(new wm0.b(str, atomicBoolean, aVar));
        } catch (Throwable th2) {
            l.c("CoinAccountRepo", "asyncRequest threw: " + th2.getClass().getSimpleName() + ": " + th2.getMessage(), new Object[0]);
            wm0.c.a("ACCOUNT_REQUEST_FAILED", atomicBoolean, aVar);
        }
    }

    public final synchronized boolean f(d dVar) {
        return this.f68381k == dVar && dVar.f68385b == this.f68378h && dVar.f68384a.equals(this.f68379i);
    }

    public final C0928e g(final RefreshReason refreshReason, final String str, final String str2, b bVar) {
        final C0928e c0928e = new C0928e(bVar);
        this.f68374d.a(new Runnable() { // from class: sm0.a
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f68358a;
                RefreshReason refreshReason2 = refreshReason;
                String str3 = str;
                String str4 = str2;
                e.C0928e c0928e2 = c0928e;
                synchronized (eVar) {
                    try {
                        if (refreshReason2 == RefreshReason.PAGE_ENTER && eVar.f68380j && eVar.f68381k == null) {
                            g.a("refresh " + refreshReason2 + " -> CACHE_HIT (session cache valid, no request)");
                            if (c0928e2.f68391a != null && c0928e2.b()) {
                                e.b bVar2 = c0928e2.f68391a;
                                RefreshResult refreshResult = RefreshResult.SUCCESS;
                                bVar2.onComplete();
                            }
                            return;
                        }
                        e.d dVar = eVar.f68381k;
                        boolean z12 = true;
                        if (dVar != null && dVar.f68384a.equals(eVar.f68379i)) {
                            e.d dVar2 = eVar.f68381k;
                            long j12 = dVar2.f68385b;
                            long j13 = eVar.f68378h;
                            if (j12 == j13) {
                                if (refreshReason2 == RefreshReason.GRANT_SUCCEEDED) {
                                    if (dVar2.f68389f == null) {
                                        dVar2.f68389f = new e.d(eVar.f68379i, j13, str3);
                                        e.d dVar3 = eVar.f68381k.f68389f;
                                        dVar3.f68387d = true;
                                        dVar3.f68388e = str4;
                                    }
                                    eVar.f68381k.f68389f.f68390g.add(c0928e2);
                                    g.a("refresh " + refreshReason2 + " -> queued after inflight request");
                                } else {
                                    dVar2.f68390g.add(c0928e2);
                                    g.a("refresh " + refreshReason2 + " -> merged into inflight request");
                                }
                                return;
                            }
                        }
                        e.d dVar4 = new e.d(eVar.f68379i, eVar.f68378h, str3);
                        boolean z13 = refreshReason2 == RefreshReason.GRANT_SUCCEEDED;
                        dVar4.f68387d = z13;
                        dVar4.f68388e = z13 ? str4 : null;
                        dVar4.f68390g.add(c0928e2);
                        eVar.f68381k = dVar4;
                        StringBuilder sb2 = new StringBuilder("refresh ");
                        sb2.append(refreshReason2);
                        sb2.append(" -> REQUEST grantRefresh=");
                        sb2.append(dVar4.f68387d);
                        sb2.append(" hasSource=");
                        sb2.append(str3 != null && str3.length() > 0);
                        sb2.append(" hasGrantBizCode=");
                        if (str4 == null || str4.length() <= 0) {
                            z12 = false;
                        }
                        sb2.append(z12);
                        sb2.append(" listenerCount=");
                        sb2.append(dVar4.f68390g.size());
                        g.a(sb2.toString());
                        eVar.e(dVar4);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
        return c0928e;
    }

    public final synchronized long h() {
        return this.f68378h;
    }
}
