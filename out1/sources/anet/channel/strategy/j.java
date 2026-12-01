package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.util.ALog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, List<IPConnStrategy>> f4035a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap<String, List<IPConnStrategy>> f4036b = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, Object> f4037c = new HashMap<>();

    public static void a(j jVar, String str, String str2) {
        String str3;
        jVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1194498207")) {
            iSurgeon.surgeon$dispatch("1194498207", new Object[]{jVar, str, str2});
            return;
        }
        ConcurrentHashMap<String, List<IPConnStrategy>> concurrentHashMap = jVar.f4035a;
        List<IPConnStrategy> linkedList = concurrentHashMap.get(str);
        if (linkedList == null || linkedList.isEmpty()) {
            linkedList = new LinkedList<>();
        }
        ConnProtocol connProtocolA = s.c().a(str);
        if (connProtocolA != null) {
            str3 = str2;
            linkedList.add(IPConnStrategy.create(str3, !b(connProtocolA) ? 80 : 443, connProtocolA, 0, 0, 1, 45000));
            if (anet.channel.b.t1() && k3.a.d(str) && connProtocolA.protocol.contains("http3")) {
                linkedList.add(IPConnStrategy.create(str3, 80, connProtocolA, 0, 0, 1, 45000));
            }
        } else {
            str3 = str2;
        }
        String str4 = str3;
        linkedList.add(IPConnStrategy.create(str4, 80, ConnProtocol.HTTP, 0, 0, 0, 0));
        linkedList.add(IPConnStrategy.create(str4, 443, ConnProtocol.HTTPS, 0, 0, 0, 0));
        if (anet.channel.b.B0()) {
            Collections.sort(linkedList, new i());
        }
        concurrentHashMap.put(str, linkedList);
        jVar.f4036b.put(str, new LinkedList(linkedList));
    }

    public static boolean b(ConnProtocol connProtocol) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "610732885")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("610732885", new Object[]{connProtocol})).booleanValue();
        }
        return connProtocol.protocol.equalsIgnoreCase("https") || connProtocol.protocol.equalsIgnoreCase("h2s") || connProtocol.protocol.equalsIgnoreCase("http3") || connProtocol.protocol.equalsIgnoreCase("http3_1rtt") || connProtocol.protocol.equalsIgnoreCase("h2_cdn") || connProtocol.protocol.equalsIgnoreCase("http2") || !TextUtils.isEmpty(connProtocol.publicKey);
    }

    public final void c(String str, d dVar, b bVar) {
        ConcurrentHashMap<String, List<IPConnStrategy>> concurrentHashMap;
        List<IPConnStrategy> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216016516")) {
            iSurgeon.surgeon$dispatch("1216016516", new Object[]{this, str, dVar, bVar});
            return;
        }
        if (bVar.f4029a || TextUtils.isEmpty(str) || bVar.f4030b || (list = (concurrentHashMap = this.f4035a).get(str)) == null || list == Collections.EMPTY_LIST) {
            return;
        }
        Iterator<IPConnStrategy> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == dVar) {
                it.remove();
            }
        }
        if (list.isEmpty()) {
            concurrentHashMap.remove(str);
        }
    }

    public final List d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1812468112") ? (List) iSurgeon.surgeon$dispatch("1812468112", new Object[]{this, str}) : f(str, this.f4036b);
    }

    public final List e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1556331263") ? (List) iSurgeon.surgeon$dispatch("1556331263", new Object[]{this, str}) : f(str, this.f4035a);
    }

    public final List f(String str, ConcurrentHashMap<String, List<IPConnStrategy>> concurrentHashMap) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1137793431")) {
            return (List) iSurgeon.surgeon$dispatch("1137793431", new Object[]{this, str, concurrentHashMap});
        }
        if (TextUtils.isEmpty(str) || !s3.b.a(str) || r3.c.a().equalsIgnoreCase(str)) {
            return Collections.EMPTY_LIST;
        }
        ALog.f("awcn.LocalDnsStrategyTable", "try resolve ip with local dns", null, "host", str);
        List arrayList = Collections.EMPTY_LIST;
        if (!concurrentHashMap.containsKey(str)) {
            synchronized (this.f4037c) {
                try {
                    if (this.f4037c.containsKey(str)) {
                        obj = this.f4037c.get(str);
                    } else {
                        obj = new Object();
                        this.f4037c.put(str, obj);
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "607000689")) {
                            iSurgeon2.surgeon$dispatch("607000689", new Object[]{this, str, obj});
                        } else {
                            s3.a.c(new h(this, str, obj));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (obj != null) {
                try {
                    synchronized (obj) {
                        obj.wait(500L);
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
        List<IPConnStrategy> list = concurrentHashMap.get(str);
        if (list != null && list != Collections.EMPTY_LIST) {
            arrayList = new ArrayList(list);
        } else if (anet.channel.b.U0() && anet.channel.strategy.preset.b.c().f(str)) {
            List<IPConnStrategy> listE = anet.channel.strategy.preset.b.c().e(str);
            if (listE != null && listE != Collections.EMPTY_LIST) {
                arrayList = new ArrayList(listE);
            }
            ALog.f("awcn.LocalDnsStrategyTable", android.taobao.windvane.embed.a.c("get local strategy use preset ip: ", str), null, "country", anet.channel.g.e(), "strategyList", listE);
            return arrayList;
        }
        ALog.f("awcn.LocalDnsStrategyTable", android.taobao.windvane.embed.a.c("get local strategy: ", str), null, "strategyList", list);
        return arrayList;
    }

    public final List g(int i10, String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1845100299")) {
            return (List) iSurgeon.surgeon$dispatch("-1845100299", new Object[]{this, str, Boolean.valueOf(z10), Integer.valueOf(i10)});
        }
        List listE = e(str);
        ListIterator listIterator = listE.listIterator();
        while (listIterator.hasNext()) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) listIterator.next();
            if (s3.b.d(iPConnStrategy.getIp())) {
                listIterator.remove();
            } else {
                ConnType connTypeE = ConnType.e(iPConnStrategy.getProtocol());
                if (connTypeE == null) {
                    listIterator.remove();
                } else if (connTypeE.d() != z10 || (i10 != e3.e.f13025a && connTypeE.a() != i10)) {
                    listIterator.remove();
                }
            }
        }
        return listE;
    }

    public final List<d> h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1679197235")) {
            return (List) iSurgeon.surgeon$dispatch("-1679197235", new Object[]{this, str});
        }
        List<d> arrayList = Collections.EMPTY_LIST;
        List<IPConnStrategy> list = this.f4035a.get(str);
        if (list != null && list.size() != 0) {
            arrayList = new ArrayList<>(list);
        }
        ALog.f("awcn.LocalDnsStrategyTable", "queryWithoutWait local strategy", null, "strategyList", list);
        return arrayList;
    }

    public final void i(String str, ConnProtocol connProtocol) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014845702")) {
            iSurgeon.surgeon$dispatch("2014845702", new Object[]{this, str, connProtocol});
            return;
        }
        List<IPConnStrategy> list = this.f4035a.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<IPConnStrategy> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getProtocol().equals(connProtocol)) {
                return;
            }
        }
        list.add(IPConnStrategy.create(list.get(0).getIp(), !b(connProtocol) ? 80 : 443, connProtocol, 0, 0, 1, 45000));
        ALog.f("awcn.LocalDnsStrategyTable", "setProtocolForHost", null, "strategyList", list);
    }
}
