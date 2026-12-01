package x51;

import android.content.ContextWrapper;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f72813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f72814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f72815c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue<C1058b> f72816d = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f72817e;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1690945152")) {
                iSurgeon.surgeon$dispatch("1690945152", new Object[]{this});
            } else {
                b.this.i();
            }
        }
    }

    /* JADX INFO: renamed from: x51.b$b, reason: collision with other inner class name */
    public static class C1058b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f72819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f72820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f72821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f72822d;

        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1386424234") ? (String) iSurgeon.surgeon$dispatch("1386424234", new Object[]{this}) : this.f72819a;
        }

        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1466902646") ? (String) iSurgeon.surgeon$dispatch("-1466902646", new Object[]{this}) : this.f72820b;
        }

        public final byte[] c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1635080665") ? (byte[]) iSurgeon.surgeon$dispatch("1635080665", new Object[]{this}) : this.f72821c;
        }
    }

    public b(ContextWrapper contextWrapper) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        this.f72817e = scheduledThreadPoolExecutor;
        c cVar = new c();
        cVar.f72823a = 0;
        cVar.f72824b = new HashMap();
        cVar.f72823a = 5;
        this.f72813a = cVar;
        e eVar = new e();
        eVar.f72829a = null;
        if (!TextUtils.isEmpty(cVar.f())) {
            eVar.f72829a = e.b.h(contextWrapper, cVar.f());
        } else if (cVar.g() != null) {
            e.a aVar = new e.a(contextWrapper);
            aVar.f72830a = cVar;
            eVar.f72829a = e.b.f(aVar);
        } else {
            eVar.f72829a = e.b.f(contextWrapper);
        }
        this.f72814b = eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056131901")) {
            iSurgeon.surgeon$dispatch("2056131901", new Object[]{this});
        } else {
            scheduledThreadPoolExecutor.scheduleWithFixedDelay(new x51.a(this), 5L, 5L, TimeUnit.MINUTES);
        }
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776994151")) {
            iSurgeon.surgeon$dispatch("-1776994151", new Object[]{this});
        } else {
            this.f72817e.execute(new a());
        }
    }

    public final C1058b b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "558807730") ? (C1058b) iSurgeon.surgeon$dispatch("558807730", new Object[]{this, str}) : c("default", str);
    }

    public final C1058b c(String str, String str2) throws Throwable {
        c.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729118312")) {
            return (C1058b) iSurgeon.surgeon$dispatch("1729118312", new Object[]{this, str, str2});
        }
        ConcurrentLinkedQueue<C1058b> concurrentLinkedQueue = this.f72816d;
        if (concurrentLinkedQueue.size() > 0) {
            for (C1058b c1058b : concurrentLinkedQueue) {
                if (TextUtils.equals(str, c1058b.a()) && TextUtils.equals(str2, c1058b.b())) {
                    return c1058b;
                }
            }
        }
        C1058b c1058bA = this.f72814b.a(str, str2);
        if (c1058bA == null) {
            return null;
        }
        c cVar = this.f72813a;
        if (cVar.h() > 0 && (System.currentTimeMillis() - c1058bA.f72822d) / 1000 > cVar.h()) {
            return null;
        }
        Map<String, c.a> mapD = cVar.d();
        if (mapD == null || (aVar = mapD.get(str)) == null || !aVar.f72827c || (System.currentTimeMillis() - c1058bA.f72822d) / 1000 <= aVar.f72826b) {
            return c1058bA;
        }
        return null;
    }

    public final c d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "470100636") ? (c) iSurgeon.surgeon$dispatch("470100636", new Object[]{this}) : this.f72813a;
    }

    public final C1058b e(String str, String str2, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423050682")) {
            return (C1058b) iSurgeon.surgeon$dispatch("1423050682", new Object[]{this, str, str2, bArr});
        }
        C1058b c1058b = new C1058b();
        c1058b.f72819a = str;
        c1058b.f72820b = str2;
        c1058b.f72821c = bArr;
        c1058b.f72822d = System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-635987512")) {
            return (C1058b) iSurgeon2.surgeon$dispatch("-635987512", new Object[]{this, c1058b});
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1747907893")) {
            iSurgeon3.surgeon$dispatch("-1747907893", new Object[]{this, c1058b});
        } else if (c1058b.a() != null && c1058b.b() != null) {
            Iterator<C1058b> it = this.f72816d.iterator();
            while (it.hasNext()) {
                C1058b next = it.next();
                if (TextUtils.equals(c1058b.f72819a, next.a()) && TextUtils.equals(c1058b.f72820b, next.b())) {
                    it.remove();
                }
            }
        }
        this.f72816d.add(c1058b);
        this.f72815c = System.currentTimeMillis();
        if (this.f72816d.size() > this.f72813a.e()) {
            Iterator<C1058b> it2 = this.f72816d.iterator();
            ArrayList arrayList = new ArrayList();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            this.f72814b.c(arrayList);
            this.f72816d.removeAll(arrayList);
        }
        return c1058b;
    }

    public final void f(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333777980")) {
        } else {
            e("default", str, bArr);
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1706689453")) {
            iSurgeon.surgeon$dispatch("-1706689453", new Object[]{this, "DnsDispatcher_server_dns"});
        } else {
            h("default", "DnsDispatcher_server_dns");
        }
    }

    public final void h(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547818845")) {
            iSurgeon.surgeon$dispatch("1547818845", new Object[]{this, str, str2});
            return;
        }
        ConcurrentLinkedQueue<C1058b> concurrentLinkedQueue = this.f72816d;
        if (concurrentLinkedQueue.size() > 0) {
            Iterator<C1058b> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                C1058b next = it.next();
                if (TextUtils.equals(str, next.a()) && TextUtils.equals(str2, next.b())) {
                    it.remove();
                }
            }
        }
        this.f72814b.d(str, str2);
    }

    public final synchronized void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619702897")) {
            iSurgeon.surgeon$dispatch("619702897", new Object[]{this});
            return;
        }
        if (this.f72816d.size() > 0) {
            Iterator<C1058b> it = this.f72816d.iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            this.f72816d.removeAll(arrayList);
            this.f72814b.c(arrayList);
        }
    }
}
