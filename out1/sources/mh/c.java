package mh;

import anet.channel.strategy.n;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import oh.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f14745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f14746e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14744c = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14747f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14748g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14742a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f14743b = new HashSet();

    public class a implements Comparator<mh.b> {
        @Override // java.util.Comparator
        public final int compare(mh.b bVar, mh.b bVar2) {
            return bVar.f14741b - bVar2.f14741b;
        }
    }

    public class b implements anet.channel.strategy.e {
        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            return dVar.getIpType() == 0 && dVar.getIpSource() == 0 && dVar.getPort() == 443;
        }
    }

    public c() {
        this.f14745d = null;
        this.f14746e = null;
        this.f14745d = new a();
        this.f14746e = new b();
    }

    public static void b(List list) {
        if (ph.e.f15322a) {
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
        boolean z10;
        List<anet.channel.strategy.d> listE = n.a().e(i.d().f15119a.f15114a, this.f14746e);
        b(listE);
        HashSet hashSet = this.f14743b;
        ArrayList arrayList = this.f14742a;
        if (listE == null || listE.size() == 0) {
            arrayList.clear();
            hashSet.clear();
            f.a().f14756d = 0;
            return;
        }
        if (arrayList.size() != listE.size()) {
            z10 = true;
            break;
        }
        Iterator<anet.channel.strategy.d> it = listE.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains(it.next().getIp())) {
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        ph.e.f("SipStrategyList", "shouldRefreshList", Boolean.valueOf(z10));
        if (z10) {
            arrayList.clear();
            hashSet.clear();
            f.a().f14756d = listE.size();
            for (anet.channel.strategy.d dVar : listE) {
                String ip = dVar.getIp();
                dVar.getPort();
                mh.b bVar = new mh.b();
                bVar.f14740a = ip;
                bVar.f14741b = 0;
                arrayList.add(bVar);
                hashSet.add(ip);
            }
        }
    }
}
