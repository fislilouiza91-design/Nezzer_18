package mh;

import anet.channel.strategy.n;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import oh.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f61828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f61829e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f61827c = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61830f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f61831g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f61825a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f61826b = new HashSet();

    public class a implements Comparator<mh.b> {
        @Override // java.util.Comparator
        public final int compare(mh.b bVar, mh.b bVar2) {
            return bVar.f61824b - bVar2.f61824b;
        }
    }

    public class b implements anet.channel.strategy.e {
        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            return dVar.getIpType() == 0 && dVar.getIpSource() == 0 && dVar.getPort() == 443;
        }
    }

    public c() {
        this.f61828d = null;
        this.f61829e = null;
        this.f61828d = new a();
        this.f61829e = new b();
    }

    public static void b(List list) {
        if (ph.e.f65685a) {
            if (list == null || list.size() == 0) {
                ph.e.f("SipStrategyList", "connStrategyList is Empty");
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                anet.channel.strategy.d dVar = (anet.channel.strategy.d) it.next();
                ph.e.f("SipStrategyList", "ip", dVar.getIp(), "port", Integer.valueOf(dVar.getPort()), "IpType", Integer.valueOf(dVar.getIpType()), "IpSource", Integer.valueOf(dVar.getIpSource()));
            }
        }
    }

    public final void a() {
        boolean z12;
        List<anet.channel.strategy.d> listE = n.a().e(i.d().f64254a.f64249a, this.f61829e);
        b(listE);
        HashSet hashSet = this.f61826b;
        ArrayList arrayList = this.f61825a;
        if (listE == null || listE.size() == 0) {
            arrayList.clear();
            hashSet.clear();
            f.a().f61839d = 0;
            return;
        }
        if (arrayList.size() != listE.size()) {
            z12 = true;
            break;
        }
        Iterator<anet.channel.strategy.d> it = listE.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains(it.next().getIp())) {
                    z12 = true;
                    break;
                }
            } else {
                z12 = false;
                break;
            }
        }
        ph.e.f("SipStrategyList", "shouldRefreshList", Boolean.valueOf(z12));
        if (z12) {
            arrayList.clear();
            hashSet.clear();
            f.a().f61839d = listE.size();
            for (anet.channel.strategy.d dVar : listE) {
                String ip2 = dVar.getIp();
                dVar.getPort();
                mh.b bVar = new mh.b();
                bVar.f61823a = ip2;
                bVar.f61824b = 0;
                arrayList.add(bVar);
                hashSet.add(ip2);
            }
        }
    }
}
