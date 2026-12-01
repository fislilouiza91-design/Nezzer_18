package d3;

import anet.channel.detect.LimitedQueue;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f12757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f12758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f12759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f12760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f12761e;

    static {
        i iVar = new i();
        iVar.f12729a = new TreeMap<>();
        iVar.f12730b = new AtomicInteger(1);
        f12757a = iVar;
        d dVar = new d();
        dVar.f12708e = 0;
        dVar.f12709f = new LimitedQueue<>(10);
        f12758b = dVar;
        f12759c = new n();
        f12760d = new AtomicBoolean(false);
        q qVar = new q();
        qVar.f12765a = new LimitedQueue<>(10);
        qVar.f12766b = new LimitedQueue<>(10);
        ArrayList arrayList = q.f12763d;
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        ArrayList arrayList2 = q.f12764e;
        arrayList2.add("guide-acs.m.taobao.com");
        arrayList2.add("msgacs.m.taobao.com");
        f12761e = qVar;
    }

    public static void a() {
        try {
            if (f12760d.compareAndSet(false, true)) {
                ALog.f("awcn.NetworkDetector", "registerListener", null, new Object[0]);
                i iVar = f12757a;
                iVar.getClass();
                anet.channel.strategy.n.a().j(new e(iVar));
                u3.d.e(new f(iVar));
                d dVar = f12758b;
                dVar.getClass();
                NetworkStatusHelper.a(new b(dVar));
                n nVar = f12759c;
                nVar.getClass();
                NetworkStatusHelper.a(new m(nVar));
                q qVar = f12761e;
                qVar.getClass();
                NetworkStatusHelper.a(new p(qVar));
                anet.channel.strategy.k.d().e(anet.channel.strategy.n.a());
            }
        } catch (Exception e10) {
            ALog.d("awcn.NetworkDetector", "[registerListener]error", null, e10, new Object[0]);
        }
    }
}
