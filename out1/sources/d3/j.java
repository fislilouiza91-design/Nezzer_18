package d3;

import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import aq0.a0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedPreferences f12732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static CopyOnWriteArraySet<String> f12733c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f12731a = new AtomicInteger(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f12734d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f12735e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f12736f = new c();

    public static class a implements anet.channel.strategy.g {
        @Override // anet.channel.strategy.g
        public final void a(anet.channel.strategy.q.g gVar) {
            int i10 = 0;
            if (anet.channel.b.k1()) {
                anet.channel.strategy.q.d[] dVarArr = gVar.f4137c;
                if (dVarArr == null || dVarArr.length == 0) {
                    return;
                }
                while (i10 < dVarArr.length) {
                    String str = dVarArr[i10].f4105a;
                    if (anet.channel.b.A(str) || j.f12733c.contains(str)) {
                        if (!j.f12733c.contains(str)) {
                            j.f12733c.add(str);
                            SharedPreferences.Editor editorEdit = j.f12732b.edit();
                            editorEdit.putStringSet("http_detector_host", j.f12733c);
                            editorEdit.apply();
                        }
                        j.c(str);
                    }
                    i10++;
                }
                return;
            }
            anet.channel.strategy.q.e[] eVarArr = gVar.f4136b;
            if (eVarArr == null || eVarArr.length == 0) {
                return;
            }
            while (i10 < eVarArr.length) {
                String str2 = eVarArr[i10].f4117a;
                if (anet.channel.b.A(str2) || j.f12733c.contains(str2)) {
                    if (!j.f12733c.contains(str2)) {
                        j.f12733c.add(str2);
                        SharedPreferences.Editor editorEdit2 = j.f12732b.edit();
                        editorEdit2.putStringSet("http_detector_host", j.f12733c);
                        editorEdit2.apply();
                    }
                    j.c(str2);
                }
                i10++;
            }
        }
    }

    public static class b implements anet.channel.strategy.e {
        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            return "https".equals(dVar.getProtocol().protocol) && dVar.getIpSource() == 0;
        }
    }

    public static class c implements anet.channel.strategy.e {
        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            return "http".equals(dVar.getProtocol().protocol) && dVar.getIpSource() == 0;
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12737a;

        public d(String str) {
            this.f12737a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            anet.channel.strategy.f fVarA = anet.channel.strategy.n.a();
            b bVar = j.f12735e;
            String str = this.f12737a;
            List<anet.channel.strategy.d> listE = fVarA.e(str, bVar);
            List<anet.channel.strategy.d> listE2 = anet.channel.strategy.n.a().e(str, j.f12736f);
            if (listE == null || listE.size() <= 0) {
                ALog.e("awcn.HttpStrategyDetector", "the https strategy list is empty!", null, new Object[0]);
            } else {
                j.a(str, listE, true);
            }
            if (listE2 == null || listE2.size() <= 0) {
                ALog.e("awcn.HttpStrategyDetector", "the http strategy list is empty!", null, new Object[0]);
            } else {
                j.a(str, listE2, false);
            }
        }
    }

    public static void a(String str, List list, boolean z10) {
        ALog.e("awcn.HttpStrategyDetector", "startHttpDetect", null, "isSSL ", Boolean.valueOf(z10), "host", str);
        anet.channel.strategy.d dVar = (anet.channel.strategy.d) list.remove(0);
        if (dVar.getStatus() != -1) {
            ALog.e("awcn.HttpStrategyDetector", "this strategy has detected!", null, new Object[0]);
            if (dVar.getStatus() == 1) {
                SessionCenter.getInstance().get(a0.b(new StringBuilder(), z10 ? "https://" : "http://", str), ConnType.TypeLevel.HTTP, 0L);
                return;
            }
            return;
        }
        anet.channel.session.i iVar = new anet.channel.session.i(anet.channel.g.d(), new e3.a(a0.b(new StringBuilder(), z10 ? "https://" : "http://", str), a8.a.c(f12731a, new StringBuilder("HttpDetect")), dVar));
        iVar.registerEventcb(768, new k(str, dVar, z10, list));
        iVar.mSessionStat.isCommitted = true;
        iVar.connect();
    }

    public static void b() {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = f12733c;
        if (copyOnWriteArraySet == null || copyOnWriteArraySet.size() <= 0) {
            return;
        }
        Iterator<String> it = f12733c.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    public static void c(String str) {
        if (!anet.channel.b.t0()) {
            ALog.e("awcn.HttpStrategyDetector", "isHttpDetectEnable is false!", null, new Object[0]);
            return;
        }
        if (!NetworkStatusHelper.d()) {
            ALog.e("awcn.HttpStrategyDetector", "network is not connected!", null, new Object[0]);
        } else if (TextUtils.isEmpty(str)) {
            ALog.e("awcn.HttpStrategyDetector", "host is null !", null, new Object[0]);
        } else {
            t3.b.c(new d(str));
        }
    }
}
