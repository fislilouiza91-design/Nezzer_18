package d3;

import android.text.TextUtils;
import anet.channel.statist.Ipv6DetectStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d3.a f12742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f12743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f12744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Random f12745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f12746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f12747f;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f12748a;

        /* JADX INFO: renamed from: d3.l$a$a, reason: collision with other inner class name */
        public class C0104a implements e3.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Ipv6DetectStat f12749a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f12750b;

            public C0104a(Ipv6DetectStat ipv6DetectStat, long j10) {
                this.f12749a = ipv6DetectStat;
                this.f12750b = j10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v1 */
            /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // e3.c
            public final void onEvent(anet.channel.k kVar, int i10, e3.b bVar) {
                ?? r10 = i10 == 512 ? 1 : 0;
                this.f12749a.cip = anet.channel.strategy.n.a().m();
                Ipv6DetectStat ipv6DetectStat = this.f12749a;
                ipv6DetectStat.ret = r10;
                ipv6DetectStat.detectTime = System.currentTimeMillis() - this.f12750b;
                ALog.e("awcn.Ipv6Detector", "start ipv6 detect finish.", null, "uniqueId", a.this.f12748a, "isSucc", Boolean.valueOf((boolean) r10));
                l.f12742a.d(a.this.f12748a, r10);
                y2.a.f17057a.commitStat(this.f12749a);
            }
        }

        public a(String str) {
            this.f12748a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String ip;
            String strA = r3.c.a();
            List<anet.channel.strategy.d> listE = anet.channel.strategy.n.a().e(strA, l.f12746e);
            StringBuilder sb2 = new StringBuilder("http://");
            if (listE == null || listE.size() <= 0) {
                String[] strArrC = r3.c.c();
                ip = strArrC.length > 0 ? strArrC[l.f12745d.nextInt(strArrC.length)] : null;
            } else {
                ip = listE.get(0).getIp();
            }
            if (TextUtils.isEmpty(ip)) {
                return;
            }
            sb2.append("[");
            sb2.append(ip);
            sb2.append("]");
            Ipv6DetectStat ipv6DetectStat = new Ipv6DetectStat(strA);
            ipv6DetectStat.ip = ip;
            ipv6DetectStat.detectUrl = sb2.toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ALog.e("awcn.Ipv6Detector", "start ipv6 detect.", null, "url", sb2);
            anet.channel.session.i iVar = new anet.channel.session.i(anet.channel.g.d(), new e3.a(sb2.toString(), a8.a.c(l.f12743b, new StringBuilder("Ipv6Detector-")), null));
            iVar.registerEventcb(768, new C0104a(ipv6DetectStat, jCurrentTimeMillis));
            iVar.connect();
        }
    }

    public static class b implements anet.channel.strategy.e {
        @Override // anet.channel.strategy.e
        public final boolean a(anet.channel.strategy.d dVar) {
            return s3.b.d(dVar.getIp());
        }
    }

    public static class c implements NetworkStatusHelper.b {
        @Override // anet.channel.status.NetworkStatusHelper.b
        public final void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            l.b();
        }
    }

    static {
        new ConcurrentHashMap();
        f12743b = new AtomicInteger(1);
        f12744c = new AtomicBoolean(false);
        f12745d = new Random();
        f12746e = new b();
        f12747f = new c();
    }

    public static int a() {
        if (!anet.channel.b.D0()) {
            return 1;
        }
        boolean z10 = NetworkStatusHelper.f3968a;
        String strC = NetworkStatusHelper.c(anet.channel.status.b.f3974c);
        d3.a aVar = f12742a;
        if (aVar != null) {
            return aVar.a(strC);
        }
        return -1;
    }

    public static void b() {
        if (!anet.channel.b.D0()) {
            ALog.e("awcn.Ipv6Detector", "ipv6 detect is disable.", null, new Object[0]);
            return;
        }
        if (!NetworkStatusHelper.d()) {
            ALog.e("awcn.Ipv6Detector", "network is not connected.", null, new Object[0]);
            return;
        }
        if (anet.channel.status.b.f3974c != NetworkStatusHelper.NetworkStatus.WIFI) {
            ALog.e("awcn.Ipv6Detector", "current network is not wifi.", null, new Object[0]);
            return;
        }
        if (u3.j.f() != 3) {
            ALog.e("awcn.Ipv6Detector", "ip stack is not dual-stack.", null, new Object[0]);
            return;
        }
        String strC = NetworkStatusHelper.c(anet.channel.status.b.f3974c);
        if (f12742a == null) {
            f12742a = new d3.a();
        }
        if (f12742a.b(strC)) {
            t3.b.c(new a(strC));
        } else {
            ALog.e("awcn.Ipv6Detector", "detectHistoryRecord has ipv6-detect-record.", null, "uniqueId", strC, AHEScrollableLayout.MSG_PROPERTY_status, Integer.valueOf(a()));
        }
    }
}
